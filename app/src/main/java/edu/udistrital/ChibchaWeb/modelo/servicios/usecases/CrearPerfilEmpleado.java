package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.servicios.dto.DatosPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoCrearPerfil;

/**
 * Interfaz de la Capa de Servicios del caso de uso CU-EMP-002 Crear Perfil Empleado.
 * La GUI (controlador) depende solo de ella y {@link ServicioCrearPerfilEmpleado} la implementa (plan v16, punto 1).
 *
 * @trace CU-EMP-002 DA-EMP-002
 */
public interface CrearPerfilEmpleado {
    ResultadoCrearPerfil crearPerfilEmpleado(DatosPerfil datos);
}
