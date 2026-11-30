package edu.udistrital.ChibchaWeb.presentation.simulado.servicio;

import edu.udistrital.ChibchaWeb.presentation.puertos.PuertoSesionGui;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Usuario;

import java.util.List;

/** Abre la sesión estática de la GUI heredada con la cuenta del almacén en memoria (transición, ADR-003). */
public final class SesionSimulada implements PuertoSesionGui {
    @Override
    public Usuario abrir(String nombreUsuario, List<String> modulosHabilitados) {
        Usuario usuario = AlmacenDatos.get().usuarios.stream()
                .filter(u -> u.getNombreUsuario().equalsIgnoreCase(nombreUsuario)).findFirst()
                .orElseThrow(() -> new IllegalStateException("La cuenta autenticada no está en el almacén: " + nombreUsuario));
        Sesion.iniciar(usuario, modulosHabilitados);
        return usuario;
    }
}
