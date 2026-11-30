package edu.udistrital.ChibchaWeb.controlador.puertos;

import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.*;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionRed;

/**
 * Puerto de la interfaz gráfica: Transferir dominio existente. Fuera de alcance (contrato, cláusula segunda).
 *
 * @trace CU-DOM-003 (fuera de alcance)
 */
public interface PuertoTransferirDominio {
    SolicitudDominio transferir(Cliente cliente, String identificacion, String url) throws ExcepcionBaseDatos, ExcepcionNegocio;
}
