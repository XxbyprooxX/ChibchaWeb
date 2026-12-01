package edu.udistrital.ChibchaWeb.modelo.servicios.dto;

import java.util.Objects;

/**
 * Resultado de ACC-001: si la interfaz puede mostrar las opciones de acceso, o el motivo por el que no.
 *
 * @trace CU-ACC-001
 */
public record ResultadoCargaInterfaz(CodigoCargaInterfaz codigo, String mensaje) {
    public ResultadoCargaInterfaz {
        Objects.requireNonNull(codigo, "codigo");
        mensaje = mensaje == null ? "" : mensaje;
    }

    public static ResultadoCargaInterfaz cargada() {
        return new ResultadoCargaInterfaz(CodigoCargaInterfaz.INTERFAZ_CARGADA, "");
    }

    public static ResultadoCargaInterfaz fallo(CodigoCargaInterfaz codigo, String mensaje) {
        return new ResultadoCargaInterfaz(codigo, mensaje);
    }

    public boolean exitoso() {
        return codigo == CodigoCargaInterfaz.INTERFAZ_CARGADA;
    }
}
