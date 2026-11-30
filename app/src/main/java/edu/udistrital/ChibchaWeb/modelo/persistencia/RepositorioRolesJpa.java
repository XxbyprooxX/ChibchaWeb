package edu.udistrital.ChibchaWeb.modelo.persistencia;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Rol;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioRoles;
import edu.udistrital.ChibchaWeb.modelo.persistencia.entidades.RolJpa;
import jakarta.persistence.EntityManagerFactory;

import java.util.Optional;

/**
 * Implementación JPA de {@link IRepositorioRoles} (RepositorioRolesJpa del modelo v15): solo roles activos.
 *
 * @trace dominio:IRepositorioRoles CU-ACC-004
 */
public class RepositorioRolesJpa implements IRepositorioRoles {
    private final AccesoJpa acceso;

    public RepositorioRolesJpa(EntityManagerFactory fabrica) {
        this.acceso = new AccesoJpa(fabrica);
    }

    @Override
    public Optional<Rol> buscarPorCodigo(String codigo) {
        return acceso.leer(em -> em.createQuery("select r from RolJpa r where upper(r.codigo) = upper(?1) and r.activo = true",
                RolJpa.class).setParameter(1, codigo).getResultStream().findFirst().map(MapeadorJpa::rol));
    }
}
