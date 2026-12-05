package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.servicios.dto.DatosPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoCrearPerfil;

/**
 * Interfaz de la Capa de Servicios del caso de uso CU-DIST-002 Crear Perfil Distribuidor.
 * La GUI (controlador) depende solo de ella y {@link ServicioCrearPerfilDistribuidor} la implementa (plan v16, punto 1).
 *
 * @trace CU-DIST-002 DA-DIST-002
 */
public interface CrearPerfilDistribuidor {
    ResultadoCrearPerfil crearPerfilDistribuidor(DatosPerfil datos);
}
