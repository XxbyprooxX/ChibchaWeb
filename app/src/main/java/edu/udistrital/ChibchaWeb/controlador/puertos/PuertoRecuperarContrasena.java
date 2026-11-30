package edu.udistrital.ChibchaWeb.controlador.puertos;

import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.*;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionRed;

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
