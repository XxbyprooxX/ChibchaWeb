package edu.udistrital.ChibchaWeb.controlador.puertos;

import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.*;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionRed;

/**
 * Puerto de la interfaz gráfica: Iniciar sesión.
 *
 * @trace CU-ACC-002 DS-ACC-002
 */
public interface PuertoIniciarSesion {
    Usuario iniciarSesion(String nombreUsuario, char[] clave) throws ExcepcionBaseDatos, ExcepcionNegocio;
}
