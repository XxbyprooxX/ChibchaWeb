package edu.udistrital.ChibchaWeb.controlador;

import edu.udistrital.ChibchaWeb.controlador.puertos.PuertoBandejaCorreo;
import edu.udistrital.ChibchaWeb.controlador.puertos.PuertoRecuperarContrasena;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionRed;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CodigoRecuperacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoRecuperacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.RestablecerCredencial;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.SolicitarRecuperacion;

import java.util.Objects;

/**
 * Controlador de ACC-003, uno por formulario de recuperación. Pasa el correo o usuario y la nueva clave a la Capa de
 * Servicios ({@link SolicitarRecuperacion}, {@link RestablecerCredencial}) y traduce el resultado a lo que entiende
 * {@code RecuperarContrasenaPanel}. «Abrir el enlace recibido» (acción del actor en DA-ACC-003) se simula con el enlace
 * de la bandeja de correo de la demostración, que la pantalla muestra.
 *
 * @trace CU-ACC-003 DA-ACC-003
 */
public class RecuperarContrasenaControlador implements PuertoRecuperarContrasena {
    private final SolicitarRecuperacion solicitar;
    private final RestablecerCredencial restablecer;
    private final PuertoBandejaCorreo bandeja;
    private String nombreUsuario = "";
    private String correo = "";

    public RecuperarContrasenaControlador(SolicitarRecuperacion solicitar, RestablecerCredencial restablecer,
                                          PuertoBandejaCorreo bandeja) {
        this.solicitar = Objects.requireNonNull(solicitar, "solicitar");
        this.restablecer = Objects.requireNonNull(restablecer, "restablecer");
        this.bandeja = Objects.requireNonNull(bandeja, "bandeja");
    }

    @Override
    public String solicitarRecuperacion(String correoOUsuario) throws ExcepcionBaseDatos, ExcepcionNegocio, ExcepcionRed {
        ResultadoRecuperacion r = solicitar.ejecutar(correoOUsuario);
        lanzarSiFalla(r);
        nombreUsuario = r.nombreUsuario();
        correo = r.correo();
        String cuerpo = bandeja.ultimoPara(correo).cuerpo;
        int posicion = cuerpo.indexOf(SolicitarRecuperacion.ENLACE);
        if (posicion < 0) {
            throw new IllegalStateException("El correo de recuperación no trae el enlace " + SolicitarRecuperacion.ENLACE);
        }
        return cuerpo.substring(posicion + SolicitarRecuperacion.ENLACE.length()).split("\\s")[0];
    }

    @Override
    public String correoDeToken(String token) {
        return correo;
    }

    @Override
    public void cambiarContrasena(String token, char[] nueva, char[] confirmacion) throws ExcepcionBaseDatos, ExcepcionNegocio {
        ResultadoRecuperacion r = restablecer.ejecutar(nombreUsuario, token, new String(nueva), new String(confirmacion));
        try {
            lanzarSiFalla(r);
        } catch (ExcepcionRed e) {
            throw new ExcepcionNegocio(e.getMessage());
        }
    }

    private static void lanzarSiFalla(ResultadoRecuperacion r) throws ExcepcionBaseDatos, ExcepcionNegocio, ExcepcionRed {
        if (r.exitoso()) {
            return;
        }
        if (r.codigo() == CodigoRecuperacion.ERROR_CONEXION_BD) {
            throw new ExcepcionBaseDatos(r.mensaje());
        }
        if (r.codigo() == CodigoRecuperacion.ERROR_RED) {
            throw new ExcepcionRed(r.mensaje());
        }
        throw new ExcepcionNegocio(r.mensaje());
    }
}
