package edu.udistrital.ChibchaWeb.presentation.simulado.servicio;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Gateway de notificaciones (INotificador). Los correos se almacenan en una bandeja simulada. */
public final class NotificadorCorreo {
    public static final class CorreoEnviado {
        public final LocalDateTime fecha;
        public final String destinatario;
        public final String asunto;
        public final String cuerpo;

        public CorreoEnviado(String destinatario, String asunto, String cuerpo) {
            this.fecha = LocalDateTime.now();
            this.destinatario = destinatario;
            this.asunto = asunto;
            this.cuerpo = cuerpo;
        }
    }

    private static final List<CorreoEnviado> BANDEJA = new ArrayList<>();

    private NotificadorCorreo() {
    }

    public static CorreoEnviado enviar(String destinatario, String asunto, String cuerpo) throws ExcepcionRed {
        if (Boolean.getBoolean("chibchaweb.simularErrorRed")) {
            throw new ExcepcionRed("No fue posible contactar el servidor de correo.");
        }
        CorreoEnviado c = new CorreoEnviado(destinatario, asunto, cuerpo);
        BANDEJA.add(c);
        return c;
    }

    public static List<CorreoEnviado> bandeja() {
        return Collections.unmodifiableList(BANDEJA);
    }
}
