package edu.udistrital.ChibchaWeb.modelo.servicios.dto;

/**
 * Resultados de ACC-006, uno por rama de DA-ACC-006 o fragmento de DS-ACC-006.
 *
 * @trace CU-ACC-006 DA-ACC-006
 */
public enum CodigoVerificacionCorreo {
    /** FP / FA-1: código generado y enviado al correo. */
    CODIGO_ENVIADO,
    /** FP: «Registrar correo como verificado». */
    CORREO_VERIFICADO,
    /** FE-1: «Mostrar mensaje de código inválido» (también un código vencido). */
    CODIGO_INVALIDO,
    /** FE-2: «¿Envíos realizados < 5?» = No. */
    LIMITE_ENVIOS,
    /** FE-4: evento «Error de red al enviar el correo». */
    ERROR_RED,
    /** FE-5: 3 intentos fallidos del código (DS-ACC-006, decisión P2). */
    INTENTOS_AGOTADOS,
    /** No se pudieron leer los parámetros de la empresa (base de datos o catálogo incompleto). */
    ERROR_DATOS
}
