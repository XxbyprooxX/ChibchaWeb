package edu.udistrital.ChibchaWeb.presentation.simulado.modelo;

public enum EstadoCuenta {
    PENDIENTE_VERIFICACION("Pendiente de verificación"), ACTIVA("Activa"), BLOQUEADA("Bloqueada"), INACTIVA("Inactiva");

    private final String etiqueta;

    EstadoCuenta(String etiqueta) {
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
