package edu.udistrital.ChibchaWeb.presentation.simulado.modelo;

import java.math.BigDecimal;

public class PlanHosting extends ItemCatalogo {
    private final BigDecimal precioMensual;

    public PlanHosting(String codigo, String nombre, String descripcion, BigDecimal precioMensual) {
        super(codigo, nombre, descripcion);
        this.precioMensual = precioMensual;
    }

    public BigDecimal getPrecioMensual() { return precioMensual; }
}
