package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CodigoVerificacionCorreo;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoVerificacionCorreo;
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
import java.util.Optional;

/**
 * CU-ACC-006, verificación del código ({@code ServicioAutenticacion.verificarCodigo} del modelo v15). Sigue «Validar
 * código ingresado» → «¿Código válido?» → «Registrar correo como verificado» ({@code TokenSeguridad.marcarUsado},
 * {@code Usuario.activar}). Por la decisión P1 = A no guarda nada: la cuenta candidata la guarda ACC-004.
 *
 * @trace CU-ACC-006 DS-ACC-006 DA-ACC-006
 */
public class VerificarCodigo {
    static final String MENSAJE_INVALIDO = "El código ingresado no es correcto.";
    static final String MENSAJE_AGOTADOS = "Se agotaron los intentos de verificación.";

    private final IRepositorioParametros parametros;
    private final Reloj reloj;

    public VerificarCodigo(IRepositorioParametros parametros, Reloj reloj) {
        this.parametros = Objects.requireNonNull(parametros, "parametros");
        this.reloj = Objects.requireNonNull(reloj, "reloj");
    }

    public ResultadoVerificacionCorreo ejecutar(VerificacionEnCurso verificacion, String codigo) {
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
