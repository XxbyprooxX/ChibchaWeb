package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CriterioConsultaTickets;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ListadoTickets;

/**
 * Interfaz de la Capa de Servicios del caso de uso CU-TCK-003 Consultar Tickets.
 * La GUI (controlador) depende solo de ella y {@link ServicioConsultarTickets} la implementa (plan v16, punto 1).
 *
 * @trace CU-TCK-003 DA-TCK-003
 */
public interface ConsultarTickets {
    ListadoTickets consultarTickets(String nombreUsuario, CriterioConsultaTickets filtros);
}
