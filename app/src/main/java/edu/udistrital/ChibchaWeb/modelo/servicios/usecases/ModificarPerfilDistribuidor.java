package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.servicios.dto.DatosPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoModificacionPerfil;

/**
 * Interfaz de la Capa de Servicios del caso de uso CU-DIST-003 Modificar Perfil Distribuidor.
 * La GUI (controlador) depende solo de ella y {@link ServicioModificarPerfilDistribuidor} la implementa (plan v16, punto 1).
 *
 * @trace CU-DIST-003 DA-DIST-003
 */
public interface ModificarPerfilDistribuidor {
    ResultadoModificacionPerfil modificarPerfilDistribuidor(String nombreUsuario, DatosPerfil datos);
}
