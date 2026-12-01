package edu.udistrital.ChibchaWeb.modelo.dominio.entities;

/**
 * Estado de una solicitud de eliminación: ciclo cerrado de una sola transición (PENDIENTE → ATENDIDA o CANCELADA).
 *
 * @trace dominio:EstadoSolicitudEliminacion CU-CLI-003 CU-CLI-004
 */
public enum EstadoSolicitudEliminacion {
    PENDIENTE,
    ATENDIDA,
    CANCELADA
}
