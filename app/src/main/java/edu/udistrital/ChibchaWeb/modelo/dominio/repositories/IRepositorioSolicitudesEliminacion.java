package edu.udistrital.ChibchaWeb.modelo.dominio.repositories;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.SolicitudEliminacion;

import java.util.List;
import java.util.Optional;

/**
 * Repository del agregado SolicitudEliminacion (CLI-003, CLI-004).
 *
 * @trace dominio:IRepositorioSolicitudesEliminacion CU-CLI-003 CU-CLI-004
 */
public interface IRepositorioSolicitudesEliminacion {
    /** Solicitud elegida en la lista de CLI-003. */
    Optional<SolicitudEliminacion> buscarPorId(Long id);

    /** Solicitudes en estado PENDIENTE, de la más reciente a la más antigua (lista de CLI-003). */
    List<SolicitudEliminacion> buscarPendientes();

    /**
     * Guarda una solicitud nueva o modificada. Al atenderla guarda también el estado de la cuenta del solicitante
     * (eliminación lógica de CLI-003), en la misma transacción.
     */
    void guardar(SolicitudEliminacion solicitud);
}
