package edu.udistrital.ChibchaWeb.controlador.puertos;

import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.*;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionRed;
import java.time.LocalDateTime;

/**
 * Puerto de la interfaz gráfica: Generar ticket de soporte.
 *
 * @trace CU-TCK-002
 */
public interface PuertoGenerarTicket {
    Ticket generarTicket(Cliente cliente, SitioWeb sitio, String titulo, String acciones, String anomalia, LocalDateTime fechaIncidente) throws ExcepcionBaseDatos, ExcepcionNegocio;
}
