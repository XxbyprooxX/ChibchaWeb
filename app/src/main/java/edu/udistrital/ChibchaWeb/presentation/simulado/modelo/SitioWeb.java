package edu.udistrital.ChibchaWeb.presentation.simulado.modelo;

import java.time.LocalDate;

public class SitioWeb {
    private final long id;
    private String nombre;
    private LocalDate fechaAlta;
    private boolean activo = true;
    private PlanHosting plan;
    private PeriodoPago periodoPago;
    private String urlDominio;

    public SitioWeb(long id, String nombre, String urlDominio, PlanHosting plan, PeriodoPago periodoPago, LocalDate fechaAlta) {
        this.id = id;
        this.nombre = nombre;
        this.urlDominio = urlDominio;
        this.plan = plan;
        this.periodoPago = periodoPago;
        this.fechaAlta = fechaAlta;
    }

    public long getId() { return id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public LocalDate getFechaAlta() { return fechaAlta; }
    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }
    public PlanHosting getPlan() { return plan; }
    public void setPlan(PlanHosting plan) { this.plan = plan; }
    public PeriodoPago getPeriodoPago() { return periodoPago; }
    public void setPeriodoPago(PeriodoPago periodoPago) { this.periodoPago = periodoPago; }
    public String getUrlDominio() { return urlDominio; }
    public void setUrlDominio(String urlDominio) { this.urlDominio = urlDominio; }

    @Override
    public String toString() {
        return nombre + " — " + urlDominio;
    }
}
