package edu.udistrital.ChibchaWeb.presentation.simulado.modelo;

import java.math.BigDecimal;

public class PeriodoPago extends ItemCatalogo {
    private final int numeroMeses;
    private final BigDecimal porcentajeDescuento;

    public PeriodoPago(String codigo, String nombre, int numeroMeses, BigDecimal porcentajeDescuento) {
        super(codigo, nombre, numeroMeses + " mes(es)");
        this.numeroMeses = numeroMeses;
        this.porcentajeDescuento = porcentajeDescuento;
    }

    public int getNumeroMeses() { return numeroMeses; }
    public BigDecimal getPorcentajeDescuento() { return porcentajeDescuento; }
}
