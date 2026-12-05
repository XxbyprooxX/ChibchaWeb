package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.servicios.dto.DatosPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoModificacionPerfil;

/**
 * Interfaz de la Capa de Servicios del caso de uso CU-EMP-003 Modificar Perfil Empleado.
 * La GUI (controlador) depende solo de ella y {@link ServicioModificarPerfilEmpleado} la implementa (plan v16, punto 1).
 *
 * @trace CU-EMP-003 DA-EMP-003
 */
public interface ModificarPerfilEmpleado {
    ResultadoModificacionPerfil modificarPerfilEmpleado(String nombreUsuario, DatosPerfil datos);
}
