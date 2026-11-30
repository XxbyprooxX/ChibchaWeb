package edu.udistrital.ChibchaWeb.presentation.simulado.modelo;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Venta {
    private final long id;
    private final LocalDate fecha;
    private final BigDecimal valor;
    private EstadoVenta estado;
    private final PlanHosting plan;
    private final String cliente;

    public Venta(long id, LocalDate fecha, BigDecimal valor, EstadoVenta estado, PlanHosting plan, String cliente) {
        this.id = id;
        this.fecha = fecha;
        this.valor = valor;
        this.estado = estado;
        this.plan = plan;
        this.cliente = cliente;
    }

    public long getId() { return id; }
    public LocalDate getFecha() { return fecha; }
    public BigDecimal getValor() { return valor; }
    public EstadoVenta getEstado() { return estado; }
    public void setEstado(EstadoVenta estado) { this.estado = estado; }
    public PlanHosting getPlan() { return plan; }
    public String getCliente() { return cliente; }
}
