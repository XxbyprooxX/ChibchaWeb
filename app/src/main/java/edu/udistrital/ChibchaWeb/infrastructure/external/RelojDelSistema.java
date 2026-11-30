package edu.udistrital.ChibchaWeb.infrastructure.external;

import edu.udistrital.ChibchaWeb.application.ports.Reloj;

import java.time.LocalDate;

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
}
