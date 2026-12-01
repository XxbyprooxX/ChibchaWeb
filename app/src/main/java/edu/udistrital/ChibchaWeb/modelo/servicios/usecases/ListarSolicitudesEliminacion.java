package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.ErrorAccesoDatos;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioSolicitudesEliminacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CodigoSolicitudEliminacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoSolicitudEliminacion;

import java.util.Objects;

/**
 * CU-CLI-003, primera parte ({@code ServicioPerfilCliente.listarSolicitudesEliminacion} del modelo v15): «Mostrar
 * lista de solicitudes de eliminación», solo las pendientes ({@code buscarPendientes}).
 *
 * @trace CU-CLI-003 DA-CLI-003
 */
public class ListarSolicitudesEliminacion {
    private final IRepositorioSolicitudesEliminacion solicitudes;

    public ListarSolicitudesEliminacion(IRepositorioSolicitudesEliminacion solicitudes) {
        this.solicitudes = Objects.requireNonNull(solicitudes, "solicitudes");
    }

    public ResultadoSolicitudEliminacion ejecutar() {
        try {
            return ResultadoSolicitudEliminacion.con(CodigoSolicitudEliminacion.SOLICITUDES_LISTADAS, "",
                    solicitudes.buscarPendientes().stream().map(DatosSolicitudes::de).toList());
        } catch (ErrorAccesoDatos e) {
            // @trace CU-CLI-003/FE-2: «Error al conectar a la base de datos».
            return ResultadoSolicitudEliminacion.de(CodigoSolicitudEliminacion.ERROR_CONEXION_BD, e.getMessage());
        }
    }
}
