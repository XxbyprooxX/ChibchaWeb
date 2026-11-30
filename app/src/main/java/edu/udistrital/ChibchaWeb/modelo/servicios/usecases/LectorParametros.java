package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.ParametroSistema;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.CatalogoIncompleto;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioParametros;

/**
 * Lee un umbral numérico de la empresa (los umbrales son datos, no constantes); si falta, es un catálogo incompleto.
 *
 * @trace dominio:ParametroSistema CU-ACC-002 CU-ACC-004 CU-ACC-006
 */
final class LectorParametros {
    private LectorParametros() {
    }

    static String texto(IRepositorioParametros parametros, String codigo) {
        return parametros.buscarPorCodigo(codigo).map(ParametroSistema::valor)
                .orElseThrow(() -> new CatalogoIncompleto("Falta el parámetro " + codigo + "."));
    }

    static int entero(IRepositorioParametros parametros, String codigo) {
        return parametros.buscarPorCodigo(codigo).map(ParametroSistema::comoEntero)
                .orElseThrow(() -> new CatalogoIncompleto("Falta el parámetro " + codigo + "."));
    }
}
