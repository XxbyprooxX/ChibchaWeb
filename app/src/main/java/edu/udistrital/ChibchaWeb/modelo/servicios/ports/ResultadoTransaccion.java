package edu.udistrital.ChibchaWeb.modelo.servicios.ports;

import java.util.Objects;

/**
 * Respuesta de la franquicia a un cargo (modelo v15: {@code ResultadoTransaccion} de {@code IPasarelaPago}).
 *
 * @trace CU-PAG-002
 */
public record ResultadoTransaccion(boolean aprobado, String codigoAutorizacion) {
    public ResultadoTransaccion {
        codigoAutorizacion = aprobado ? Objects.requireNonNull(codigoAutorizacion, "codigoAutorizacion") : "";
    }

    public static ResultadoTransaccion aprobado(String codigoAutorizacion) {
        return new ResultadoTransaccion(true, codigoAutorizacion);
    }

    public static ResultadoTransaccion rechazado() {
        return new ResultadoTransaccion(false, "");
    }
}
