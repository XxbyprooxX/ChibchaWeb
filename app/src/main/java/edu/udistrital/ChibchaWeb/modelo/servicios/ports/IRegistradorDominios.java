package edu.udistrital.ChibchaWeb.modelo.servicios.ports;

/**
 * Registrador de dominios externo (Adapter: Target del modelo v15, RF-20). Lanza {@link ErrorRed} si no responde.
 *
 * @trace CU-DOM-002 dominio:IRegistradorDominios
 */
public interface IRegistradorDominios {
    /** ¿La URL está disponible para registrarse? */
    boolean verificarDisponibilidad(String url);

    /** Envía el archivo XML de la solicitud (RF-20). */
    void enviarSolicitud(String contenidoXml);
}
