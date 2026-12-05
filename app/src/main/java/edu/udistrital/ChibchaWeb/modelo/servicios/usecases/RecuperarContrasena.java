package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoRecuperacion;

/**
 * Interfaz de la Capa de Servicios del caso de uso CU-ACC-003 Recuperar Contraseña, con una operación por paso de
 * sistema. La GUI (controlador) depende solo de ella y {@link ServicioRecuperarContrasena} la implementa (plan v16,
 * punto 1).
 *
 * @trace CU-ACC-003 DA-ACC-003
 */
public interface RecuperarContrasena {
    /** Dirección del enlace que llega al correo; el código va al final. */
    String ENLACE = "https://chibchaweb.co/recuperar?token=";

    /** Busca la cuenta por usuario o correo y envía el enlace de recuperación. */
    ResultadoRecuperacion solicitarRecuperacion(String correoOUsuario);

    /** Guarda la nueva contraseña si el enlace es vigente y la confirmación coincide. */
    ResultadoRecuperacion restablecerCredencial(String nombreUsuario, String codigo, String nueva, String confirmacion);
}
