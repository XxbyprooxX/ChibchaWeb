package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.ParametroSistema;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TipoToken;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TokenSeguridad;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Usuario;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.CatalogoIncompleto;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.ErrorAccesoDatos;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioParametros;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CodigoVerificacionCorreo;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoVerificacionCorreo;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.ErrorRed;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.GeneradorCodigo;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.INotificador;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.Reloj;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Optional;

/**
 * CU-ACC-006 Realizar Autenticación en Dos Pasos ({@code ServicioAutenticacion.enviarCodigoVerificacion} y
 * {@code verificarCodigo} del modelo v15). Implementa {@link RealizarAutenticacionEnDosPasos}:
 * <ol>
 *   <li>{@link #enviarCodigo}, envío y reenvío: «¿Envíos realizados &lt; 5?» → «Generar Código de Verificación» →
 *   «Enviar Código a Correo Electrónico». El máximo y la vigencia son parámetros de la empresa, y el correo sale por
 *   el Gateway {@link INotificador}.</li>
 *   <li>{@link #verificarCodigo}: «Validar código ingresado» → «¿Código válido?» → «Registrar correo como verificado»
 *   ({@code TokenSeguridad.marcarUsado}, {@code Usuario.activar}). Por la decisión P1 = A no guarda nada: la cuenta
 *   candidata la guarda ACC-004.</li>
 * </ol>
 *
 * @trace CU-ACC-006 DS-ACC-006 DA-ACC-006
 */
public class ServicioAutenticacionEnDosPasos implements RealizarAutenticacionEnDosPasos {
    static final String MENSAJE_LIMITE = "Se alcanzó el límite de %d envíos del código.";
    static final String MENSAJE_INVALIDO = "El código ingresado no es correcto.";
    static final String MENSAJE_AGOTADOS = "Se agotaron los intentos de verificación.";

    private final IRepositorioParametros parametros;
    private final Reloj reloj;
    private final GeneradorCodigo generador;
    private final INotificador notificador;

    public ServicioAutenticacionEnDosPasos(IRepositorioParametros parametros, Reloj reloj, GeneradorCodigo generador,
                                           INotificador notificador) {
        this.parametros = Objects.requireNonNull(parametros, "parametros");
        this.reloj = Objects.requireNonNull(reloj, "reloj");
        this.generador = Objects.requireNonNull(generador, "generador");
        this.notificador = Objects.requireNonNull(notificador, "notificador");
    }

    @Override
    public ResultadoVerificacionCorreo enviarCodigo(VerificacionEnCurso verificacion) {
        try {
            return enviar(verificacion.cuenta(), verificacion.correo());
        } catch (ErrorRed e) {
            // @trace CU-ACC-006/FE-4: «Error de red al enviar el correo» interrumpe la región.
            return new ResultadoVerificacionCorreo(CodigoVerificacionCorreo.ERROR_RED, e.getMessage(), 0, 0);
        } catch (ErrorAccesoDatos | CatalogoIncompleto e) {
            return new ResultadoVerificacionCorreo(CodigoVerificacionCorreo.ERROR_DATOS, e.getMessage(), 0, 0);
        }
    }

    private ResultadoVerificacionCorreo enviar(Usuario cuenta, String correo) {
        LocalDateTime ahora = reloj.ahora();
        int maximoEnvios = LectorParametros.entero(parametros, ParametroSistema.MAX_ENVIOS_CODIGO);
        int vigenciaMinutos = LectorParametros.entero(parametros, ParametroSistema.VIGENCIA_TOKEN_MINUTOS);
        int maximoIntentos = LectorParametros.entero(parametros, ParametroSistema.MAX_INTENTOS_CODIGO);
        boolean llegoAlLimite = cuenta.buscarTokenVigente(TipoToken.VERIFICACION_CORREO, ahora)
                .map(t -> t.superaMaximoEnvios(maximoEnvios)).orElse(false);
        if (llegoAlLimite) {
            // @trace CU-ACC-006/FE-2: «¿Envíos realizados < 5?» = No.
            return new ResultadoVerificacionCorreo(CodigoVerificacionCorreo.LIMITE_ENVIOS,
                    MENSAJE_LIMITE.formatted(maximoEnvios), maximoEnvios, 0);
        }
        String codigo = generador.generar();
        TokenSeguridad token = cuenta.emitirToken(TipoToken.VERIFICACION_CORREO, TokenSeguridad.hashDe(codigo), ahora,
                vigenciaMinutos);
        token.registrarEnvio();
        notificador.enviarCodigoVerificacion(correo, codigo);
        return new ResultadoVerificacionCorreo(CodigoVerificacionCorreo.CODIGO_ENVIADO, "", token.enviosRealizados(),
                token.intentosRestantes(maximoIntentos));
    }

    @Override
    public ResultadoVerificacionCorreo verificarCodigo(VerificacionEnCurso verificacion, String codigo) {
        try {
            return verificar(verificacion.cuenta(), codigo);
        } catch (ErrorAccesoDatos | CatalogoIncompleto e) {
            return new ResultadoVerificacionCorreo(CodigoVerificacionCorreo.ERROR_DATOS, e.getMessage(), 0, 0);
        }
    }

    private ResultadoVerificacionCorreo verificar(Usuario cuenta, String codigo) {
        LocalDateTime ahora = reloj.ahora();
        int maximoIntentos = LectorParametros.entero(parametros, ParametroSistema.MAX_INTENTOS_CODIGO);
        Optional<TokenSeguridad> vigente = cuenta.buscarTokenVigente(TipoToken.VERIFICACION_CORREO, ahora);
        if (vigente.isEmpty()) {
            // @trace CU-ACC-006/FE-1: sin código vigente (vencido o nunca enviado) el código no es válido.
            return invalido(0, maximoIntentos);
        }
        TokenSeguridad token = vigente.get();
        if (token.superaMaximoIntentos(maximoIntentos)) {
            // @trace CU-ACC-006/FE-5: break de DS-ACC-006 [intentosFallidos >= MAX_INTENTOS].
            return new ResultadoVerificacionCorreo(CodigoVerificacionCorreo.INTENTOS_AGOTADOS, MENSAJE_AGOTADOS,
                    token.enviosRealizados(), 0);
        }
        if (token.coincide(codigo)) {
            // @trace CU-ACC-006/FP: «Registrar correo como verificado».
            token.marcarUsado();
            cuenta.activar();
            return new ResultadoVerificacionCorreo(CodigoVerificacionCorreo.CORREO_VERIFICADO, "",
                    token.enviosRealizados(), token.intentosRestantes(maximoIntentos));
        }
        token.registrarIntentoFallido();
        return invalido(token.enviosRealizados(), token.intentosRestantes(maximoIntentos));
    }

    private static ResultadoVerificacionCorreo invalido(int envios, int restantes) {
        return new ResultadoVerificacionCorreo(CodigoVerificacionCorreo.CODIGO_INVALIDO, MENSAJE_INVALIDO, envios,
                restantes);
    }
}
