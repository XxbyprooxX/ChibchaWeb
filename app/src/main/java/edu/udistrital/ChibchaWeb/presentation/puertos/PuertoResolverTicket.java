package edu.udistrital.ChibchaWeb.presentation.puertos;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionRed;

/**
 * Puerto de la interfaz gráfica: Resolver ticket.
 *
 * @trace CU-TCK-005
 */
public interface PuertoResolverTicket {
    void resolver(Ticket t, String solucion, EstadoTicket estado) throws ExcepcionBaseDatos, ExcepcionNegocio;
}
