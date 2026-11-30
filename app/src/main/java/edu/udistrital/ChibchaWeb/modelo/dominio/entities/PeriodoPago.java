package edu.udistrital.ChibchaWeb.modelo.dominio.entities;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Periodo de pago del hosting (mensual, trimestral…).
 *
 * @trace dominio:PeriodoPago
 */
public class PeriodoPago extends CatalogoBase {
    private static final BigDecimal CIEN = BigDecimal.valueOf(100);

    private final int numeroMeses;
    private final BigDecimal porcentajeDescuento;

    public PeriodoPago(Long id, String codigo, String nombre, int numeroMeses, BigDecimal porcentajeDescuento) {
        super(id, codigo, nombre);
        this.numeroMeses = numeroMeses;
        this.porcentajeDescuento = porcentajeDescuento;
    }

    public BigDecimal aplicarDescuento(BigDecimal valor) {
        BigDecimal descuento = valor.multiply(porcentajeDescuento).divide(CIEN, 2, RoundingMode.HALF_UP);
        return valor.subtract(descuento);
    }

    public int numeroMeses() {
        return numeroMeses;
    }
}
