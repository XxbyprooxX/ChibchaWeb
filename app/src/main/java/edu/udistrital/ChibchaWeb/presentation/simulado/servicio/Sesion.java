package edu.udistrital.ChibchaWeb.presentation.simulado.servicio;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Persona;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Rol;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Usuario;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Modulo;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.Set;

/** Sesión del usuario autenticado (Sesion del modelo de servicios). */
public final class Sesion {
    private static Usuario usuarioActual;
    private static LocalDateTime inicio;
    /** Módulos habilitados por el Rol (ACC-002, RF-31); null si la sesión la abrió un servicio todavía simulado. */
    private static Set<String> modulosHabilitados;

    private Sesion() {
    }

    public static void iniciar(Usuario usuario) {
        usuarioActual = usuario;
        inicio = LocalDateTime.now();
        modulosHabilitados = null;
    }

    /** Sesión abierta por ACC-002 con los módulos que el Rol habilita (códigos de ModuloSistema). */
    public static void iniciar(Usuario usuario, Collection<String> modulos) {
        iniciar(usuario);
        modulosHabilitados = Set.copyOf(modulos);
    }

    public static void cerrar() {
        usuarioActual = null;
        inicio = null;
        modulosHabilitados = null;
    }

    /** ¿La ventana principal muestra este módulo? Inicio siempre; el resto según el Rol del usuario en sesión. */
    public static boolean permite(Modulo modulo) {
        if (modulo == Modulo.INICIO) {
            return true;
        }
        return modulosHabilitados != null ? modulosHabilitados.contains(modulo.name()) : modulo.permite(rol());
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
