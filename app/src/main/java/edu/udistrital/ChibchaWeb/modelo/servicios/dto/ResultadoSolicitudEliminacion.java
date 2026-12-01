package edu.udistrital.ChibchaWeb.modelo.servicios.dto;

import java.util.List;
import java.util.Objects;

/**
 * Resultado de CLI-003 y CLI-004: el código de la rama y las solicitudes afectadas o listadas.
 *
 * @trace CU-CLI-003 CU-CLI-004
 */
public record ResultadoSolicitudEliminacion(CodigoSolicitudEliminacion codigo, String mensaje,
                                            List<DatosSolicitudEliminacion> solicitudes) {
    public ResultadoSolicitudEliminacion {
        Objects.requireNonNull(codigo, "codigo");
        mensaje = mensaje == null ? "" : mensaje;
        solicitudes = solicitudes == null ? List.of() : List.copyOf(solicitudes);
    }

    public static ResultadoSolicitudEliminacion de(CodigoSolicitudEliminacion codigo, String mensaje) {
        return new ResultadoSolicitudEliminacion(codigo, mensaje, List.of());
    }

    public static ResultadoSolicitudEliminacion con(CodigoSolicitudEliminacion codigo, String mensaje,
                                                    List<DatosSolicitudEliminacion> solicitudes) {
        return new ResultadoSolicitudEliminacion(codigo, mensaje, solicitudes);
    }

    public boolean exitoso() {
        return codigo == CodigoSolicitudEliminacion.SOLICITUD_REGISTRADA
                || codigo == CodigoSolicitudEliminacion.SOLICITUDES_LISTADAS
                || codigo == CodigoSolicitudEliminacion.PERFIL_ELIMINADO;
    }
}
