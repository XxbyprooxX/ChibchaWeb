package edu.udistrital.ChibchaWeb.modelo.servicios.integracion;

import edu.udistrital.ChibchaWeb.modelo.servicios.ports.ErrorRed;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.INotificador;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Gateway de correo simulado (decisión P3 del plan de ACC-006): en lugar de enviar por SMTP, deja el correo en una
 * bandeja en memoria que la pantalla de verificación muestra en la demostración. Para usar correo real basta otra
 * implementación de {@link INotificador} en el composition root. La propiedad {@code chibchaweb.simularErrorRed}
 * reproduce el evento «Error de red al enviar el correo», como en la GUI presentada.
 *
 * @trace CU-ACC-006 CU-ACC-003 dominio:NotificadorCorreo
 */
public class BandejaCorreoSimulada implements INotificador {
    static final String ASUNTO_CODIGO = "Código de verificación ChibchaWeb";
    static final String ASUNTO_RECUPERACION = "Recuperación de contraseña ChibchaWeb";
    static final String ASUNTO_SOLICITUD = "Nueva solicitud de eliminación de perfil";
    /** Buzón del Administrador (el mismo de la GUI presentada). */
    static final String CORREO_ADMINISTRADOR = "admin@chibchaweb.co";
    static final String MENSAJE_SIN_RED = "No fue posible contactar el servidor de correo.";

    /** Correo que quedó en la bandeja simulada. */
    public record CorreoSimulado(String destinatario, String asunto, String cuerpo) {
    }

    private final List<CorreoSimulado> bandeja = new ArrayList<>();

    @Override
    public void enviarCodigoVerificacion(String correo, String codigo) {
        if (Boolean.getBoolean("chibchaweb.simularErrorRed")) {
            throw new ErrorRed(MENSAJE_SIN_RED);
        }
        bandeja.add(new CorreoSimulado(correo, ASUNTO_CODIGO, "Su código de verificación es " + codigo + "."));
    }

    @Override
    public void notificarSolicitudEliminacion(String nombreCliente) {
        if (Boolean.getBoolean("chibchaweb.simularErrorRed")) {
            throw new ErrorRed(MENSAJE_SIN_RED);
        }
        bandeja.add(new CorreoSimulado(CORREO_ADMINISTRADOR, ASUNTO_SOLICITUD,
                "El cliente " + nombreCliente + " solicitó la eliminación de su perfil."));
    }

    @Override
    public void enviarEnlaceRecuperacion(String correo, String enlace) {
        if (Boolean.getBoolean("chibchaweb.simularErrorRed")) {
            throw new ErrorRed(MENSAJE_SIN_RED);
        }
        bandeja.add(new CorreoSimulado(correo, ASUNTO_RECUPERACION,
                "Abra el enlace " + enlace + " para definir una nueva contraseña."));
    }

    /** Último correo enviado a esa dirección (lo que la pantalla muestra como bandeja). */
    public Optional<CorreoSimulado> ultimoPara(String correo) {
        for (int i = bandeja.size() - 1; i >= 0; i--) {
            if (bandeja.get(i).destinatario().equalsIgnoreCase(correo)) {
                return Optional.of(bandeja.get(i));
            }
        }
        return Optional.empty();
    }
}
