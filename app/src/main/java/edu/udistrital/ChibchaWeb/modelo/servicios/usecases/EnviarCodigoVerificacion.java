package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CodigoVerificacionCorreo;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoVerificacionCorreo;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.ErrorRed;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.GeneradorCodigo;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.INotificador;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.Reloj;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.ParametroSistema;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TipoToken;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TokenSeguridad;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Usuario;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.CatalogoIncompleto;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.ErrorAccesoDatos;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioParametros;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * CU-ACC-006, envío y reenvío del código ({@code ServicioAutenticacion.enviarCodigoVerificacion} del modelo v15).
 * Sigue «¿Envíos realizados < 5?» → «Generar Código de Verificación» → «Enviar Código a Correo Electrónico». El
 * máximo y la vigencia son parámetros de la empresa, y el correo sale por el Gateway {@link INotificador}.
 *
 * @trace CU-ACC-006 DS-ACC-006 DA-ACC-006
 */
public class EnviarCodigoVerificacion {
    static final String MENSAJE_LIMITE = "Se alcanzó el límite de %d envíos del código.";

    private final IRepositorioParametros parametros;
    private final Reloj reloj;
    private final GeneradorCodigo generador;
    private final INotificador notificador;

    public EnviarCodigoVerificacion(IRepositorioParametros parametros, Reloj reloj, GeneradorCodigo generador,
                                    INotificador notificador) {
        this.parametros = Objects.requireNonNull(parametros, "parametros");
        this.reloj = Objects.requireNonNull(reloj, "reloj");
        this.generador = Objects.requireNonNull(generador, "generador");
        this.notificador = Objects.requireNonNull(notificador, "notificador");
    }

    public ResultadoVerificacionCorreo ejecutar(VerificacionEnCurso verificacion) {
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
}
