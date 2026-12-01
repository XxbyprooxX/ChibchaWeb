package edu.udistrital.ChibchaWeb.modelo.dominio.repositories;

import java.time.LocalDate;

/**
 * Criterio de {@code repositorioTickets.buscarPorCriterio} (TCK-003: fecha, estado, ID y nivel). Un campo nulo no
 * filtra. {@code idReportante} limita a los tickets de un cliente (K4).
 *
 * @trace dominio:IRepositorioTickets CU-TCK-003
 */
public record CriterioTickets(Long id, String codigoEstado, Integer numeroNivel, LocalDate desde, LocalDate hasta,
                              Long idReportante) {
    public static CriterioTickets todos() {
        return new CriterioTickets(null, null, null, null, null, null);
    }

    public CriterioTickets delReportante(Long idCliente) {
        return new CriterioTickets(id, codigoEstado, numeroNivel, desde, hasta, idCliente);
    }
}
