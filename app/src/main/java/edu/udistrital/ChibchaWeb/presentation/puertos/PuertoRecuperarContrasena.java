package edu.udistrital.ChibchaWeb.presentation.puertos;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionRed;

/**
 * Puerto de la interfaz gráfica: Recuperar contraseña (enlace por correo y nueva clave).
 *
 * @trace CU-ACC-003
 */
public interface PuertoRecuperarContrasena {
    String solicitarRecuperacion(String correoOUsuario) throws ExcepcionBaseDatos, ExcepcionNegocio, ExcepcionRed;
    String correoDeToken(String token);
    void cambiarContrasena(String token, char[] nueva, char[] confirmacion) throws ExcepcionBaseDatos, ExcepcionNegocio;
}
