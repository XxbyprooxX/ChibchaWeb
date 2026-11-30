package edu.udistrital.ChibchaWeb.modelo.dominio.entities;

import java.math.BigDecimal;

/**
 * Paquete de hosting (Plata, Oro, Platino).
 *
 * @trace dominio:PlanHosting
 */
public class PlanHosting extends CatalogoBase {
    private final BigDecimal precioMensual;

    public PlanHosting(Long id, String codigo, String nombre, BigDecimal precioMensual) {
        super(id, codigo, nombre);
        this.precioMensual = precioMensual;
    }

    public BigDecimal calcularValor(int meses) {
        return precioMensual.multiply(BigDecimal.valueOf(meses));
    }
}
