package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoSolicitudEliminacion;

/**
 * Interfaz de la Capa de Servicios del caso de uso CU-CLI-004 Ordenar Eliminación Perfil Cliente.
 * La GUI (controlador) depende solo de ella y {@link ServicioOrdenarEliminacionPerfilCliente} la implementa (plan v16, punto 1).
 *
 * @trace CU-CLI-004 DA-CLI-004
 */
public interface OrdenarEliminacionPerfilCliente {
    ResultadoSolicitudEliminacion ordenarEliminacion(String nombreUsuario, String motivo);
}
