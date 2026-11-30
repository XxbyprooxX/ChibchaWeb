package edu.udistrital.ChibchaWeb.presentation.puertos;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionRed;
import java.util.List;

/**
 * Puerto de la interfaz gráfica: Solicitar registro de dominio (XML al registrador externo).
 *
 * @trace CU-DOM-002
 */
public interface PuertoSolicitarRegistroDominio {
    String validarSolicitud(String identificacion, List<String> urls);
    SolicitudDominio solicitarRegistro(Cliente cliente, String identificacion, List<String> urls) throws ExcepcionBaseDatos, ExcepcionRed;
}
