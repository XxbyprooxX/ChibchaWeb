package edu.udistrital.ChibchaWeb.modelo.servicios.dto;

import java.util.Objects;

/**
 * Resultado de DIST-004 Eliminar Perfil Distribuidor, uno por rama de DA-DIST-004.
 *
 * @trace CU-DIST-004 DA-DIST-004
 */
public record ResultadoEliminacionDistribuidor(Codigo codigo, String mensaje) {
    public enum Codigo {
        /** «Eliminar perfil» → «eliminación exitosa». */
        PERFIL_ELIMINADO,
        /** No hay un distribuidor con esa cuenta. */
        PERFIL_NO_ENCONTRADO,
        /** Evento «Error al conectar a la base de datos». */
        ERROR_CONEXION_BD
    }

    public ResultadoEliminacionDistribuidor {
        Objects.requireNonNull(codigo, "codigo");
        mensaje = mensaje == null ? "" : mensaje;
    }

    public boolean exitoso() {
        return codigo == Codigo.PERFIL_ELIMINADO;
    }
}
