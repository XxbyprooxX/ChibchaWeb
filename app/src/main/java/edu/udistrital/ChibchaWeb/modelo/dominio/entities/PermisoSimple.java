package edu.udistrital.ChibchaWeb.modelo.dominio.entities;

import java.util.List;
import java.util.Objects;

/**
 * Composite: <b>Leaf</b>. Permiso sobre una única operación (código de caso de uso, p. ej. "EMP-002").
 *
 * @trace dominio:PermisoSimple CU-ACC-002
 */
public class PermisoSimple extends Permiso {
    private final String codigoOperacion;

    public PermisoSimple(Long id, String codigo, String nombre, ModuloSistema modulo, String codigoOperacion) {
        super(id, codigo, nombre, modulo);
        this.codigoOperacion = Objects.requireNonNull(codigoOperacion, "codigoOperacion");
    }

    @Override
    public boolean otorga(String codigo) {
        return codigoOperacion.equalsIgnoreCase(codigo);
    }

    @Override
    public List<String> obtenerOperaciones() {
        return List.of(codigoOperacion);
    }

    @Override
    public List<ModuloSistema> obtenerModulos() {
        return List.of(modulo());
    }
}
