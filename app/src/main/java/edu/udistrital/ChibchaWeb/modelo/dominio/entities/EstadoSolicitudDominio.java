package edu.udistrital.ChibchaWeb.modelo.dominio.entities;

/**
 * Estado de una solicitud de dominio frente al registrador externo.
 *
 * @trace dominio:EstadoSolicitudDominio CU-DOM-002
 */
public enum EstadoSolicitudDominio {
    PENDIENTE,
    ENVIADA,
    REGISTRADA,
    RECHAZADA
}
