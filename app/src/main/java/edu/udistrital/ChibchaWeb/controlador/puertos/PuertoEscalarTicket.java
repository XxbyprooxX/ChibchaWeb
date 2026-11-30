package edu.udistrital.ChibchaWeb.controlador.puertos;

import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.*;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionRed;

/**
 * Puerto de la interfaz gráfica: Escalar ticket a otro nivel de soporte.
 *
 * @trace CU-TCK-004
 */
public interface PuertoEscalarTicket {
    void escalar(Ticket t, NivelSoporte nivel) throws ExcepcionBaseDatos, ExcepcionNegocio;
}
