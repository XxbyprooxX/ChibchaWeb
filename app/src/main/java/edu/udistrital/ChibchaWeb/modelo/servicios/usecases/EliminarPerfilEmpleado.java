package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoEliminacionEmpleado;

/**
 * Interfaz de la Capa de Servicios del caso de uso CU-EMP-004 Eliminar Perfil Empleado.
 * La GUI (controlador) depende solo de ella y {@link ServicioEliminarPerfilEmpleado} la implementa (plan v16, punto 1).
 *
 * @trace CU-EMP-004 DA-EMP-004
 */
public interface EliminarPerfilEmpleado {
    ResultadoEliminacionEmpleado eliminarPerfilEmpleado(String nombreUsuarioEmpleado, String nombreUsuarioSesion);
}
