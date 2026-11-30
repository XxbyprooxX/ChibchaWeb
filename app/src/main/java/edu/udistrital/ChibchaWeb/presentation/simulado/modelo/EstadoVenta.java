package edu.udistrital.ChibchaWeb.presentation.simulado.modelo;

public enum EstadoVenta {
    ACTIVA("Activa"), INACTIVA("Inactiva");

    private final String etiqueta;

    EstadoVenta(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    public String getEtiqueta() {
        return etiqueta;
    }

    @Override
    public String toString() {
        return etiqueta;
    }
}
