package edu.udistrital.ChibchaWeb.domain.repositories;

import edu.udistrital.ChibchaWeb.domain.entities.ParametroSistema;

import java.util.Optional;

/**
 * Repository del catálogo ParametroSistema (umbrales como el máximo de intentos).
 *
 * @trace dominio:IRepositorioParametros CU-ACC-002
 */
public interface IRepositorioParametros {
    Optional<ParametroSistema> buscarPorCodigo(String codigo);
}
