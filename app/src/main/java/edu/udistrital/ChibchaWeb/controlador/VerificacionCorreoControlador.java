package edu.udistrital.ChibchaWeb.controlador;

import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CodigoVerificacionCorreo;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoVerificacionCorreo;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.EnviarCodigoVerificacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.VerificacionEnCurso;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.VerificarCodigo;
import edu.udistrital.ChibchaWeb.controlador.puertos.PuertoBandejaCorreo;
import edu.udistrital.ChibchaWeb.controlador.puertos.PuertoVerificacionCorreo;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionRed;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.NotificadorCorreo;

import java.util.Objects;

/**
 * Adaptador de entrada de la GUI para ACC-006, uno por diálogo de verificación. Conserva la
 * {@link VerificacionEnCurso} del correo, llama a la Capa de Servicios y traduce el resultado a lo que ya entiende
 * {@code VerificacionCorreoDialog}: el correo de la bandeja, {@link ExcepcionNegocio} (límite de envíos o intentos
 * agotados) o {@link ExcepcionRed} (error de red; un error al leer los parámetros también cierra el diálogo sin
 * verificar).
 *
 * @trace CU-ACC-006 DS-ACC-006
 */
public class VerificacionCorreoControlador implements PuertoVerificacionCorreo {
    private final EnviarCodigoVerificacion enviarCodigo;
    private final VerificarCodigo verificarCodigo;
    private final PuertoBandejaCorreo bandeja;
    private final VerificacionEnCurso verificacion;
    private int enviosRealizados;
    private int intentosRestantes;

    public VerificacionCorreoControlador(EnviarCodigoVerificacion enviarCodigo, VerificarCodigo verificarCodigo,
                                         PuertoBandejaCorreo bandeja, String correo) {
        this.enviarCodigo = Objects.requireNonNull(enviarCodigo, "enviarCodigo");
        this.verificarCodigo = Objects.requireNonNull(verificarCodigo, "verificarCodigo");
        this.bandeja = Objects.requireNonNull(bandeja, "bandeja");
        this.verificacion = VerificacionEnCurso.para(correo);
    }

    @Override
    public NotificadorCorreo.CorreoEnviado enviarCodigo() throws ExcepcionNegocio, ExcepcionRed {
        ResultadoVerificacionCorreo r = enviarCodigo.ejecutar(verificacion);
        if (r.codigo() == CodigoVerificacionCorreo.LIMITE_ENVIOS) {
            throw new ExcepcionNegocio(r.mensaje());
        }
        if (!r.exitoso()) {
            throw new ExcepcionRed(r.mensaje());
        }
        recordar(r);
        return bandeja.ultimoPara(verificacion.correo());
    }

    @Override
    public boolean validar(String codigo) throws ExcepcionNegocio {
        ResultadoVerificacionCorreo r = verificarCodigo.ejecutar(verificacion, codigo);
        if (r.codigo() == CodigoVerificacionCorreo.INTENTOS_AGOTADOS || r.codigo() == CodigoVerificacionCorreo.ERROR_DATOS) {
            throw new ExcepcionNegocio(r.mensaje());
        }
        recordar(r);
        return r.exitoso();
    }

    private void recordar(ResultadoVerificacionCorreo r) {
        enviosRealizados = Math.max(enviosRealizados, r.enviosRealizados());
        intentosRestantes = r.intentosRestantes();
    }

    /** Verificación de este diálogo, para que ACC-004 sepa si el correo quedó verificado (decisión P1 = A). */
    public VerificacionEnCurso verificacion() {
        return verificacion;
    }

    @Override
    public int getEnviosRealizados() {
        return enviosRealizados;
    }

    @Override
    public int getIntentosRestantes() {
        return intentosRestantes;
    }
}
