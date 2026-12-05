package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.servicios.dto.DatosPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoModificacionPerfil;

/**
 * Interfaz de la Capa de Servicios del caso de uso CU-CLI-002 Modificar Perfil Cliente.
 * La GUI (controlador) depende solo de ella y {@link ServicioModificarPerfilCliente} la implementa (plan v16, punto 1).
 *
 * @trace CU-CLI-002 DA-CLI-002
 */
public interface ModificarPerfilCliente {
    ResultadoModificacionPerfil modificarPerfilCliente(String nombreUsuario, DatosPerfil datos);
}
