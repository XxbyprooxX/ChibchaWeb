package edu.udistrital.ChibchaWeb.modelo.servicios.ports;

/**
 * Puerto de notificaciones por correo (Fowler, Gateway, p. 466): la Capa de Servicios no sabe cómo se envía el correo.
 * Hoy lo implementa una bandeja simulada (decisión P3 del plan de ACC-006); se puede cambiar por SMTP sin tocar los
 * casos de uso. Lanza {@link ErrorRed} si no puede contactar el servidor de correo.
 *
 * @trace CU-ACC-006 CU-ACC-003 CU-CLI-004 dominio:INotificador
 */
public interface INotificador {
    /** Envía al correo el código de verificación de ACC-006 («Enviar Código a Correo Electrónico»). */
    void enviarCodigoVerificacion(String correo, String codigo);

    /** Envía al correo registrado el enlace de recuperación de contraseña (ACC-003). */
    void enviarEnlaceRecuperacion(String correo, String enlace);

    /** Avisa al Administrador de una solicitud de eliminación de perfil nueva (CLI-004). */
    void notificarSolicitudEliminacion(String nombreCliente);
}
