package edu.udistrital.ChibchaWeb.controlador.puertos;

import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.*;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionRed;
import java.util.List;

/**
 * Puerto de la interfaz gráfica: Solicitudes de dominio del cliente.
 *
 * @trace CU-DOM-001
 */
public interface PuertoSolicitudesDominio {
    List<SolicitudDominio> solicitudesDe(Cliente c) throws ExcepcionBaseDatos;
}
