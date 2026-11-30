package edu.udistrital.ChibchaWeb.presentation.puertos;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionRed;

/**
 * Puerto de la interfaz gráfica: Iniciar sesión.
 *
 * @trace CU-ACC-002 DS-ACC-002
 */
public interface PuertoIniciarSesion {
    Usuario iniciarSesion(String nombreUsuario, char[] clave) throws ExcepcionBaseDatos, ExcepcionNegocio;
}
