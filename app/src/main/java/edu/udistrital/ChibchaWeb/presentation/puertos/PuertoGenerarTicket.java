package edu.udistrital.ChibchaWeb.presentation.puertos;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionRed;
import java.time.LocalDateTime;

/**
 * Puerto de la interfaz gráfica: Generar ticket de soporte.
 *
 * @trace CU-TCK-002
 */
public interface PuertoGenerarTicket {
    Ticket generarTicket(Cliente cliente, SitioWeb sitio, String titulo, String acciones, String anomalia, LocalDateTime fechaIncidente) throws ExcepcionBaseDatos, ExcepcionNegocio;
}
