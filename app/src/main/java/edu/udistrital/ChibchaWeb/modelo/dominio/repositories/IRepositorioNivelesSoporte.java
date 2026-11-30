package edu.udistrital.ChibchaWeb.modelo.dominio.repositories;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.NivelSoporte;
import java.util.Optional;

/**
 * Catálogo de niveles de soporte.
 * Repository (Fowler, PoEAA p. 322): interfaz del modelo de dominio; la implementa la capa de persistencia.
 *
 * @trace dominio:IRepositorioNivelesSoporte CU-ACC-005
 */
public interface IRepositorioNivelesSoporte {
    Optional<NivelSoporte> buscarPorNumero(int numero);
}
