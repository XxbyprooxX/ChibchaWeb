package edu.udistrital.ChibchaWeb.modelo.dominio.entities;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * Sitio web alojado de un cliente, con su plan de hosting [1] y su periodo de pago [1].
 *
 * @trace dominio:SitioWeb
 */
public class SitioWeb extends EntidadBase {
    private final String nombre;
    private PlanHosting plan;
    private PeriodoPago periodoPago;
    private final boolean activo;

    public SitioWeb(Long id, String nombre, PlanHosting plan, PeriodoPago periodoPago, boolean activo) {
        super(id);
        this.nombre = nombre == null ? "" : nombre.trim();
        this.plan = Objects.requireNonNull(plan, "plan");
        this.periodoPago = Objects.requireNonNull(periodoPago, "periodoPago");
        this.activo = activo;
    }

    /** Valor por periodo = precio del plan × meses del periodo, con el descuento del periodo. */
    public BigDecimal calcularValorPeriodo() {
        return periodoPago.aplicarDescuento(plan.calcularValor(periodoPago.numeroMeses()));
    }

    /** CLI-002 «Modo de Pago» (U1 = a): el cliente cambia el paquete de hosting y el plan de pago del sitio. */
    public void cambiarPlan(PlanHosting nuevoPlan, PeriodoPago nuevoPeriodo) {
        this.plan = Objects.requireNonNull(nuevoPlan, "plan");
        this.periodoPago = Objects.requireNonNull(nuevoPeriodo, "periodoPago");
    }

    public boolean estaActivo() {
        return activo;
    }

    public String nombre() {
        return nombre;
    }

    // ---------------------------------------------------------------- lectura para el Repository (ACC-004)
    public PlanHosting plan() {
        return plan;
    }

    public PeriodoPago periodoPago() {
        return periodoPago;
    }
}
