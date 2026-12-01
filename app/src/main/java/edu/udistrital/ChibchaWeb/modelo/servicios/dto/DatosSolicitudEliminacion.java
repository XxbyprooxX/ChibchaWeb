package edu.udistrital.ChibchaWeb.modelo.servicios.dto;

import java.time.LocalDateTime;

/**
 * Datos de una solicitud de eliminación que la Capa de Servicios entrega a la presentación (CLI-003, CLI-004).
 *
 * @trace CU-CLI-003 CU-CLI-004
 */
public record DatosSolicitudEliminacion(Long id, String nombreUsuario, String nombreCliente,
                                        LocalDateTime fechaSolicitud, String motivo, String estado) {
}
