package edu.udistrital.ChibchaWeb.dobles;

import edu.udistrital.ChibchaWeb.modelo.servicios.ports.Reloj;

import java.time.LocalDate;
import java.time.LocalDateTime;

/** Reloj de prueba con un instante fijo. */
public record RelojFijo(LocalDateTime ahora) implements Reloj {
    /** Para las pruebas a las que solo les importa la fecha. */
    public RelojFijo(LocalDate hoy) {
        this(hoy.atStartOfDay());
    }

    @Override
    public LocalDate hoy() {
        return ahora.toLocalDate();
    }
}
