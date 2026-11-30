package edu.udistrital.ChibchaWeb.presentation.simulado.modelo;

import java.math.BigDecimal;
import java.time.LocalDate;

public class ChequeComision {
    private final String numero;
    private final LocalDate fechaEmision;
    private final BigDecimal valor;
    private final BigDecimal porcentajeAplicado;
    private final BigDecimal totalVentasBase;
    private final int cantidadVentasActivas;
    private final Distribuidor beneficiario;
    private final CategoriaDistribuidor categoriaAplicada;

    public ChequeComision(String numero, LocalDate fechaEmision, BigDecimal valor, BigDecimal porcentajeAplicado,
                          BigDecimal totalVentasBase, int cantidadVentasActivas, Distribuidor beneficiario,
                          CategoriaDistribuidor categoriaAplicada) {
        this.numero = numero;
        this.fechaEmision = fechaEmision;
        this.valor = valor;
        this.porcentajeAplicado = porcentajeAplicado;
        this.totalVentasBase = totalVentasBase;
        this.cantidadVentasActivas = cantidadVentasActivas;
        this.beneficiario = beneficiario;
        this.categoriaAplicada = categoriaAplicada;
    }

    public String getNumero() { return numero; }
    public LocalDate getFechaEmision() { return fechaEmision; }
    public BigDecimal getValor() { return valor; }
    public BigDecimal getPorcentajeAplicado() { return porcentajeAplicado; }
    public BigDecimal getTotalVentasBase() { return totalVentasBase; }
    public int getCantidadVentasActivas() { return cantidadVentasActivas; }
    public Distribuidor getBeneficiario() { return beneficiario; }
    public CategoriaDistribuidor getCategoriaAplicada() { return categoriaAplicada; }
}
