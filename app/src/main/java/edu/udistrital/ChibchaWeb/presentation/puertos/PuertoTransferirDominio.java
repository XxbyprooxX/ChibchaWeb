package edu.udistrital.ChibchaWeb.presentation.puertos;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionRed;

/**
 * Puerto de la interfaz gráfica: Transferir dominio existente. Fuera de alcance (contrato, cláusula segunda).
 *
 * @trace CU-DOM-003 (fuera de alcance)
 */
public interface PuertoTransferirDominio {
    SolicitudDominio transferir(Cliente cliente, String identificacion, String url) throws ExcepcionBaseDatos, ExcepcionNegocio;
}
