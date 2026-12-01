package edu.udistrital.ChibchaWeb.modelo.persistencia;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Persona;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Usuario;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioPersonas;
import edu.udistrital.ChibchaWeb.modelo.persistencia.entidades.PersonaJpa;
import edu.udistrital.ChibchaWeb.modelo.persistencia.entidades.EmpleadoJpa;
import edu.udistrital.ChibchaWeb.modelo.persistencia.entidades.DistribuidorJpa;
import edu.udistrital.ChibchaWeb.modelo.persistencia.entidades.ClienteJpa;
import jakarta.persistence.EntityManagerFactory;

import java.util.Optional;

/**
 * Implementación JPA del Repository de Persona (Modelo de Persistencia v15, "Implementaciones JPA").
 *
 * @trace dominio:IRepositorioPersonas CU-ACC-005 CU-ACC-004 CU-CLI-002 CU-EMP-003 CU-EMP-004
 */
public class RepositorioPersonasJpa implements IRepositorioPersonas {
    private final AccesoJpa acceso;

    public RepositorioPersonasJpa(EntityManagerFactory fabrica) {
        this.acceso = new AccesoJpa(fabrica);
    }

    /** EMP-004: borra la persona y, en cascada, su cuenta (decisión V3 = a). */
    @Override
    public void eliminar(Persona persona) {
        // EMP-004 (V3 = a): la cuenta se borra con la persona (cascada de la composición persona → usuario).
        acceso.escribir(em -> persona.id().map(id -> em.find(PersonaJpa.class, id)).ifPresent(em::remove));
    }

    /**
     * Persona, cuenta, tarjetas y sitios en una sola transacción (la cuenta va en cascada). Si la persona ya existe
     * (CLI-002, EMP-003) se actualiza.
     */
    @Override
    public void guardar(Persona persona) {
        acceso.escribir(em -> {
            EscritorPersonaJpa escritor = new EscritorPersonaJpa(em);
            if (persona.id().isPresent()) {
                // CLI-002: la persona ya existe; se actualizan sus datos, su cuenta y sus partes.
                escritor.actualizar(em.find(PersonaJpa.class, persona.id().get()), persona);
            } else {
                em.persist(escritor.nueva(persona));
            }
        });
    }

    /** CONS-002…004: todas las personas del subtipo, con sus partes, convertidas al dominio. */
    @Override
    public <T extends Persona> java.util.List<T> listarPorTipo(Class<T> tipo) {
        Class<? extends PersonaJpa> fila = switch (tipo.getSimpleName()) {
            case "Cliente" -> ClienteJpa.class;
            case "Distribuidor" -> DistribuidorJpa.class;
            case "Empleado" -> EmpleadoJpa.class;
            default -> PersonaJpa.class;
        };
        return acceso.leer(em -> em.createQuery("select p from " + fila.getSimpleName() + " p order by p.id", fila)
                .getResultStream().map(MapeadorJpa::persona).filter(tipo::isInstance).map(tipo::cast).toList());
    }

    @Override
    public Optional<Persona> buscarPorId(Long id) {
        return acceso.leer(em -> Optional.ofNullable(em.find(PersonaJpa.class, id)).map(MapeadorJpa::persona));
    }

    @Override
    public Optional<Persona> buscarPorCuenta(Usuario usuario) {
        return acceso.leer(em -> em.createQuery("select p from PersonaJpa p where upper(p.cuenta.nombreUsuario) = upper(?1)",
                PersonaJpa.class).setParameter(1, usuario.nombreUsuario()).getResultStream().findFirst().map(MapeadorJpa::persona));
    }

    @Override
    public boolean existeIdentificacion(String codigoTipo, String identificacion) {
        return acceso.leer(em -> AccesoJpa.existe(em, "select count(p) from PersonaJpa p "
                + "where upper(p.tipoIdentificacion.codigo) = upper(?1) and upper(p.identificacion) = upper(?2)",
                codigoTipo, identificacion));
    }

    @Override
    public boolean existeCorreo(String correo) {
        return acceso.leer(em -> AccesoJpa.existe(em, "select count(p) from PersonaJpa p where upper(p.correo) = upper(?1)", correo));
    }

    @Override
    public boolean existeCodigoEmpleado(String codigoEmpleado) {
        return acceso.leer(em -> AccesoJpa.existe(em,
                "select count(e) from EmpleadoJpa e where upper(e.codigoEmpleado) = upper(?1)", codigoEmpleado));
    }

    @Override
    public boolean existeCodigoDistribuidor(String codigoDistribuidor) {
        return acceso.leer(em -> AccesoJpa.existe(em,
                "select count(d) from DistribuidorJpa d where upper(d.codigoDistribuidor) = upper(?1)", codigoDistribuidor));
    }
}
