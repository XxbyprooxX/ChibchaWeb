package edu.udistrital.ChibchaWeb.modelo.servicios.dto;

import java.util.List;

/**
 * Resultado de TCK-003: la lista (vacía = «búsqueda sin resultados») o el error de base de datos.
 *
 * @trace CU-TCK-003 DA-TCK-003
 */
public record ListadoTickets(List<ResumenTicket> tickets, boolean errorConexionBd, String mensaje) {
    public ListadoTickets {
        tickets = tickets == null ? List.of() : List.copyOf(tickets);
        mensaje = mensaje == null ? "" : mensaje;
    }

    public static ListadoTickets de(List<ResumenTicket> tickets) {
        return new ListadoTickets(tickets, false, "");
    }

    public static ListadoTickets sinConexion(String mensaje) {
        return new ListadoTickets(List.of(), true, mensaje);
    }
}
