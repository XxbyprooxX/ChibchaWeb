package edu.udistrital.ChibchaWeb.modelo.dominio.repositories;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.FranquiciaTarjeta;
import java.util.Optional;

/**
 * Catálogo de franquicias de tarjeta.
 * Repository (Fowler, PoEAA p. 322): interfaz del modelo de dominio; la implementa la capa de persistencia.
 *
 * @trace dominio:IRepositorioFranquicias CU-ACC-005
 */
public interface IRepositorioFranquicias {
    Optional<FranquiciaTarjeta> buscarPorCodigo(String codigo);
}
