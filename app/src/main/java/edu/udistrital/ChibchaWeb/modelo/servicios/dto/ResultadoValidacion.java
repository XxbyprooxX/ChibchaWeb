package edu.udistrital.ChibchaWeb.modelo.servicios.dto;

import java.util.Objects;

/**
 * Salida de ACC-005 (parámetro datosValidos) y de la verificación de tarjeta.
 *
 * @trace CU-ACC-005 DA-ACC-005
 */
public record ResultadoValidacion(CodigoResultadoValidacion codigo, String mensaje) {

    public ResultadoValidacion {
        Objects.requireNonNull(codigo, "codigo");
        mensaje = mensaje == null ? "" : mensaje;
    }

    public static ResultadoValidacion datosValidos() {
        return new ResultadoValidacion(CodigoResultadoValidacion.DATOS_VALIDOS, "");
    }

    /** Verdadero solo si el código es DATOS_VALIDOS. */
    public boolean valido() {
        return codigo == CodigoResultadoValidacion.DATOS_VALIDOS;
    }
}
