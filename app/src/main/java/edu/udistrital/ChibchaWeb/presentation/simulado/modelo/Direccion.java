package edu.udistrital.ChibchaWeb.presentation.simulado.modelo;

public class Direccion {
    private String linea = "";
    private String ciudad = "";
    private String departamento = "";
    private String pais = "Colombia";
    private String codigoPostal = "";

    public Direccion() {
    }

    public Direccion(String linea, String ciudad, String departamento, String pais, String codigoPostal) {
        this.linea = linea;
        this.ciudad = ciudad;
        this.departamento = departamento;
        this.pais = pais;
        this.codigoPostal = codigoPostal;
    }

    public String getLinea() { return linea; }
    public void setLinea(String linea) { this.linea = linea; }
    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }
    public String getDepartamento() { return departamento; }
    public void setDepartamento(String departamento) { this.departamento = departamento; }
    public String getPais() { return pais; }
    public void setPais(String pais) { this.pais = pais; }
    public String getCodigoPostal() { return codigoPostal; }
    public void setCodigoPostal(String codigoPostal) { this.codigoPostal = codigoPostal; }

    public Direccion copia() {
        return new Direccion(linea, ciudad, departamento, pais, codigoPostal);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(linea == null ? "" : linea);
        if (ciudad != null && !ciudad.isBlank()) sb.append(", ").append(ciudad);
        if (departamento != null && !departamento.isBlank()) sb.append(", ").append(departamento);
        if (pais != null && !pais.isBlank()) sb.append(" (").append(pais).append(")");
        return sb.toString();
    }
}
