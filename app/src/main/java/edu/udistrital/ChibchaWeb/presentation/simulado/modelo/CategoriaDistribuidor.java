package edu.udistrital.ChibchaWeb.presentation.simulado.modelo;

import java.math.BigDecimal;

public class CategoriaDistribuidor extends ItemCatalogo {
    private final BigDecimal porcentajeComision;
    private final int ventasActivasMinimas;
    private final int ventasActivasMaximas;

    public CategoriaDistribuidor(String codigo, String nombre, BigDecimal porcentajeComision,
                                 int ventasActivasMinimas, int ventasActivasMaximas) {
        super(codigo, nombre, "Comisión " + porcentajeComision.stripTrailingZeros().toPlainString() + "%");
        this.porcentajeComision = porcentajeComision;
        this.ventasActivasMinimas = ventasActivasMinimas;
        this.ventasActivasMaximas = ventasActivasMaximas;
    }

    public BigDecimal getPorcentajeComision() { return porcentajeComision; }
    public int getVentasActivasMinimas() { return ventasActivasMinimas; }
    public int getVentasActivasMaximas() { return ventasActivasMaximas; }

    public boolean aplicaPara(int ventasActivas) {
        return ventasActivas >= ventasActivasMinimas && ventasActivas <= ventasActivasMaximas;
    }
}
