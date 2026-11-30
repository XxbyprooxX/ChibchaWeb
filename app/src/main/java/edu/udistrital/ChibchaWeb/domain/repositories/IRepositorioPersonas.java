package edu.udistrital.ChibchaWeb.domain.repositories;

import edu.udistrital.ChibchaWeb.domain.entities.Persona;
import java.util.Optional;

/**
 * Repository del agregado Persona (clientes, empleados y distribuidores).
 * Repository (Fowler, PoEAA p. 322): interfaz del modelo de dominio; la implementa la capa de persistencia.
 *
 * @trace dominio:IRepositorioPersonas CU-ACC-005
 */
public interface IRepositorioPersonas {
    /** Persona con ese id, con su subclase concreta y sus partes (tarjetas, sitios). */
    Optional<Persona> buscarPorId(Long id);

    /** ¿Ya existe una persona con ese tipo e identificación? (ACC-005) */
    boolean existeIdentificacion(String codigoTipo, String identificacion);

    /** ¿El correo ya está registrado en alguna persona? (ACC-005) */
    boolean existeCorreo(String correo);

    /** ¿El código de empleado ya existe? (UQ_empleado_codigo_empleado; regla de DS-ACC-005) */
    boolean existeCodigoEmpleado(String codigoEmpleado);

    /** ¿El código de distribuidor ya existe? (UQ_distribuidor_codigo_distribuidor; regla de DS-ACC-005) */
    boolean existeCodigoDistribuidor(String codigoDistribuidor);
}
