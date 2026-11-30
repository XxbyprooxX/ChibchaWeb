package edu.udistrital.ChibchaWeb.presentation.puertos;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionRed;
import java.util.List;

/**
 * Puerto de la interfaz gráfica: Solicitudes de dominio del cliente.
 *
 * @trace CU-DOM-001
 */
public interface PuertoSolicitudesDominio {
    List<SolicitudDominio> solicitudesDe(Cliente c) throws ExcepcionBaseDatos;
}
