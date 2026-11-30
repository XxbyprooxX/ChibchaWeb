package edu.udistrital.ChibchaWeb.modelo.servicios.ports;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Fecha actual inyectada (CLAUDE.md 5.5): el dominio no lee el reloj del sistema y las pruebas son deterministas.
 *
 * @trace CU-ACC-005 CU-ACC-002
 */
public interface Reloj {
    LocalDate hoy();

    /** Fecha y hora actuales (último acceso de ACC-002). */
    LocalDateTime ahora();
}
