package edu.udistrital.ChibchaWeb.controlador.puertos;

import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.*;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionRed;
import java.util.List;

/**
 * Puerto de la interfaz gráfica: Solicitar registro de dominio (XML al registrador externo).
 *
 * @trace CU-DOM-002
 */
public interface PuertoSolicitarRegistroDominio {
    String validarSolicitud(String identificacion, List<String> urls);
    SolicitudDominio solicitarRegistro(Cliente cliente, String identificacion, List<String> urls)
            throws ExcepcionBaseDatos, ExcepcionRed, ExcepcionNegocio;
}
