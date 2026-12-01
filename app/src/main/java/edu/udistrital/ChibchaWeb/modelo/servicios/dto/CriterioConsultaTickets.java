package edu.udistrital.ChibchaWeb.modelo.servicios.dto;

import java.time.LocalDate;

/**
 * Filtros de TCK-003 (fecha, estado, ID y nivel). Un campo vacío o nulo no filtra. El ID acepta «TCK-00012» o «12».
 *
 * @trace CU-TCK-003 DA-TCK-003
 */
public record CriterioConsultaTickets(String id, String codigoEstado, Integer numeroNivel, LocalDate desde,
                                      LocalDate hasta) {
    public static CriterioConsultaTickets todos() {
        return new CriterioConsultaTickets("", null, null, null, null);
    }
}
