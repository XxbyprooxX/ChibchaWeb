package edu.udistrital.ChibchaWeb.dobles;

import edu.udistrital.ChibchaWeb.application.ports.IPasarelaPago;
import edu.udistrital.ChibchaWeb.domain.entities.TarjetaCredito;

/** Pasarela de prueba: aprueba salvo que se le pida rechazar, y recuerda si la consultaron. */
public final class PasarelaPagoFalsa implements IPasarelaPago {
    private boolean aprueba = true;
    private boolean consultada;

    public void rechazar() {
        aprueba = false;
    }

    public boolean consultada() {
        return consultada;
    }

    @Override
    public boolean validarTarjeta(TarjetaCredito tarjeta) {
        consultada = true;
        return aprueba;
    }
}
