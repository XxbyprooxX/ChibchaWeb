package edu.udistrital.ChibchaWeb.modelo.dominio.entities;

/**
 * Propósito de un {@link TokenSeguridad}: verificación del correo (ACC-006) o recuperación de la contraseña (ACC-003).
 *
 * @trace dominio:TipoToken CU-ACC-006
 */
public enum TipoToken {
    VERIFICACION_CORREO,
    RECUPERACION_CREDENCIAL
}
