package edu.udistrital.ChibchaWeb.modelo.dominio.repositories;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Ticket;

import java.util.List;
import java.util.Optional;

/**
 * Repository del agregado Ticket (modelo v15: {@code IRepositorioTickets}).
 *
 * @trace dominio:IRepositorioTickets CU-TCK-002 CU-TCK-003 CU-TCK-004 CU-TCK-005
 */
public interface IRepositorioTickets {
    /** Guarda el ticket nuevo o sus cambios (nivel, estado, técnico y solución). @return el id del ticket */
    Long guardar(Ticket ticket);

    Optional<Ticket> buscarPorId(Long id);

    /** Tickets que cumplen el criterio, del más reciente al más antiguo. */
    List<Ticket> buscarPorCriterio(CriterioTickets criterio);
}
