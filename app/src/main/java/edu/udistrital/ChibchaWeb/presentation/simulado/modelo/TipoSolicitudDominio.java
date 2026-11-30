package edu.udistrital.ChibchaWeb.presentation.simulado.modelo;

public enum TipoSolicitudDominio {
    REGISTRO("Registro"), TRANSFERENCIA("Transferencia");

    private final String etiqueta;

    TipoSolicitudDominio(String etiqueta) {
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
