package edu.udistrital.ChibchaWeb.modelo.dominio.repositories;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Rol;

import java.util.Optional;

/**
 * Repository del catálogo Rol (modelo v15): ServicioPerfilCliente obtiene el Rol del perfil nuevo (ACC-004).
 *
 * @trace dominio:IRepositorioRoles CU-ACC-004
 */
public interface IRepositorioRoles {
    /** Rol activo con ese código, con sus permisos (Composite). */
    Optional<Rol> buscarPorCodigo(String codigo);
}
