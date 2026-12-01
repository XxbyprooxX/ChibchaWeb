package edu.udistrital.ChibchaWeb.modelo.dominio.repositories;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Persona;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Usuario;
import java.util.Optional;

/**
 * Repository del agregado Persona (clientes, empleados y distribuidores).
 * Repository (Fowler, PoEAA p. 322): interfaz del modelo de dominio; la implementa la capa de persistencia.
 *
 * @trace dominio:IRepositorioPersonas CU-ACC-002 CU-ACC-004 CU-ACC-005
 */
public interface IRepositorioPersonas {
    /** Persona con ese id, con su subclase concreta y sus partes (tarjetas, sitios). */
    Optional<Persona> buscarPorId(Long id);

    /** Persona dueña de la cuenta (perfil del usuario en sesión, ACC-002). */
    Optional<Persona> buscarPorCuenta(Usuario usuario);

    /** ¿Ya existe una persona con ese tipo e identificación? (ACC-005) */
    boolean existeIdentificacion(String codigoTipo, String identificacion);

    /** ¿El correo ya está registrado en alguna persona? (ACC-005) */
    boolean existeCorreo(String correo);

    /** ¿El código de empleado ya existe? (UQ_empleado_codigo_empleado; regla de DS-ACC-005) */
    boolean existeCodigoEmpleado(String codigoEmpleado);

    /** ¿El código de distribuidor ya existe? (UQ_distribuidor_codigo_distribuidor; regla de DS-ACC-005) */
    boolean existeCodigoDistribuidor(String codigoDistribuidor);
    /**
     * Guarda la persona con su cuenta y sus partes (tarjetas sin CVV, sitios) en una sola transacción
     * ({@code repositorioClientes.guardar} del modelo, ACC-004). Si falla no queda nada a medias.
     */
    void guardar(Persona persona);

    /** Borra la persona y su cuenta (EMP-004, {@code eliminarCuenta} del modelo; decisión V3 = a). */
    void eliminar(Persona persona);

    /** Personas de ese subtipo (Cliente, Distribuidor o Empleado), para las consultas de CONS-002…004. */
    <T extends Persona> java.util.List<T> listarPorTipo(Class<T> tipo);
}
