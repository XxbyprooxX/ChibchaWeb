package edu.udistrital.ChibchaWeb.presentation.simulado.modelo;

public enum EstadoCargo {
    PENDIENTE("Pendiente"), APROBADO("Aprobado"), RECHAZADO("Rechazado");

    private final String etiqueta;

    EstadoCargo(String etiqueta) {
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
