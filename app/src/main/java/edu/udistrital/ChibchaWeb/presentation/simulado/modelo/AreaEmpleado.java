package edu.udistrital.ChibchaWeb.presentation.simulado.modelo;

public class AreaEmpleado extends ItemCatalogo {
    private final Rol rolAsociado;

    public AreaEmpleado(String codigo, String nombre, Rol rolAsociado) {
        super(codigo, nombre, "Área " + nombre);
        this.rolAsociado = rolAsociado;
    }

    public Rol getRolAsociado() { return rolAsociado; }
}
