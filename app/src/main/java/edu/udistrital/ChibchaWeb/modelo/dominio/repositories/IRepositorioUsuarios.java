package edu.udistrital.ChibchaWeb.modelo.dominio.repositories;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Usuario;

import java.util.Optional;

/**
 * Repository del agregado Usuario (cuentas de acceso).
 * Repository (Fowler, PoEAA p. 322): interfaz del modelo de dominio; la implementa la capa de persistencia.
 *
 * @trace dominio:IRepositorioUsuarios CU-ACC-002 CU-ACC-005
 */
public interface IRepositorioUsuarios {
    /** ¿El Usuario/Nickname ya está registrado? (ACC-005, verificarNoRegistrado) */
    boolean existeNombreUsuario(String nombreUsuario);

    /** Cuenta con ese Usuario/Nickname, con su rol y permisos (ACC-002). */
    Optional<Usuario> buscarPorNombreUsuario(String nombreUsuario);

    /** Guarda los cambios de la cuenta: intentos, estado y último acceso (ACC-002). */
    void guardar(Usuario usuario);

    /** Cuenta cuya Persona tiene ese correo (recuperación por correo, ACC-003). */
    Optional<Usuario> buscarPorCorreo(String correo);
}
