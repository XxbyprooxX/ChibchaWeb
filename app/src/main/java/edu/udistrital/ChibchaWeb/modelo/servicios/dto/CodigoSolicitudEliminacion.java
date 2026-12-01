package edu.udistrital.ChibchaWeb.modelo.servicios.dto;

/**
 * Resultados de CLI-003 y CLI-004, uno por rama de sus DA (y las reglas de las decisiones U4 = a, U3 = a).
 *
 * @trace CU-CLI-003 CU-CLI-004 DA-CLI-003 DA-CLI-004
 */
public enum CodigoSolicitudEliminacion {
    /** CLI-004 [Confirmar] → «Registrar Solicitud de Eliminación» → «Enviar notificación al Administrador». */
    SOLICITUD_REGISTRADA,
    /** CLI-004: el cliente ya tiene una solicitud pendiente (U4 = a). */
    SOLICITUD_YA_PENDIENTE,
    /** No hay un cliente con esa cuenta. */
    CLIENTE_NO_ENCONTRADO,
    /** CLI-003: lista de solicitudes pendientes. */
    SOLICITUDES_LISTADAS,
    /** CLI-003 [Eliminar] → «Eliminar Registro del Cliente». */
    PERFIL_ELIMINADO,
    /** CLI-003: la solicitud no existe o ya fue atendida. */
    SOLICITUD_NO_PENDIENTE,
    /** Evento «Error al conectar a la base de datos». */
    ERROR_CONEXION_BD
}
