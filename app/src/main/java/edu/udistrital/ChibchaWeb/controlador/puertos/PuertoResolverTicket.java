package edu.udistrital.ChibchaWeb.controlador.puertos;

import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.*;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionRed;

/**
 * Puerto de la interfaz gráfica: Resolver ticket.
 *
 * @trace CU-TCK-005
 */
public interface PuertoResolverTicket {
    void resolver(Ticket t, String solucion, EstadoTicket estado) throws ExcepcionBaseDatos, ExcepcionNegocio;
}
