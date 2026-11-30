package edu.udistrital.ChibchaWeb.infrastructure.persistence;

import edu.udistrital.ChibchaWeb.domain.repositories.IRepositorioUsuarios;
import jakarta.persistence.EntityManagerFactory;

/**
 * Implementación JPA del Repository de Usuario.
 *
 * @trace dominio:IRepositorioUsuarios CU-ACC-005
 */
public class RepositorioUsuariosJpa implements IRepositorioUsuarios {
    private final AccesoJpa acceso;

    public RepositorioUsuariosJpa(EntityManagerFactory fabrica) {
        this.acceso = new AccesoJpa(fabrica);
    }

    @Override
    public boolean existeNombreUsuario(String nombreUsuario) {
        return acceso.leer(em -> AccesoJpa.existe(em,
                "select count(u) from UsuarioJpa u where upper(u.nombreUsuario) = upper(?1)", nombreUsuario));
    }
}
