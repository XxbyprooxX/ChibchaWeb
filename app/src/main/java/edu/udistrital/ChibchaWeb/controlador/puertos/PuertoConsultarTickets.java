package edu.udistrital.ChibchaWeb.controlador.puertos;

import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.*;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionRed;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ServicioSoporte.FiltroTickets;
import java.util.List;

/**
 * Puerto de la interfaz gráfica: Consultar tickets.
 *
 * @trace CU-TCK-003
 */
public interface PuertoConsultarTickets {
    List<Ticket> buscar(FiltroTickets f) throws ExcepcionBaseDatos;
}
