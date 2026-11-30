package edu.udistrital.ChibchaWeb.modelo.dominio.entities;

import java.util.Objects;

/**
 * Valor de un catálogo parametrizable (R2 del modelo: las reglas son datos, no enumeraciones).
 *
 * @trace dominio:CatalogoBase
 */
public abstract class CatalogoBase extends EntidadBase {
    private final String codigo;
    private final String nombre;

    protected CatalogoBase(Long id, String codigo, String nombre) {
        super(id);
        this.codigo = Objects.requireNonNull(codigo, "codigo");
        this.nombre = Objects.requireNonNull(nombre, "nombre");
    }

    public boolean tieneCodigo(String otroCodigo) {
        return codigo.equalsIgnoreCase(otroCodigo);
    }

    public String codigo() {
        return codigo;
    }

    public String nombre() {
        return nombre;
    }
}
