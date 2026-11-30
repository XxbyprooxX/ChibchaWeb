package edu.udistrital.ChibchaWeb.modelo.dominio.entities;

import java.util.Objects;

/**
 * Clase asociación entre Rol y Permiso, con el alcance con el que el rol recibe el permiso.
 *
 * @trace dominio:AsignacionPermiso
 */
public record AsignacionPermiso(Permiso permiso, AlcancePermiso alcance) {
    public AsignacionPermiso {
        Objects.requireNonNull(permiso, "permiso");
        Objects.requireNonNull(alcance, "alcance");
    }

    public boolean permiteAccesoTotal() {
        return alcance == AlcancePermiso.TODOS;
    }
}
