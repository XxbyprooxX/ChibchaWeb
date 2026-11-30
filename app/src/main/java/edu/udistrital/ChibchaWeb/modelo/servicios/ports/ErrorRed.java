package edu.udistrital.ChibchaWeb.modelo.servicios.ports;

/**
 * Evento "Error de red al enviar el correo" de DA-ACC-006: el Gateway de correo no pudo contactar el servidor.
 *
 * @trace CU-ACC-006/FE-4
 */
public class ErrorRed extends RuntimeException {
    public ErrorRed(String mensaje) {
        super(mensaje);
    }
}
