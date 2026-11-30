package edu.udistrital.ChibchaWeb.application.ports;

import java.time.LocalDate;

/**
 * Fecha actual inyectada (CLAUDE.md 5.5): el dominio no lee el reloj del sistema y las pruebas son deterministas.
 *
 * @trace CU-ACC-005
 */
public interface Reloj {
    LocalDate hoy();
}
