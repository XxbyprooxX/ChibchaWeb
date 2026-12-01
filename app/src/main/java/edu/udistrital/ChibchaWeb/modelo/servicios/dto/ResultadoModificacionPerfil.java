package edu.udistrital.ChibchaWeb.modelo.servicios.dto;

import java.util.Objects;

/**
 * Resultado de CLI-002 Modificar Perfil Cliente y EMP-003 Modificar Perfil Empleado, uno por rama de sus DA.
 *
 * @trace CU-CLI-002 DA-CLI-002 CU-EMP-003 DA-EMP-003
 */
public record ResultadoModificacionPerfil(Codigo codigo, String mensaje) {
    public enum Codigo {
        /** «¿Datos Válidos?» = Sí → «Guardar Datos del Cliente» → «cambios guardados». */
        CAMBIOS_GUARDADOS,
        /** «¿Datos Válidos?» / «¿Resultado?» = No (ACC-005). */
        DATOS_NO_VALIDOS,
        /** No hay un perfil de ese tipo con esa cuenta (cliente en sesión o empleado elegido). */
        PERFIL_NO_ENCONTRADO,
        /** Evento «Error al conectar a la base de datos». */
        ERROR_CONEXION_BD
    }

    public ResultadoModificacionPerfil {
        Objects.requireNonNull(codigo, "codigo");
        mensaje = mensaje == null ? "" : mensaje;
    }

    public boolean exitoso() {
        return codigo == Codigo.CAMBIOS_GUARDADOS;
    }
}
