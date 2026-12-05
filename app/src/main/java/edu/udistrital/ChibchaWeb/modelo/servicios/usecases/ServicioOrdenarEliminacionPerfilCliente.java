package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Cliente;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.SolicitudEliminacion;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.ErrorAccesoDatos;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioPersonas;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioSolicitudesEliminacion;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioUsuarios;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CodigoSolicitudEliminacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoSolicitudEliminacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.ErrorRed;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.INotificador;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.Reloj;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.logging.Logger;

/**
 * CU-CLI-004 Ordenar Eliminación de Perfil ({@code ServicioPerfilCliente.ordenarEliminacion} del modelo v15). Tras
 * [Confirmar]: «Registrar Solicitud de Eliminación» (nace PENDIENTE) y «Enviar notificación de la solicitud al
 * Administrador». Recibe el nombre de usuario del cliente en sesión (los ids de la GUI no son los de PostgreSQL).
 *
 * @trace CU-CLI-004 DA-CLI-004
 */
public class ServicioOrdenarEliminacionPerfilCliente implements OrdenarEliminacionPerfilCliente {
    static final String MENSAJE_YA_PENDIENTE = "Ya existe una solicitud de eliminación pendiente para su perfil.";
    static final String MENSAJE_SIN_CLIENTE = "No se encontró el perfil de cliente de la sesión.";
    private static final Logger LOG = Logger.getLogger(ServicioOrdenarEliminacionPerfilCliente.class.getName());

    private final IRepositorioUsuarios usuarios;
    private final IRepositorioPersonas personas;
    private final IRepositorioSolicitudesEliminacion solicitudes;
    private final Reloj reloj;
    private final INotificador notificador;

    public ServicioOrdenarEliminacionPerfilCliente(IRepositorioUsuarios usuarios, IRepositorioPersonas personas,
                                    IRepositorioSolicitudesEliminacion solicitudes, Reloj reloj, INotificador notificador) {
        this.usuarios = Objects.requireNonNull(usuarios, "usuarios");
        this.personas = Objects.requireNonNull(personas, "personas");
        this.solicitudes = Objects.requireNonNull(solicitudes, "solicitudes");
        this.reloj = Objects.requireNonNull(reloj, "reloj");
        this.notificador = Objects.requireNonNull(notificador, "notificador");
    }

    @Override
    public ResultadoSolicitudEliminacion ordenarEliminacion(String nombreUsuario, String motivo) {
        try {
            return registrar(Objects.requireNonNullElse(nombreUsuario, ""), motivo);
        } catch (ErrorAccesoDatos e) {
            // @trace CU-CLI-004/FE-2: «Error al conectar a la base de datos».
            return ResultadoSolicitudEliminacion.de(CodigoSolicitudEliminacion.ERROR_CONEXION_BD, e.getMessage());
        }
    }

    private ResultadoSolicitudEliminacion registrar(String nombreUsuario, String motivo) {
        Optional<Cliente> cliente = usuarios.buscarPorNombreUsuario(nombreUsuario).flatMap(personas::buscarPorCuenta)
                .filter(Cliente.class::isInstance).map(Cliente.class::cast);
        if (cliente.isEmpty()) {
            // @trace CU-CLI-004/FE-3: el actor de CLI-004 es un Cliente.
            return ResultadoSolicitudEliminacion.de(CodigoSolicitudEliminacion.CLIENTE_NO_ENCONTRADO, MENSAJE_SIN_CLIENTE);
        }
        if (tieneSolicitudPendiente(cliente.get())) {
            // @trace CU-CLI-004/FE-1 (U4 = a): una sola solicitud pendiente por cliente.
            return ResultadoSolicitudEliminacion.de(CodigoSolicitudEliminacion.SOLICITUD_YA_PENDIENTE, MENSAJE_YA_PENDIENTE);
        }
        SolicitudEliminacion solicitud = new SolicitudEliminacion(cliente.get(), reloj.ahora(), motivo);
        solicitudes.guardar(solicitud);
        avisarAlAdministrador(cliente.get());
        return ResultadoSolicitudEliminacion.con(CodigoSolicitudEliminacion.SOLICITUD_REGISTRADA, "",
                List.of(DatosSolicitudes.de(solicitud)));
    }

    private boolean tieneSolicitudPendiente(Cliente cliente) {
        return solicitudes.buscarPendientes().stream().anyMatch(s -> s.solicitante().esLaMismaQue(cliente));
    }

    private void avisarAlAdministrador(Cliente cliente) {
        try {
            notificador.notificarSolicitudEliminacion(cliente.nombreCompleto());
        } catch (ErrorRed e) {
            // @trace CU-CLI-004/FA-1: la solicitud ya quedó registrada; el DA no tiene evento de red (como la GUI).
            LOG.warning("No se pudo notificar al Administrador: " + e.getMessage());
        }
    }
}
