package edu.udistrital.ChibchaWeb.modelo.dominio.repositories;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.CategoriaDistribuidor;
import java.util.List;

/**
 * Catálogo de categorías de distribuidor.
 * Repository (Fowler, PoEAA p. 322): interfaz del modelo de dominio; la implementa la capa de persistencia.
 *
 * @trace dominio:IRepositorioCategoriasDistribuidor CU-ACC-005
 */
public interface IRepositorioCategoriasDistribuidor {
    List<CategoriaDistribuidor> listarActivos();
}
