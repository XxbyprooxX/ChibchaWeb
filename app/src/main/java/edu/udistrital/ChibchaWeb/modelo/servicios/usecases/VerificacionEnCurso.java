package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.EstadoCuenta;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Usuario;

import java.util.Objects;

/**
 * Verificación de un correo mientras el formulario de ACC-006 está abierto (decisión P1 = A). La cuenta candidata
 * (PENDIENTE_VERIFICACION) guarda en memoria su {@code TokenSeguridad}, y no se escribe nada en la base hasta que
 * ACC-004 guarde el perfil con el correo verificado. La GUI la conserva sin ver el dominio.
 *
 * @trace CU-ACC-006 DA-ACC-006
 */
public final class VerificacionEnCurso {
    private final String correo;
    private final Usuario cuenta;

    VerificacionEnCurso(String correo, Usuario cuenta) {
        this.correo = Objects.requireNonNull(correo, "correo").trim();
        this.cuenta = Objects.requireNonNull(cuenta, "cuenta");
    }

    /** Parámetro de actividad {@code correo} de DA-ACC-006, con una cuenta candidata nueva. */
    public static VerificacionEnCurso para(String correo) {
        return new VerificacionEnCurso(correo, new Usuario(null, ""));
    }

    public String correo() {
        return correo;
    }

    /** Parámetro de salida {@code correoVerificado} de DA-ACC-006. */
    public boolean correoVerificado() {
        return cuenta.estadoCuenta() == EstadoCuenta.ACTIVA;
    }

    Usuario cuenta() {
        return cuenta;
    }
}
