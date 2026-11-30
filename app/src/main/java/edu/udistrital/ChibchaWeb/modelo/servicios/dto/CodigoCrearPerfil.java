package edu.udistrital.ChibchaWeb.modelo.servicios.dto;

/**
 * Resultados de guardar el perfil en ACC-004, uno por rama de DA-ACC-004.
 *
 * @trace CU-ACC-004 DA-ACC-004
 */
public enum CodigoCrearPerfil {
    /** FP: «Guardar credenciales» y «Guardar datos del cliente» → «registro exitoso». */
    PERFIL_CREADO,
    /** «¿Correo verificado?» = No → «correo no verificado». */
    CORREO_NO_VERIFICADO,
    /** ACC-005 (incluido de nuevo antes de guardar) rechazó los datos. */
    DATOS_NO_VALIDOS,
    /** Evento «Error al conectar a la base de datos». */
    ERROR_CONEXION_BD
}
