package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.servicios.dto.DatosTicket;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoTicket;

/**
 * Interfaz de la Capa de Servicios del caso de uso CU-TCK-002 Generar Ticket.
 * La GUI (controlador) depende solo de ella y {@link ServicioGenerarTicket} la implementa (plan v16, punto 1).
 *
 * @trace CU-TCK-002 DA-TCK-002
 */
public interface GenerarTicket {
    ResultadoTicket generarTicket(String nombreUsuario, DatosTicket datos);
}
