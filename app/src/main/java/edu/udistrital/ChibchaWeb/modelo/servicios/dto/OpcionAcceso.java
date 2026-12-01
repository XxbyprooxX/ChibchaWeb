package edu.udistrital.ChibchaWeb.modelo.servicios.dto;

/**
 * Opciones de acceso que muestra ACC-001 («Mostrar opciones de acceso: Iniciar Sesión, Crear Perfil y Recuperar
 * Contraseña»). Cada una es el punto de extensión de un CU que extiende a ACC-001.
 *
 * @trace CU-ACC-001 DA-ACC-001
 */
public enum OpcionAcceso {
    /** «extend» CU-ACC-002. */
    INICIAR_SESION,
    /** «extend» CU-ACC-004. */
    CREAR_PERFIL,
    /** «extend» CU-ACC-003. */
    RECUPERAR_CONTRASENA
}
