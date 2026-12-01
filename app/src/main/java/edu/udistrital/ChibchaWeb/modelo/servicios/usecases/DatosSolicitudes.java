package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.SolicitudEliminacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.DatosSolicitudEliminacion;

/**
 * Convierte una SolicitudEliminacion del dominio en el DTO que entrega la Capa de Servicios.
 *
 * @trace CU-CLI-003 CU-CLI-004
 */
final class DatosSolicitudes {
    private DatosSolicitudes() {
    }

    static DatosSolicitudEliminacion de(SolicitudEliminacion s) {
        return new DatosSolicitudEliminacion(s.id().orElse(null), s.solicitante().cuenta().nombreUsuario(),
                s.solicitante().nombreCompleto(), s.fechaSolicitud(), s.motivo(), s.estado().name());
    }
}
