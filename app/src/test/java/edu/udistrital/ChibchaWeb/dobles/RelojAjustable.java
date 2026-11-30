package edu.udistrital.ChibchaWeb.dobles;

import edu.udistrital.ChibchaWeb.modelo.servicios.ports.Reloj;

import java.time.LocalDate;
import java.time.LocalDateTime;

/** Reloj de prueba que se puede adelantar (vigencia de tokens). */
public final class RelojAjustable implements Reloj {
    private LocalDateTime ahora;

    public RelojAjustable(LocalDateTime inicio) {
        this.ahora = inicio;
    }

    public void avanzarMinutos(long minutos) {
        ahora = ahora.plusMinutes(minutos);
    }

    @Override
    public LocalDate hoy() {
        return ahora.toLocalDate();
    }

    @Override
    public LocalDateTime ahora() {
        return ahora;
    }
}
