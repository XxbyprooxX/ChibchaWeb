package edu.udistrital.ChibchaWeb.presentation.simulado.modelo;

public enum EstadoSolicitudDominio {
    PENDIENTE("Pendiente"), ENVIADA("Enviada"), REGISTRADA("Registrada"), RECHAZADA("Rechazada");

    private final String etiqueta;

    EstadoSolicitudDominio(String etiqueta) {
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
