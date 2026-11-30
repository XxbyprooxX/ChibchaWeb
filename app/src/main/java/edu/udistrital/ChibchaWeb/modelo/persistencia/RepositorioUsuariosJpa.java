package edu.udistrital.ChibchaWeb.modelo.persistencia;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Usuario;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioUsuarios;
import edu.udistrital.ChibchaWeb.modelo.persistencia.entidades.UsuarioJpa;
import jakarta.persistence.EntityManagerFactory;

import java.util.Optional;

/**
 * Implementación JPA del Repository de Usuario.
 *
 * @trace dominio:IRepositorioUsuarios CU-ACC-002 CU-ACC-005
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

    @Override
    public Optional<Usuario> buscarPorNombreUsuario(String nombreUsuario) {
        return acceso.leer(em -> em.createQuery("select u from UsuarioJpa u where upper(u.nombreUsuario) = upper(?1)",
                UsuarioJpa.class).setParameter(1, nombreUsuario).getResultStream().findFirst().map(MapeadorJpa::usuario));
    }

    /** Actualiza lo que ACC-002 cambia de una cuenta existente: intentos, estado y último acceso. */
    @Override
    public void guardar(Usuario usuario) {
        acceso.escribir(em -> {
            UsuarioJpa fila = em.find(UsuarioJpa.class, usuario.id().orElseThrow(
                    () -> new IllegalArgumentException("Solo se actualizan cuentas ya guardadas.")));
            fila.intentosFallidos = usuario.intentosFallidos();
            fila.estadoCuenta = usuario.estadoCuenta().name();
            fila.fechaUltimoAcceso = usuario.fechaUltimoAcceso().orElse(null);
        });
    }
}
