package edu.udistrital.ChibchaWeb.modelo.servicios.dto;

/**
 * Resultados de ACC-002: la decisión "¿Credenciales válidas?" de DA-ACC-002 y las ramas break de DS-ACC-002.
 *
 * @trace CU-ACC-002 DA-ACC-002 DS-ACC-002
 */
public enum CodigoInicioSesion {
    /** FP. */
    SESION_INICIADA,
    /** FE-1: usuario inexistente o contraseña incorrecta. */
    CREDENCIALES_INVALIDAS,
    /** FE-1: cuenta bloqueada (ya estaba o se bloqueó al llegar al máximo de intentos). */
    CUENTA_BLOQUEADA,
    /** FE-1: cuenta inactiva. */
    CUENTA_INACTIVA,
    /** FE-1: cuenta pendiente de verificar el correo (solo entran cuentas ACTIVA). */
    CUENTA_NO_VERIFICADA,
    /** FE-2. */
    ERROR_CONEXION_BD
}
