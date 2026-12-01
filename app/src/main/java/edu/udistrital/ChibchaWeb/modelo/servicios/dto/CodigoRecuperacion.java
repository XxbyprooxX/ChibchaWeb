package edu.udistrital.ChibchaWeb.modelo.servicios.dto;

/**
 * Resultados de ACC-003, uno por rama de DA-ACC-003 (y las reglas de la decisión R1 = a).
 *
 * @trace CU-ACC-003 DA-ACC-003
 */
public enum CodigoRecuperacion {
    /** «¿Cuenta encontrada?» = Sí → «Generar enlace» → «Enviar enlace al correo registrado». */
    ENLACE_ENVIADO,
    /** «¿Cuenta encontrada?» = No. */
    CUENTA_NO_ENCONTRADA,
    /** «Actualizar contraseña en el almacén Usuario» → «cambio exitoso». */
    CLAVE_ACTUALIZADA,
    /** El enlace no existe, venció o ya se usó. */
    ENLACE_NO_VALIDO,
    /** La confirmación no coincide o la clave no es segura (R1 = a). */
    DATOS_NO_VALIDOS,
    /** Evento «Error de red al enviar el correo». */
    ERROR_RED,
    /** Evento «Error al conectar a la base de datos». */
    ERROR_CONEXION_BD
}
