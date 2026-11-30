package edu.udistrital.ChibchaWeb.domain.repositories;

import edu.udistrital.ChibchaWeb.domain.entities.Usuario;

/**
 * Repository del agregado Usuario (cuentas de acceso).
 * Repository (Fowler, PoEAA p. 322): interfaz del modelo de dominio; la implementa la capa de persistencia.
 *
 * @trace dominio:IRepositorioUsuarios CU-ACC-005
 */
public interface IRepositorioUsuarios {
    /** ¿El Usuario/Nickname ya está registrado? (ACC-005, verificarNoRegistrado) */
    boolean existeNombreUsuario(String nombreUsuario);
}
