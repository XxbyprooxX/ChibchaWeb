package edu.udistrital.ChibchaWeb.modelo.servicios.dto;

import java.time.LocalDateTime;

/**
 * Lo que la pantalla muestra de un ticket (lista y detalle de TCK-003). Las personas van por nombre de usuario.
 *
 * @trace CU-TCK-003 DA-TCK-003
 */
public record ResumenTicket(Long id, String titulo, String detalleAcciones, String comportamientoAnomalo,
                            LocalDateTime fechaIncidente, LocalDateTime fechaCreacion, String usuarioReportante,
                            String nombreSitio, int numeroNivel, String codigoEstado, String solucion,
                            LocalDateTime fechaResolucion, String usuarioAtendidoPor) {
}
