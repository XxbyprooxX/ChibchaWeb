package edu.udistrital.ChibchaWeb.presentation.simulado.modelo;

import java.math.BigDecimal;

public class TarjetaCredito {
    private long id;
    private String numero;
    private String nombreTitular;
    private int mesVencimiento;
    private int anioVencimiento;
    private String codigoSeguridad;
    private boolean predeterminada;
    private BigDecimal cupoDisponible;
    private FranquiciaTarjeta franquicia;

    public TarjetaCredito(long id, String numero, String nombreTitular, int mesVencimiento, int anioVencimiento,
                          String codigoSeguridad, FranquiciaTarjeta franquicia, BigDecimal cupoDisponible) {
        this.id = id;
        this.numero = numero;
        this.nombreTitular = nombreTitular;
        this.mesVencimiento = mesVencimiento;
        this.anioVencimiento = anioVencimiento;
        this.codigoSeguridad = codigoSeguridad;
        this.franquicia = franquicia;
        this.cupoDisponible = cupoDisponible;
        this.predeterminada = true;
    }

    public long getId() { return id; }
    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }
    public String getNombreTitular() { return nombreTitular; }
    public void setNombreTitular(String nombreTitular) { this.nombreTitular = nombreTitular; }
    public int getMesVencimiento() { return mesVencimiento; }
    public void setMesVencimiento(int mesVencimiento) { this.mesVencimiento = mesVencimiento; }
    public int getAnioVencimiento() { return anioVencimiento; }
    public void setAnioVencimiento(int anioVencimiento) { this.anioVencimiento = anioVencimiento; }
    public String getCodigoSeguridad() { return codigoSeguridad; }
    public void setCodigoSeguridad(String codigoSeguridad) { this.codigoSeguridad = codigoSeguridad; }
    public boolean isPredeterminada() { return predeterminada; }
    public void setPredeterminada(boolean predeterminada) { this.predeterminada = predeterminada; }
    public BigDecimal getCupoDisponible() { return cupoDisponible; }
    public void setCupoDisponible(BigDecimal cupoDisponible) { this.cupoDisponible = cupoDisponible; }
    public FranquiciaTarjeta getFranquicia() { return franquicia; }
    public void setFranquicia(FranquiciaTarjeta franquicia) { this.franquicia = franquicia; }

    public String getNumeroEnmascarado() {
        if (numero == null || numero.length() < 4) {
            return "****";
        }
        return "**** **** **** " + numero.substring(numero.length() - 4);
    }

    public String getVencimiento() {
        return String.format("%02d/%d", mesVencimiento, anioVencimiento);
    }

    @Override
    public String toString() {
        return (franquicia == null ? "" : franquicia.getNombre() + " ") + getNumeroEnmascarado();
    }
}
