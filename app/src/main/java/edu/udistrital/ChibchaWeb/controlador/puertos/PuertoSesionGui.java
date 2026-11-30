package edu.udistrital.ChibchaWeb.controlador.puertos;

import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Usuario;

import java.util.List;

/**
 * Abre la sesión de la interfaz cuando ACC-002 autentica al usuario, para que las pantallas (y los CU que siguen
 * simulados) vean al usuario en sesión y solo los módulos que su Rol habilita.
 *
 * @trace CU-ACC-002
 */
public interface PuertoSesionGui {
    Usuario abrir(String nombreUsuario, List<String> modulosHabilitados);
}
