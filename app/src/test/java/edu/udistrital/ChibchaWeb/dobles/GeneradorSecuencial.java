package edu.udistrital.ChibchaWeb.dobles;

import edu.udistrital.ChibchaWeb.modelo.servicios.ports.GeneradorCodigo;

/** Generador de prueba: 111111, 222222, 333333… para saber qué código se envió. */
public final class GeneradorSecuencial implements GeneradorCodigo {
    private int siguiente = 1;

    @Override
    public String generar() {
        String codigo = String.valueOf(siguiente % 10).repeat(6);
        siguiente++;
        return codigo;
    }
}
