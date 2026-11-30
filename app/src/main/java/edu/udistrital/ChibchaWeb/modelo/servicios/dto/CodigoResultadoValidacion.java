package edu.udistrital.ChibchaWeb.modelo.servicios.dto;

/**
 * Resultados exactos de ACC-005 ("Asignar resultado: ..." de DA-ACC-005).
 *
 * @trace CU-ACC-005 DA-ACC-005
 */
public enum CodigoResultadoValidacion {
    /** FP y FA-1. */
    DATOS_VALIDOS,
    /** FE-1. */
    ESTRUCTURA_NO_VALIDA,
    /** FE-2. */
    DATOS_YA_REGISTRADOS,
    /** FE-3. */
    TARJETA_NO_VALIDA,
    /** FE-4. */
    ERROR_CONEXION_BD
}
