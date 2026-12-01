package edu.udistrital.ChibchaWeb.modelo.servicios.dto;

import java.util.Objects;

/**
 * Resultado de PAG-002 para la pantalla: el estado del cargo, el código de autorización (vacío si no se aprobó) y el
 * número de la tarjeta cobrada.
 *
 * @trace CU-PAG-002 DA-PAG-002
 */
public record ResultadoCargo(Codigo codigo, String mensaje, String codigoAutorizacion, String numeroTarjeta) {
    public enum Codigo {
        /** «¿Pago aprobado?» = Sí. */
        PAGO_APROBADO,
        /** «¿Pago aprobado?» = No. */
        PAGO_RECHAZADO,
        /** Pagador, tarjeta, monto o motivo no válidos (no se envía nada a la franquicia). */
        DATOS_NO_VALIDOS,
        /** Evento «Error al conectar a la base de datos». */
        ERROR_CONEXION_BD
    }

    public ResultadoCargo {
        Objects.requireNonNull(codigo, "codigo");
        mensaje = mensaje == null ? "" : mensaje;
        codigoAutorizacion = codigoAutorizacion == null ? "" : codigoAutorizacion;
        numeroTarjeta = numeroTarjeta == null ? "" : numeroTarjeta;
    }

    public static ResultadoCargo de(Codigo codigo, String mensaje) {
        return new ResultadoCargo(codigo, mensaje, "", "");
    }
}
