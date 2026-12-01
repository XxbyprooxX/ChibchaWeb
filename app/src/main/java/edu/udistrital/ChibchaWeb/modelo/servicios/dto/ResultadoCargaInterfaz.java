package edu.udistrital.ChibchaWeb.modelo.servicios.dto;

import java.util.List;
import java.util.Objects;

/**
 * Resultado de ACC-001: las opciones de acceso que se muestran, o el motivo por el que no se pudo cargar la interfaz.
 *
 * @trace CU-ACC-001
 */
public record ResultadoCargaInterfaz(CodigoCargaInterfaz codigo, String mensaje, List<OpcionAcceso> opciones) {
    public ResultadoCargaInterfaz {
        Objects.requireNonNull(codigo, "codigo");
        mensaje = mensaje == null ? "" : mensaje;
        opciones = opciones == null ? List.of() : List.copyOf(opciones);
    }

    public static ResultadoCargaInterfaz cargada(List<OpcionAcceso> opciones) {
        return new ResultadoCargaInterfaz(CodigoCargaInterfaz.INTERFAZ_CARGADA, "", opciones);
    }

    public static ResultadoCargaInterfaz fallo(CodigoCargaInterfaz codigo, String mensaje) {
        return new ResultadoCargaInterfaz(codigo, mensaje, List.of());
    }

    public boolean exitoso() {
        return codigo == CodigoCargaInterfaz.INTERFAZ_CARGADA;
    }
}
