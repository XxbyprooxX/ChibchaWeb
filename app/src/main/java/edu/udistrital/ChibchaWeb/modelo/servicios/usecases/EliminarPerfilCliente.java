package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoSolicitudEliminacion;

/**
 * Interfaz de la Capa de Servicios del caso de uso CU-CLI-003 Eliminar Perfil Cliente, con una operación por paso de
 * sistema. La GUI (controlador) depende solo de ella y {@link ServicioEliminarPerfilCliente} la implementa (plan v16,
 * punto 1).
 *
 * @trace CU-CLI-003 DA-CLI-003
 */
public interface EliminarPerfilCliente {
    /** Solicitudes de eliminación pendientes. */
    ResultadoSolicitudEliminacion listarSolicitudes();

    /** Atiende la solicitud: la cuenta del cliente queda inactiva (eliminación lógica). */
    ResultadoSolicitudEliminacion eliminarPerfilCliente(Long idSolicitud);
}
