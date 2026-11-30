package edu.udistrital.ChibchaWeb.domain.repositories;

import edu.udistrital.ChibchaWeb.domain.entities.PlanHosting;
import java.util.Optional;

/**
 * Catálogo de planes de hosting.
 * Repository (Fowler, PoEAA p. 322): interfaz del modelo de dominio; la implementa la capa de persistencia.
 *
 * @trace dominio:IRepositorioPlanesHosting CU-ACC-005
 */
public interface IRepositorioPlanesHosting {
    Optional<PlanHosting> buscarPorCodigo(String codigo);
}
