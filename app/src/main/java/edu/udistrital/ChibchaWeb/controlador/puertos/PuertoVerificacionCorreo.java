package edu.udistrital.ChibchaWeb.controlador.puertos;

import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.*;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionRed;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.NotificadorCorreo;

/**
 * Puerto de la interfaz gráfica: Autenticación en dos pasos con un código enviado al correo.
 *
 * @trace CU-ACC-006 DS-ACC-006
 */
public interface PuertoVerificacionCorreo {
    NotificadorCorreo.CorreoEnviado enviarCodigo() throws ExcepcionNegocio, ExcepcionRed;
    boolean validar(String codigo) throws ExcepcionNegocio;
    int getEnviosRealizados();
    int getIntentosRestantes();
}
