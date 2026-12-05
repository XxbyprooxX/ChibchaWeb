package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoEliminacionDistribuidor;

/**
 * Interfaz de la Capa de Servicios del caso de uso CU-DIST-004 Eliminar Perfil Distribuidor.
 * La GUI (controlador) depende solo de ella y {@link ServicioEliminarPerfilDistribuidor} la implementa (plan v16, punto 1).
 *
 * @trace CU-DIST-004 DA-DIST-004
 */
public interface EliminarPerfilDistribuidor {
    ResultadoEliminacionDistribuidor eliminarPerfilDistribuidor(String nombreUsuario);
}
