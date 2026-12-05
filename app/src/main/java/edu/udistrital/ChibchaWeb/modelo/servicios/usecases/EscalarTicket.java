package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoTicket;

/**
 * Interfaz de la Capa de Servicios del caso de uso CU-TCK-004 Escalar Ticket.
 * La GUI (controlador) depende solo de ella y {@link ServicioEscalarTicket} la implementa (plan v16, punto 1).
 *
 * @trace CU-TCK-004 DA-TCK-004
 */
public interface EscalarTicket {
    ResultadoTicket escalarTicket(Long idTicket, int numeroNivel);
}
