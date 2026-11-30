package edu.udistrital.ChibchaWeb.presentation.puertos;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionRed;

/**
 * Puerto de la interfaz gráfica: Escalar ticket a otro nivel de soporte.
 *
 * @trace CU-TCK-004
 */
public interface PuertoEscalarTicket {
    void escalar(Ticket t, NivelSoporte nivel) throws ExcepcionBaseDatos, ExcepcionNegocio;
}
