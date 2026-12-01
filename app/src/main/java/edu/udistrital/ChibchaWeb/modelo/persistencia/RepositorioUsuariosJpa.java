package edu.udistrital.ChibchaWeb.modelo.persistencia;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TokenSeguridad;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Usuario;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioUsuarios;
import edu.udistrital.ChibchaWeb.modelo.persistencia.entidades.TokenSeguridadJpa;
import edu.udistrital.ChibchaWeb.modelo.persistencia.entidades.UsuarioJpa;
import jakarta.persistence.EntityManagerFactory;

import java.util.Optional;

/**
 * Implementación JPA del Repository de Usuario.
 *
 * @trace dominio:IRepositorioUsuarios CU-ACC-002 CU-ACC-003 CU-ACC-005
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

    @Override
    public Optional<Usuario> buscarPorCorreo(String correo) {
        return acceso.leer(em -> em.createQuery("select p.cuenta from PersonaJpa p where upper(p.correo) = upper(?1)",
                UsuarioJpa.class).setParameter(1, correo).getResultStream().findFirst().map(MapeadorJpa::usuario));
    }

    /**
     * Actualiza una cuenta existente: intentos, estado y último acceso (ACC-002), credencial y sal (ACC-003) y sus
     * tokens de seguridad (composición, ACC-003).
     */
    @Override
    public void guardar(Usuario usuario) {
        acceso.escribir(em -> {
            UsuarioJpa fila = em.find(UsuarioJpa.class, usuario.id().orElseThrow(
                    () -> new IllegalArgumentException("Solo se actualizan cuentas ya guardadas.")));
            fila.intentosFallidos = usuario.intentosFallidos();
            fila.estadoCuenta = usuario.estadoCuenta().name();
            fila.fechaUltimoAcceso = usuario.fechaUltimoAcceso().orElse(null);
            fila.hashCredencial = usuario.hashCredencial();
            fila.sal = usuario.sal();
            fila.tokens.clear();
            usuario.tokens().forEach(t -> fila.tokens.add(token(fila, t)));
        });
    }

    private static TokenSeguridadJpa token(UsuarioJpa cuenta, TokenSeguridad t) {
        TokenSeguridadJpa fila = new TokenSeguridadJpa();
        fila.usuario = cuenta;
        fila.tipo = t.tipo().name();
        fila.codigoHash = t.codigoHash();
        fila.fechaEmision = t.fechaEmision();
        fila.fechaExpiracion = t.fechaExpiracion();
        fila.usado = t.usado();
        fila.enviosRealizados = t.enviosRealizados();
        fila.intentosFallidos = t.intentosFallidos();
        return fila;
    }
}
