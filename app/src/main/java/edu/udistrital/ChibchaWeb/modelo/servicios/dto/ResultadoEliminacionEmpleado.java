package edu.udistrital.ChibchaWeb.modelo.servicios.dto;

import java.util.Objects;

/**
 * Resultado de EMP-004 Eliminar Perfil Empleado, uno por rama de DA-EMP-004 (y la regla de la decisión V4 = a).
 *
 * @trace CU-EMP-004 DA-EMP-004
 */
public record ResultadoEliminacionEmpleado(Codigo codigo, String mensaje) {
    public enum Codigo {
        /** «Eliminar perfil» → «eliminación exitosa». */
        PERFIL_ELIMINADO,
        /** No hay un empleado con esa cuenta. */
        PERFIL_NO_ENCONTRADO,
        /** El usuario en sesión no puede eliminar su propio perfil (V4 = a). */
        PROPIO_PERFIL,
        /** Evento «Error al conectar a la base de datos». */
        ERROR_CONEXION_BD
    }

    public ResultadoEliminacionEmpleado {
        Objects.requireNonNull(codigo, "codigo");
        mensaje = mensaje == null ? "" : mensaje;
    }

    public boolean exitoso() {
        return codigo == Codigo.PERFIL_ELIMINADO;
    }
}
