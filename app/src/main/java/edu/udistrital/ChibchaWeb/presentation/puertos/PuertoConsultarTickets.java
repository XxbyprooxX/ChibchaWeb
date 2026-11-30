package edu.udistrital.ChibchaWeb.presentation.puertos;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionRed;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ServicioSoporte.FiltroTickets;
import java.util.List;

/**
 * Puerto de la interfaz gráfica: Consultar tickets.
 *
 * @trace CU-TCK-003
 */
public interface PuertoConsultarTickets {
    List<Ticket> buscar(FiltroTickets f) throws ExcepcionBaseDatos;
}
