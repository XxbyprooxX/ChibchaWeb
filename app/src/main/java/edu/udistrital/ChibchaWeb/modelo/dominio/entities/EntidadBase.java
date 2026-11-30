package edu.udistrital.ChibchaWeb.modelo.dominio.entities;

import java.util.Optional;

/**
 * Superclase de las entidades con identidad propia (Layer Supertype, Fowler p. 475). El id lo asigna la base de datos;
 * una entidad nueva aún no lo tiene.
 *
 * @trace dominio:EntidadBase
 */
public abstract class EntidadBase {
    private final Long id;

    protected EntidadBase(Long id) {
        this.id = id;
    }

    public Optional<Long> id() {
        return Optional.ofNullable(id);
    }

    public boolean esLaMismaQue(EntidadBase otra) {
        return otra != null && id != null && id.equals(otra.id) && getClass() == otra.getClass();
    }
}
