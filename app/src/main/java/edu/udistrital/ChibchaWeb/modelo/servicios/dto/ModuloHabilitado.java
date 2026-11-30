package edu.udistrital.ChibchaWeb.modelo.servicios.dto;

/**
 * Módulo que la ventana principal muestra al usuario en sesión (RF-31).
 *
 * @trace CU-ACC-002
 */
public record ModuloHabilitado(String codigo, String nombre, String rutaVista, int orden) {
}
