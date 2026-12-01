package edu.udistrital.ChibchaWeb.modelo.servicios.dto;

import java.util.Objects;

/**
 * Resultado de un paso de ACC-003. Al enviar el enlace trae la cuenta y el correo al que se envió, para que el
 * formulario de nueva contraseña sepa de qué cuenta es el enlace.
 *
 * @trace CU-ACC-003
 */
public record ResultadoRecuperacion(CodigoRecuperacion codigo, String mensaje, String nombreUsuario, String correo) {
    public ResultadoRecuperacion {
        Objects.requireNonNull(codigo, "codigo");
        mensaje = mensaje == null ? "" : mensaje;
        nombreUsuario = nombreUsuario == null ? "" : nombreUsuario;
        correo = correo == null ? "" : correo;
    }

    public static ResultadoRecuperacion de(CodigoRecuperacion codigo, String mensaje) {
        return new ResultadoRecuperacion(codigo, mensaje, "", "");
    }

    public boolean exitoso() {
        return codigo == CodigoRecuperacion.ENLACE_ENVIADO || codigo == CodigoRecuperacion.CLAVE_ACTUALIZADA;
    }
}
