package edu.udistrital.ChibchaWeb.modelo.persistencia;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Cliente;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Distribuidor;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Empleado;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Pagador;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Persona;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.SitioWeb;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TarjetaCredito;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Usuario;
import edu.udistrital.ChibchaWeb.modelo.persistencia.entidades.*;
import jakarta.persistence.EntityManager;

/**
 * Mapeo dominio → JPA de una Persona nueva con su cuenta y sus partes, para
 * {@link RepositorioPersonasJpa#guardar}. Los catálogos se resuelven por código; la tarjeta se guarda sin CVV porque
 * el dominio no lo conserva.
 *
 * @trace CU-ACC-004 dominio:IRepositorioPersonas
 */
final class EscritorPersonaJpa {
    private final EntityManager em;

    EscritorPersonaJpa(EntityManager em) {
        this.em = em;
    }

    PersonaJpa nueva(Persona persona) {
        PersonaJpa fila = switch (persona) {
            case Cliente c -> cliente(c);
            case Empleado e -> empleado(e);
            case Distribuidor d -> distribuidor(d);
            default -> throw new IllegalArgumentException("Tipo de persona desconocido: " + persona.getClass());
        };
        fila.tipoIdentificacion = porCodigo(TipoIdentificacionJpa.class, persona.tipoIdentificacion().codigo());
        fila.identificacion = persona.identificacion();
        fila.nombreCompleto = persona.nombreCompleto();
        fila.correo = persona.correo();
        fila.telefono = persona.telefono();
        fila.direccion = persona.direccion().map(EscritorPersonaJpa::direccion).orElse(null);
        fila.cuenta = cuenta(persona.cuenta());
        if (persona instanceof Pagador pagador) {
            pagador.tarjetas().forEach(t -> fila.tarjetas.add(tarjeta(fila, t)));
        }
        return fila;
    }

    private ClienteJpa cliente(Cliente cliente) {
        ClienteJpa fila = new ClienteJpa();
        cliente.sitiosWeb().forEach(s -> fila.sitiosWeb.add(sitio(fila, s)));
        return fila;
    }

    private EmpleadoJpa empleado(Empleado empleado) {
        EmpleadoJpa fila = new EmpleadoJpa();
        fila.codigoEmpleado = empleado.codigoEmpleado();
        fila.area = porCodigo(AreaEmpleadoJpa.class, empleado.area().codigo());
        fila.nivelSoporte = empleado.nivelSoporte().map(n -> porCodigo(NivelSoporteJpa.class, n.codigo())).orElse(null);
        return fila;
    }

    private DistribuidorJpa distribuidor(Distribuidor distribuidor) {
        DistribuidorJpa fila = new DistribuidorJpa();
        fila.codigoDistribuidor = distribuidor.codigoDistribuidor();
        fila.categoria = porCodigo(CategoriaDistribuidorJpa.class, distribuidor.categoria().codigo());
        return fila;
    }

    private UsuarioJpa cuenta(Usuario usuario) {
        UsuarioJpa fila = new UsuarioJpa();
        fila.nombreUsuario = usuario.nombreUsuario();
        fila.hashCredencial = usuario.hashCredencial();
        fila.sal = usuario.sal();
        fila.estadoCuenta = usuario.estadoCuenta().name();
        fila.intentosFallidos = usuario.intentosFallidos();
        fila.fechaUltimoAcceso = usuario.fechaUltimoAcceso().orElse(null);
        fila.rol = porCodigo(RolJpa.class, usuario.rol()
                .orElseThrow(() -> new IllegalArgumentException("La cuenta no tiene rol asignado.")).codigo());
        return fila;
    }

    private TarjetaCreditoJpa tarjeta(PersonaJpa pagador, TarjetaCredito tarjeta) {
        TarjetaCreditoJpa fila = new TarjetaCreditoJpa();
        fila.pagador = pagador;
        fila.numero = tarjeta.numero();
        fila.nombreTitular = tarjeta.nombreTitular();
        fila.mesVencimiento = tarjeta.mesVencimiento();
        fila.anioVencimiento = tarjeta.anioVencimiento();
        fila.esPredeterminada = tarjeta.esPredeterminada();
        fila.franquicia = porCodigo(FranquiciaTarjetaJpa.class, tarjeta.franquicia().codigo());
        return fila;
    }

    private SitioWebJpa sitio(ClienteJpa cliente, SitioWeb sitio) {
        SitioWebJpa fila = new SitioWebJpa();
        fila.cliente = cliente;
        fila.nombre = sitio.nombre();
        fila.activo = sitio.estaActivo();
        fila.plan = porCodigo(PlanHostingJpa.class, sitio.plan().codigo());
        fila.periodoPago = porCodigo(PeriodoPagoJpa.class, sitio.periodoPago().codigo());
        return fila;
    }

    private static DireccionJpa direccion(edu.udistrital.ChibchaWeb.modelo.dominio.valueobjects.Direccion d) {
        DireccionJpa fila = new DireccionJpa();
        fila.linea = d.linea();
        fila.ciudad = d.ciudad();
        fila.departamento = d.departamento();
        fila.pais = d.pais();
        fila.codigoPostal = d.codigoPostal();
        return fila;
    }

    private <J> J porCodigo(Class<J> clase, String codigo) {
        return em.createQuery("select x from " + clase.getSimpleName() + " x where upper(x.codigo) = upper(?1)", clase)
                .setParameter(1, codigo).getSingleResult();
    }
}
