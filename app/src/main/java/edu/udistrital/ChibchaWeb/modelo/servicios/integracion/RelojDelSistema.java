package edu.udistrital.ChibchaWeb.modelo.servicios.integracion;

import edu.udistrital.ChibchaWeb.modelo.servicios.ports.Reloj;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Reloj real del sistema; se inyecta desde el composition root (CLAUDE.md 5.5).
 *
 * @trace CU-ACC-005
 */
public class RelojDelSistema implements Reloj {
    @Override
    public LocalDate hoy() {
        return LocalDate.now();
    }

    @Override
    public LocalDateTime ahora() {
        return LocalDateTime.now();
    }
}
