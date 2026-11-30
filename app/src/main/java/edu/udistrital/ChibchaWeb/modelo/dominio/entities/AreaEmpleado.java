package edu.udistrital.ChibchaWeb.modelo.dominio.entities;

import java.util.Objects;

/**
 * Área de la empresa ("Rol dentro de empresa" en EMP-002). Power type de Empleado.
 *
 * @trace dominio:AreaEmpleado
 */
public class AreaEmpleado extends CatalogoBase {
    /** Código del área de Soporte Técnico en el catálogo: la única cuyos empleados tienen nivel de soporte. */
    public static final String CODIGO_SOPORTE_TECNICO = "SOP";

    private final Rol rolAsociado;

    public AreaEmpleado(Long id, String codigo, String nombre, Rol rolAsociado) {
        super(id, codigo, nombre);
        this.rolAsociado = Objects.requireNonNull(rolAsociado, "rolAsociado");
    }

    public boolean esSoporteTecnico() {
        return tieneCodigo(CODIGO_SOPORTE_TECNICO);
    }

    public Rol rolAsociado() {
        return rolAsociado;
    }
}
