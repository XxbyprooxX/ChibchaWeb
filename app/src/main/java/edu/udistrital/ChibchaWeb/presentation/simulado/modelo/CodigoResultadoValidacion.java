package edu.udistrital.ChibchaWeb.presentation.simulado.modelo;

public enum CodigoResultadoValidacion {
    DATOS_VALIDOS("Datos válidos"), ESTRUCTURA_NO_VALIDA("Estructura no válida"), DATOS_YA_REGISTRADOS("Datos ya registrados"), TARJETA_NO_VALIDA("Tarjeta no válida"), ERROR_CONEXION_BD("Error de conexión a la base de datos");

    private final String etiqueta;

    CodigoResultadoValidacion(String etiqueta) {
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
