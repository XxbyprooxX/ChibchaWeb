package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoInicioSesion;

/**
 * Interfaz de la Capa de Servicios del caso de uso CU-ACC-002 Iniciar Sesión.
 * La GUI (controlador) depende solo de ella y {@link ServicioIniciarSesion} la implementa (plan v16, punto 1).
 *
 * @trace CU-ACC-002 DS-ACC-002 DA-ACC-002
 */
public interface IniciarSesion {
    ResultadoInicioSesion iniciarSesion(String nombreUsuario, String credencial);
}
