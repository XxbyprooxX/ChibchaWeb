package edu.udistrital.ChibchaWeb.modelo.dominio.repositories;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.AreaEmpleado;
import java.util.Optional;

/**
 * Catálogo de áreas de empleado.
 * Repository (Fowler, PoEAA p. 322): interfaz del modelo de dominio; la implementa la capa de persistencia.
 *
 * @trace dominio:IRepositorioAreasEmpleado CU-ACC-005
 */
public interface IRepositorioAreasEmpleado {
    Optional<AreaEmpleado> buscarPorCodigo(String codigo);
}
