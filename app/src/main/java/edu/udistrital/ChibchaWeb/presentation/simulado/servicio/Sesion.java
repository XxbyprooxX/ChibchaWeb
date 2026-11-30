package edu.udistrital.ChibchaWeb.presentation.simulado.servicio;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Persona;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Rol;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Usuario;

import java.time.LocalDateTime;

/** Sesión del usuario autenticado (Sesion del modelo de servicios). */
public final class Sesion {
    private static Usuario usuarioActual;
    private static LocalDateTime inicio;

    private Sesion() {
    }

    public static void iniciar(Usuario usuario) {
        usuarioActual = usuario;
        inicio = LocalDateTime.now();
    }

    public static void cerrar() {
        usuarioActual = null;
        inicio = null;
    }

    public static boolean activa() {
        return usuarioActual != null;
    }

    public static Usuario usuario() {
        return usuarioActual;
    }

    public static Persona persona() {
        return usuarioActual == null ? null : usuarioActual.getPersona();
    }

    public static Rol rol() {
        return usuarioActual == null ? null : usuarioActual.getRol();
    }

    public static LocalDateTime inicio() {
        return inicio;
    }
}
