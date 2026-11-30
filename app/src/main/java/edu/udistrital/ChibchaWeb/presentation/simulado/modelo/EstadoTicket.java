package edu.udistrital.ChibchaWeb.presentation.simulado.modelo;

public enum EstadoTicket {
    PENDIENTE("Pendiente"), RESUELTO("Resuelto"), NO_RESUELTO("No resuelto");

    private final String etiqueta;

    EstadoTicket(String etiqueta) {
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
