package edu.udistrital.ChibchaWeb.modelo.servicios.dto;

import java.util.Objects;

/**
 * Resultado de CLI-002 Modificar Perfil Cliente, uno por rama de DA-CLI-002.
 *
 * @trace CU-CLI-002 DA-CLI-002
 */
public record ResultadoModificacionPerfil(Codigo codigo, String mensaje) {
    public enum Codigo {
        /** «¿Datos Válidos?» = Sí → «Guardar Datos del Cliente» → «cambios guardados». */
        CAMBIOS_GUARDADOS,
        /** «¿Datos Válidos?» = No (ACC-005). */
        DATOS_NO_VALIDOS,
        /** La sesión no es de un cliente guardado. */
        CLIENTE_NO_ENCONTRADO,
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
