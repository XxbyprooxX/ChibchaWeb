package edu.udistrital.ChibchaWeb.presentation.puertos;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionRed;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.NotificadorCorreo;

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
