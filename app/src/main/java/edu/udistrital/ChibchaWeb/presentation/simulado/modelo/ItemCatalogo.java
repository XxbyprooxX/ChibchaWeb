package edu.udistrital.ChibchaWeb.presentation.simulado.modelo;

/** Superclase de catálogos (CatalogoBase del modelo): código, nombre y descripción. */
public class ItemCatalogo {
    private final String codigo;
    private final String nombre;
    private final String descripcion;

    public ItemCatalogo(String codigo, String nombre, String descripcion) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }

    @Override
    public String toString() {
        return nombre;
    }
}
