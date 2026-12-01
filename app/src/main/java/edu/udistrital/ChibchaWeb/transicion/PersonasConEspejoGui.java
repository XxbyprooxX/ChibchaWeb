package edu.udistrital.ChibchaWeb.transicion;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Persona;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Usuario;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioPersonas;

import java.util.Objects;
import java.util.Optional;

/**
 * Repository de personas de la transición (plan de ACC-004, Q1 = a). Lee las personas de PostgreSQL. Las
 * comprobaciones de unicidad (ACC-005) miran PostgreSQL y la memoria de la GUI, porque las pantallas aún simuladas
 * crean perfiles solo ahí. Al guardar, escribe primero en PostgreSQL y después copia la persona en la GUI. Se retira
 * cuando migren los CU que escriben perfiles.
 *
 * @trace CU-ACC-004
 */
public final class PersonasConEspejoGui implements IRepositorioPersonas {
    private final IRepositorioPersonas base;
    private final IRepositorioPersonas espejo;

    public PersonasConEspejoGui(IRepositorioPersonas base, IRepositorioPersonas espejo) {
        this.base = Objects.requireNonNull(base, "base");
        this.espejo = Objects.requireNonNull(espejo, "espejo");
    }

    @Override
    public void eliminar(Persona persona) {
        base.eliminar(persona);
        espejo.eliminar(persona);
    }

    @Override
    public void guardar(Persona persona) {
        base.guardar(persona);
        espejo.guardar(persona);
    }

    @Override
    public <T extends Persona> java.util.List<T> listarPorTipo(Class<T> tipo) {
        return base.listarPorTipo(tipo);
    }

    @Override
    public Optional<Persona> buscarPorId(Long id) {
        return base.buscarPorId(id);
    }

    @Override
    public Optional<Persona> buscarPorCuenta(Usuario usuario) {
        // La copia de la GUI tiene a todas las personas y los cambios de las pantallas simuladas (p. ej. un correo
        // nuevo en CLI-002), así que se prefiere; si no se puede reconstruir (admin sin área), se usa PostgreSQL.
        return espejo.buscarPorCuenta(usuario).or(() -> base.buscarPorCuenta(usuario));
    }

    @Override
    public boolean existeIdentificacion(String codigoTipo, String identificacion) {
        return base.existeIdentificacion(codigoTipo, identificacion) || espejo.existeIdentificacion(codigoTipo, identificacion);
    }

    @Override
    public boolean existeCorreo(String correo) {
        return base.existeCorreo(correo) || espejo.existeCorreo(correo);
    }

    @Override
    public boolean existeCodigoEmpleado(String codigoEmpleado) {
        return base.existeCodigoEmpleado(codigoEmpleado) || espejo.existeCodigoEmpleado(codigoEmpleado);
    }

    @Override
    public boolean existeCodigoDistribuidor(String codigoDistribuidor) {
        return base.existeCodigoDistribuidor(codigoDistribuidor) || espejo.existeCodigoDistribuidor(codigoDistribuidor);
    }
}
