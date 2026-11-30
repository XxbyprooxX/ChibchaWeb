package edu.udistrital.ChibchaWeb.presentation.simulado.modelo;

public enum EstadoSolicitudEliminacion {
    PENDIENTE("Pendiente"), ATENDIDA("Atendida"), CANCELADA("Cancelada");

    private final String etiqueta;

    EstadoSolicitudEliminacion(String etiqueta) {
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
