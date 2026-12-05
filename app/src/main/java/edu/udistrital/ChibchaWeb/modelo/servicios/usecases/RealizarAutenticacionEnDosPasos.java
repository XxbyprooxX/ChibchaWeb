package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoVerificacionCorreo;

/**
 * Interfaz de la Capa de Servicios del caso de uso CU-ACC-006 Realizar Autenticación en Dos Pasos, con una operación
 * por paso de sistema. La GUI (controlador) depende solo de ella y {@link ServicioAutenticacionEnDosPasos} la
 * implementa (plan v16, punto 1).
 *
 * @trace CU-ACC-006 DS-ACC-006 DA-ACC-006
 */
public interface RealizarAutenticacionEnDosPasos {
    /** Genera y envía (o reenvía) el código de verificación al correo. */
    ResultadoVerificacionCorreo enviarCodigo(VerificacionEnCurso verificacion);

    /** Valida el código ingresado y, si coincide, registra el correo como verificado. */
    ResultadoVerificacionCorreo verificarCodigo(VerificacionEnCurso verificacion, String codigo);
}
