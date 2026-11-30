package edu.udistrital.ChibchaWeb.presentation.simulado.modelo;

public enum EstadoMigracion {
    EN_PROCESO("En proceso"), COMPLETADA("Completada"), CON_ERRORES("Con errores");

    private final String etiqueta;

    EstadoMigracion(String etiqueta) {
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
