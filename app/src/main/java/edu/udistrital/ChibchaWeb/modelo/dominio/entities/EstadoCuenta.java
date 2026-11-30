package edu.udistrital.ChibchaWeb.modelo.dominio.entities;

/**
 * Estados de una cuenta de Usuario. Se mantiene como enumeración (conjunto técnico cerrado; modelo v15).
 *
 * @trace dominio:EstadoCuenta CU-ACC-002
 */
public enum EstadoCuenta {
    /** Perfil creado y correo aún no verificado (ACC-004/ACC-006). */
    PENDIENTE_VERIFICACION,
    /** Cuenta habilitada para iniciar sesión. */
    ACTIVA,
    /** Bloqueada por superar el máximo de intentos. */
    BLOQUEADA,
    /** Cuenta deshabilitada. */
    INACTIVA
}
