package edu.udistrital.ChibchaWeb.presentation.simulado.modelo;

import java.time.LocalDate;

public class Dominio {
    private final String url;
    private final LocalDate fechaRegistro;
    private final LocalDate fechaVencimiento;
    private final TipoSolicitudDominio origen;

    public Dominio(String url, LocalDate fechaRegistro, LocalDate fechaVencimiento, TipoSolicitudDominio origen) {
        this.url = url;
        this.fechaRegistro = fechaRegistro;
        this.fechaVencimiento = fechaVencimiento;
        this.origen = origen;
    }

    public String getUrl() { return url; }
    public LocalDate getFechaRegistro() { return fechaRegistro; }
    public LocalDate getFechaVencimiento() { return fechaVencimiento; }
    public TipoSolicitudDominio getOrigen() { return origen; }
}
