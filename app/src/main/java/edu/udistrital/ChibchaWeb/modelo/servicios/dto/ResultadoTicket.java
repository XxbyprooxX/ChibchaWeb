package edu.udistrital.ChibchaWeb.modelo.servicios.dto;

import java.util.Objects;
import java.util.Optional;

/**
 * Resultado de TCK-002, TCK-004 y TCK-005 con el ticket como quedó.
 *
 * @trace CU-TCK-002 CU-TCK-004 CU-TCK-005
 */
public record ResultadoTicket(Codigo codigo, String mensaje, ResumenTicket ticket) {
    public enum Codigo {
        /** Ticket registrado, escalado o actualizado. */
        TICKET_GUARDADO,
        /** Datos incompletos o no válidos (no se guarda nada). */
        DATOS_NO_VALIDOS,
        /** El estado del ticket o el nivel del técnico no permiten la operación (State). */
        OPERACION_NO_PERMITIDA,
        /** Evento «Error al conectar a la base de datos». */
        ERROR_CONEXION_BD
    }

    public ResultadoTicket {
        Objects.requireNonNull(codigo, "codigo");
        mensaje = mensaje == null ? "" : mensaje;
    }

    public static ResultadoTicket de(Codigo codigo, String mensaje) {
        return new ResultadoTicket(codigo, mensaje, null);
    }

    public Optional<ResumenTicket> ticketGuardado() {
        return Optional.ofNullable(ticket);
    }
}
