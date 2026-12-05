package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.SolicitudEliminacion;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.ErrorAccesoDatos;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioSolicitudesEliminacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CodigoSolicitudEliminacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoSolicitudEliminacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.Reloj;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * CU-CLI-003 Eliminar Perfil Cliente ({@code ServicioPerfilCliente.listarSolicitudesEliminacion} y
 * {@code atenderSolicitudEliminacion} del modelo v15). Implementa {@link EliminarPerfilCliente}:
 * <ol>
 *   <li>{@link #listarSolicitudes}: «Mostrar lista de solicitudes de eliminación», solo las pendientes
 *   ({@code buscarPendientes}). CLI-004 la usa para saber si el cliente ya tiene una solicitud pendiente (U4 = a).</li>
 *   <li>{@link #eliminarPerfilCliente}, rama [Eliminar]: «Eliminar Registro del Cliente». Por la decisión U3 = a la
 *   eliminación es lógica: la solicitud queda ATENDIDA y la cuenta del cliente INACTIVA; el cliente queda como
 *   solicitante [1] de la solicitud. Las dos cosas se guardan juntas ({@code IRepositorioSolicitudesEliminacion.guardar},
 *   una transacción). La rama [Cancelar] del DA solo muestra un mensaje (U5 = a) y no llega aquí.</li>
 * </ol>
 *
 * @trace CU-CLI-003 DA-CLI-003
 */
public class ServicioEliminarPerfilCliente implements EliminarPerfilCliente {
    static final String MENSAJE_NO_PENDIENTE = "La solicitud ya fue atendida o no existe.";

    private final IRepositorioSolicitudesEliminacion solicitudes;
    private final Reloj reloj;

    public ServicioEliminarPerfilCliente(IRepositorioSolicitudesEliminacion solicitudes, Reloj reloj) {
        this.solicitudes = Objects.requireNonNull(solicitudes, "solicitudes");
        this.reloj = Objects.requireNonNull(reloj, "reloj");
    }

    @Override
    public ResultadoSolicitudEliminacion listarSolicitudes() {
        try {
            return ResultadoSolicitudEliminacion.con(CodigoSolicitudEliminacion.SOLICITUDES_LISTADAS, "",
                    solicitudes.buscarPendientes().stream().map(DatosSolicitudes::de).toList());
        } catch (ErrorAccesoDatos e) {
            // @trace CU-CLI-003/FE-2: «Error al conectar a la base de datos».
            return ResultadoSolicitudEliminacion.de(CodigoSolicitudEliminacion.ERROR_CONEXION_BD, e.getMessage());
        }
    }

    @Override
    public ResultadoSolicitudEliminacion eliminarPerfilCliente(Long idSolicitud) {
        try {
            return eliminar(idSolicitud);
        } catch (ErrorAccesoDatos e) {
            // @trace CU-CLI-003/FE-2: «Error al conectar a la base de datos».
            return ResultadoSolicitudEliminacion.de(CodigoSolicitudEliminacion.ERROR_CONEXION_BD, e.getMessage());
        }
    }

    private ResultadoSolicitudEliminacion eliminar(Long idSolicitud) {
        Optional<SolicitudEliminacion> encontrada = idSolicitud == null ? Optional.empty()
                : solicitudes.buscarPorId(idSolicitud).filter(SolicitudEliminacion::estaPendiente);
        if (encontrada.isEmpty()) {
            // @trace CU-CLI-003/FE-1: otra sesión ya la atendió.
            return ResultadoSolicitudEliminacion.de(CodigoSolicitudEliminacion.SOLICITUD_NO_PENDIENTE, MENSAJE_NO_PENDIENTE);
        }
        SolicitudEliminacion solicitud = encontrada.get();
        solicitud.solicitante().cuenta().desactivar();
        solicitud.marcarAtendida(reloj.ahora());
        solicitudes.guardar(solicitud);
        return ResultadoSolicitudEliminacion.con(CodigoSolicitudEliminacion.PERFIL_ELIMINADO, "",
                List.of(DatosSolicitudes.de(solicitud)));
    }
}
