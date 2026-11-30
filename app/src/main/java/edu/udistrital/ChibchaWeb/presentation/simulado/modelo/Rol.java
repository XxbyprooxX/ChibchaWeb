package edu.udistrital.ChibchaWeb.presentation.simulado.modelo;

/**
 * Roles del sistema derivados de los actores del modelo de casos de uso.
 * Personal RR.HH. y Personal de Soporte Técnico especializan al actor Empleado.
 */
public enum Rol {
    ADMINISTRADOR("Administrador"),
    CLIENTE("Cliente"),
    DISTRIBUIDOR("Distribuidor"),
    EMPLEADO("Empleado"),
    RRHH("Personal RR.HH."),
    SOPORTE("Personal Soporte Técnico");

    private final String etiqueta;

    Rol(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    public String getEtiqueta() {
        return etiqueta;
    }

    public boolean esEmpleado() {
        return this == EMPLEADO || this == RRHH || this == SOPORTE;
    }

    @Override
    public String toString() {
        return etiqueta;
    }
}
