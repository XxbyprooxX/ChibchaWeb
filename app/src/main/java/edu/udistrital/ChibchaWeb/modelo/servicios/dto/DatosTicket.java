package edu.udistrital.ChibchaWeb.modelo.servicios.dto;

import java.time.LocalDateTime;

/**
 * Formulario de TCK-002 «Ingresar datos del ticket»: el sitio afectado (por nombre) y la descripción de la novedad.
 *
 * @trace CU-TCK-002 DA-TCK-002
 */
public record DatosTicket(String nombreSitio, String titulo, String detalleAcciones, String comportamientoAnomalo,
                          LocalDateTime fechaIncidente) {
}
