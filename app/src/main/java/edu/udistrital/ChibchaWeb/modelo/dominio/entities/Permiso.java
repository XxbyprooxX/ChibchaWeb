package edu.udistrital.ChibchaWeb.modelo.dominio.entities;

import java.util.List;
import java.util.Objects;

/**
 * Patrón Composite (Gamma et al. 1994; Kuchana 2004, Design Approach II): <b>Component</b>. Representa de forma
 * uniforme un permiso simple (una operación) o un grupo de permisos. Las operaciones de gestión de hijos tienen la
 * implementación por defecto del modelo: un permiso que no es grupo no admite hijos.
 *
 * @trace dominio:Permiso CU-ACC-002
 */
public abstract class Permiso extends CatalogoBase {
    private final ModuloSistema modulo;

    protected Permiso(Long id, String codigo, String nombre, ModuloSistema modulo) {
        super(id, codigo, nombre);
        this.modulo = Objects.requireNonNull(modulo, "modulo");
    }

    /** ¿El permiso (o alguno de sus hijos) otorga la operación? */
    public abstract boolean otorga(String codigoOperacion);

    /** Códigos de operación cubiertos. */
    public abstract List<String> obtenerOperaciones();

    /** Módulos cubiertos. */
    public abstract List<ModuloSistema> obtenerModulos();

    public void agregar(Permiso permiso) {
        throw new UnsupportedOperationException("Un permiso simple no contiene otros permisos.");
    }

    public void remover(Permiso permiso) {
        throw new UnsupportedOperationException("Un permiso simple no contiene otros permisos.");
    }

    public Permiso obtenerHijo(int posicion) {
        throw new UnsupportedOperationException("Un permiso simple no contiene otros permisos.");
    }

    protected ModuloSistema modulo() {
        return modulo;
    }

    /** ¿Este permiso contiene (directa o indirectamente) al otro? Evita ciclos en los grupos. */
    protected boolean contiene(Permiso otro) {
        return this == otro;
    }
}
