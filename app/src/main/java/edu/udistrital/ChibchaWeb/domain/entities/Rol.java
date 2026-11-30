package edu.udistrital.ChibchaWeb.domain.entities;

/**
 * Rol de aplicación. Por ahora solo su identidad de catálogo; los permisos (Composite) llegan con ACC-002.
 *
 * @trace dominio:Rol
 */
public class Rol extends CatalogoBase {
    public Rol(Long id, String codigo, String nombre) {
        super(id, codigo, nombre);
    }
}
