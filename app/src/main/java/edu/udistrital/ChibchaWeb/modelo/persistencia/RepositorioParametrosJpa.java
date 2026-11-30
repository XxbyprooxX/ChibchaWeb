package edu.udistrital.ChibchaWeb.modelo.persistencia;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.ParametroSistema;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioParametros;
import edu.udistrital.ChibchaWeb.modelo.persistencia.entidades.ParametroSistemaJpa;
import jakarta.persistence.EntityManagerFactory;

import java.util.Optional;

/**
 * Implementación JPA del Repository de parámetros de la empresa (solo valores activos).
 *
 * @trace dominio:IRepositorioParametros CU-ACC-002
 */
public class RepositorioParametrosJpa implements IRepositorioParametros {
    private final AccesoJpa acceso;

    public RepositorioParametrosJpa(EntityManagerFactory fabrica) {
        this.acceso = new AccesoJpa(fabrica);
    }

    @Override
    public Optional<ParametroSistema> buscarPorCodigo(String codigo) {
        return acceso.leer(em -> em.createQuery("select p from ParametroSistemaJpa p where upper(p.codigo) = upper(?1) and p.activo = true",
                ParametroSistemaJpa.class).setParameter(1, codigo).getResultStream().findFirst().map(MapeadorJpa::parametro));
    }
}
