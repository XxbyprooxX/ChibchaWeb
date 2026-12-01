package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.SolicitudEliminacion;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Usuario;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.ErrorAccesoDatos;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioSolicitudesEliminacion;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioUsuarios;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CodigoSolicitudEliminacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoSolicitudEliminacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.Reloj;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * CU-CLI-003, rama [Eliminar] ({@code ServicioPerfilCliente.atenderSolicitudEliminacion(id, confirmar = true)} del
 * modelo v15): «Eliminar Registro del Cliente». Por la decisión U3 = a la eliminación es lógica: la solicitud queda
 * ATENDIDA y la cuenta del cliente INACTIVA; el cliente queda como solicitante [1] de la solicitud. La rama [Cancelar]
 * del DA solo muestra un mensaje (U5 = a) y no llega aquí.
 *
 * @trace CU-CLI-003 DA-CLI-003
 */
public class EliminarPerfilCliente {
    static final String MENSAJE_NO_PENDIENTE = "La solicitud ya fue atendida o no existe.";

    private final IRepositorioSolicitudesEliminacion solicitudes;
    private final IRepositorioUsuarios usuarios;
    private final Reloj reloj;

    public EliminarPerfilCliente(IRepositorioSolicitudesEliminacion solicitudes, IRepositorioUsuarios usuarios,
                                 Reloj reloj) {
        this.solicitudes = Objects.requireNonNull(solicitudes, "solicitudes");
        this.usuarios = Objects.requireNonNull(usuarios, "usuarios");
        this.reloj = Objects.requireNonNull(reloj, "reloj");
    }

    public ResultadoSolicitudEliminacion ejecutar(Long idSolicitud) {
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
        Usuario cuenta = solicitud.solicitante().cuenta();
        cuenta.desactivar();
        usuarios.guardar(cuenta);
        solicitud.marcarAtendida(reloj.ahora());
        solicitudes.guardar(solicitud);
        return ResultadoSolicitudEliminacion.con(CodigoSolicitudEliminacion.PERFIL_ELIMINADO, "",
                List.of(DatosSolicitudes.de(solicitud)));
    }
}
