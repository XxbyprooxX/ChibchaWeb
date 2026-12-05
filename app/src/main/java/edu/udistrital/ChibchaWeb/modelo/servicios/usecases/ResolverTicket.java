package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoTicket;

/**
 * Interfaz de la Capa de Servicios del caso de uso CU-TCK-005 Resolver Ticket, con una operación por paso de sistema.
 * La GUI (controlador) depende solo de ella y {@link ServicioResolverTicket} la implementa (plan v16, punto 1).
 *
 * @trace CU-TCK-005 DA-TCK-005
 */
public interface ResolverTicket {
    /** «Asignar el ticket al técnico (pasa a En atención)». */
    ResultadoTicket tomarTicket(String nombreUsuario, Long idTicket);

    /** «Actualizar estado y solución del ticket». */
    ResultadoTicket resolverTicket(Long idTicket, String solucion, boolean resuelto);
}
