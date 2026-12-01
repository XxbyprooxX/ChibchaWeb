package edu.udistrital.ChibchaWeb.modelo.servicios.dto;

/**
 * Las tres consultas de CONS-001 con el código de operación que el Rol debe tener (permisos del Composite).
 *
 * @trace CU-CONS-001 CU-CONS-002 CU-CONS-003 CU-CONS-004
 */
public enum TipoConsulta {
    CLIENTES("CONS-002"),
    DISTRIBUIDORES("CONS-003"),
    EMPLEADOS("CONS-004");

    private final String codigoOperacion;

    TipoConsulta(String codigoOperacion) {
        this.codigoOperacion = codigoOperacion;
    }

    public String codigoOperacion() {
        return codigoOperacion;
    }
}
