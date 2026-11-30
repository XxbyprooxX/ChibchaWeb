package edu.udistrital.ChibchaWeb.modelo.servicios.dto;

import java.util.Objects;

/**
 * Salida de ACC-002: el código del resultado, el mensaje para la pantalla y, si se inició, los datos de la sesión.
 *
 * @trace CU-ACC-002
 */
public record ResultadoInicioSesion(CodigoInicioSesion codigo, String mensaje, DatosSesion sesion) {
    public ResultadoInicioSesion {
        Objects.requireNonNull(codigo, "codigo");
        mensaje = mensaje == null ? "" : mensaje;
    }

    public static ResultadoInicioSesion rechazo(CodigoInicioSesion codigo, String mensaje) {
        return new ResultadoInicioSesion(codigo, mensaje, null);
    }

    public boolean exitoso() {
        return codigo == CodigoInicioSesion.SESION_INICIADA;
    }
}
