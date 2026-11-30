package edu.udistrital.ChibchaWeb.modelo.dominio.entities;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Comparator;
import java.util.Optional;

/**
 * Categoría del distribuidor (Básico/Premium) con su rango de ventas activas y su porcentaje de comisión.
 *
 * @trace dominio:CategoriaDistribuidor
 */
public class CategoriaDistribuidor extends CatalogoBase {
    private final BigDecimal porcentajeComision;
    private final int ventasActivasMinimas;
    private final Integer ventasActivasMaximas;

    public CategoriaDistribuidor(Long id, String codigo, String nombre, BigDecimal porcentajeComision,
                                 int ventasActivasMinimas, Integer ventasActivasMaximas) {
        super(id, codigo, nombre);
        this.porcentajeComision = porcentajeComision;
        this.ventasActivasMinimas = ventasActivasMinimas;
        this.ventasActivasMaximas = ventasActivasMaximas;
    }

    public boolean aplicaPara(int cantidadVentasActivas) {
        return cantidadVentasActivas >= ventasActivasMinimas
                && (ventasActivasMaximas == null || cantidadVentasActivas <= ventasActivasMaximas);
    }

    /** Categoría inicial de un distribuidor nuevo: la de menor umbral de ventas (modelo v15, DIST-002). */
    public static Optional<CategoriaDistribuidor> inicial(Collection<CategoriaDistribuidor> categorias) {
        return categorias.stream().min(Comparator.comparingInt(c -> c.ventasActivasMinimas));
    }

    public BigDecimal porcentajeComision() {
        return porcentajeComision;
    }
}
