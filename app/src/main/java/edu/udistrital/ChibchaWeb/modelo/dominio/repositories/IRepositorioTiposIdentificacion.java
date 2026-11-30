package edu.udistrital.ChibchaWeb.modelo.dominio.repositories;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TipoIdentificacion;
import java.util.Optional;

/**
 * Catálogo de tipos de identificación.
 * Repository (Fowler, PoEAA p. 322): interfaz del modelo de dominio; la implementa la capa de persistencia.
 *
 * @trace dominio:IRepositorioTiposIdentificacion CU-ACC-005
 */
public interface IRepositorioTiposIdentificacion {
    Optional<TipoIdentificacion> buscarPorCodigo(String codigo);
}
