package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.SitioWeb;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Ticket;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResumenTicket;

/**
 * Convierte un Ticket en lo que muestra la pantalla (los casos de uso de soporte no devuelven entidades, ADR-007).
 *
 * @trace CU-TCK-003
 */
final class ResumenesTicket {
    private ResumenesTicket() {
    }

    static ResumenTicket de(Ticket t) {
        return new ResumenTicket(t.id().orElse(null), t.titulo(), t.detalleAcciones(), t.comportamientoAnomalo(),
                t.fechaIncidente(), t.fechaCreacion(), t.reportante().cuenta().nombreUsuario(),
                t.sitioWeb().map(SitioWeb::nombre).orElse(""), t.nivelActual().numero(), t.estado().codigo(),
                t.solucion().orElse(""), t.fechaResolucion().orElse(null),
                t.atendidoPor().map(e -> e.cuenta().nombreUsuario()).orElse(""));
    }
}
