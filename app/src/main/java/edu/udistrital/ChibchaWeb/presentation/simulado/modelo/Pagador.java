package edu.udistrital.ChibchaWeb.presentation.simulado.modelo;

import java.util.ArrayList;
import java.util.List;

/** Persona con capacidad de pago mediante tarjetas de crédito (clientes y distribuidores). */
public abstract class Pagador extends Persona {
    private final List<TarjetaCredito> tarjetas = new ArrayList<>();

    protected Pagador(long id) {
        super(id);
    }

    public List<TarjetaCredito> getTarjetas() {
        return tarjetas;
    }

    public TarjetaCredito getTarjetaPredeterminada() {
        return tarjetas.stream().filter(TarjetaCredito::isPredeterminada).findFirst()
                .orElse(tarjetas.isEmpty() ? null : tarjetas.get(0));
    }
}
