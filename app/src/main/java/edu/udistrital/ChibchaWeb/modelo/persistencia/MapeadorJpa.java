package edu.udistrital.ChibchaWeb.modelo.persistencia;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.AlcancePermiso;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.AreaEmpleado;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.EstadoCuenta;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.GrupoPermisos;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.ModuloSistema;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.ParametroSistema;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Permiso;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.PermisoSimple;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.CategoriaDistribuidor;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Cliente;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Distribuidor;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Empleado;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.FranquiciaTarjeta;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.NivelSoporte;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Pagador;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.PeriodoPago;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Persona;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.PlanHosting;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Rol;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.SitioWeb;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Dominio;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TipoSolicitudDominio;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TarjetaCredito;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TipoIdentificacion;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Usuario;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TipoToken;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.EstadoSolicitudEliminacion;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.SolicitudEliminacion;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TokenSeguridad;
import edu.udistrital.ChibchaWeb.modelo.dominio.valueobjects.Direccion;
import edu.udistrital.ChibchaWeb.modelo.persistencia.entidades.*;

import java.util.Arrays;
import java.util.List;

/**
 * Traduce las filas JPA a objetos del dominio. Las entidades del dominio no llevan anotaciones (ADR-001), así que el
 * Modelo de Persistencia tiene sus propias clases y este mapeo entre ambas.
 *
 * @trace CU-ACC-005
 */
final class MapeadorJpa {
    private MapeadorJpa() {
    }

    static Persona persona(PersonaJpa p) {
        TipoIdentificacion tipo = tipo(p.tipoIdentificacion);
        Usuario cuenta = p.cuenta == null ? null : usuario(p.cuenta);
        Direccion direccion = p.direccion == null ? null : new Direccion(p.direccion.linea, p.direccion.ciudad,
                p.direccion.departamento, p.direccion.pais, p.direccion.codigoPostal);
        Persona persona = switch (p) {
            case ClienteJpa c -> cliente(c, tipo, direccion, cuenta);
            case EmpleadoJpa e -> new Empleado(e.id, tipo, e.identificacion, e.nombreCompleto, e.correo, e.telefono,
                    direccion, cuenta, e.codigoEmpleado, area(e.area), e.nivelSoporte == null ? null : nivel(e.nivelSoporte));
            case DistribuidorJpa d -> new Distribuidor(d.id, tipo, d.identificacion, d.nombreCompleto, d.correo,
                    d.telefono, direccion, cuenta, d.codigoDistribuidor, categoria(d.categoria));
            default -> throw new IllegalStateException("tipo_persona desconocido: " + p.getClass().getSimpleName());
        };
        if (persona instanceof Pagador pagador) {
            p.tarjetas.forEach(t -> pagador.restaurarTarjeta(new TarjetaCredito(t.id, t.numero, t.nombreTitular,
                    t.mesVencimiento, t.anioVencimiento, franquicia(t.franquicia), t.esPredeterminada, t.cupoDisponible)));
        }
        return persona;
    }

    private static Cliente cliente(ClienteJpa c, TipoIdentificacion tipo, Direccion direccion, Usuario cuenta) {
        Cliente cliente = new Cliente(c.id, tipo, c.identificacion, c.nombreCompleto, c.correo, c.telefono, direccion, cuenta);
        c.sitiosWeb.forEach(s -> cliente.agregarSitio(new SitioWeb(s.id, s.nombre, plan(s.plan), periodo(s.periodoPago), s.activo)));
        c.dominios.forEach(d -> cliente.agregarDominio(new Dominio(d.id, d.url, d.fechaRegistro, d.fechaVencimiento,
                TipoSolicitudDominio.valueOf(d.origen))));
        return cliente;
    }

    /** Solicitud de eliminación con su solicitante (CLI-003, CLI-004). */
    static SolicitudEliminacion solicitud(SolicitudEliminacionJpa s) {
        return new SolicitudEliminacion(s.id, (Cliente) persona(s.solicitante), s.fechaSolicitud, s.motivo,
                EstadoSolicitudEliminacion.valueOf(s.estado), s.fechaAtencion);
    }

    static Usuario usuario(UsuarioJpa u) {
        Usuario cuenta = new Usuario(u.id, u.nombreUsuario, u.hashCredencial, u.sal, rol(u.rol),
                EstadoCuenta.valueOf(u.estadoCuenta), u.intentosFallidos, u.fechaUltimoAcceso);
        u.tokens.forEach(t -> cuenta.restaurarToken(new TokenSeguridad(t.id, TipoToken.valueOf(t.tipo), t.codigoHash,
                t.fechaEmision, t.fechaExpiracion, t.usado, t.enviosRealizados, t.intentosFallidos)));
        return cuenta;
    }

    /** Rol con sus permisos (Composite) y el alcance de cada asignación; solo permisos y módulos activos. */
    static Rol rol(RolJpa r) {
        Rol rol = new Rol(r.id, r.codigo, r.nombre);
        r.asignaciones.stream().filter(a -> vigente(a.permiso))
                .forEach(a -> rol.agregarPermiso(permiso(a.permiso), AlcancePermiso.valueOf(a.alcance)));
        return rol;
    }

    private static boolean vigente(PermisoJpa p) {
        return p.activo && p.modulo.activo;
    }

    private static Permiso permiso(PermisoJpa p) {
        ModuloSistema modulo = modulo(p.modulo);
        if ("SIMPLE".equals(p.tipoPermiso)) {
            return new PermisoSimple(p.id, p.codigo, p.nombre, modulo, p.codigoOperacion);
        }
        GrupoPermisos grupo = new GrupoPermisos(p.id, p.codigo, p.nombre, modulo);
        p.hijos.stream().filter(MapeadorJpa::vigente).forEach(h -> grupo.agregar(permiso(h)));
        return grupo;
    }

    static ModuloSistema modulo(ModuloSistemaJpa m) {
        return new ModuloSistema(m.id, m.codigo, m.nombre, m.orden, m.rutaVista, m.casoDeUsoGestion);
    }

    static ParametroSistema parametro(ParametroSistemaJpa p) {
        return new ParametroSistema(p.id, p.codigo, p.nombre, p.valor);
    }

    static TipoIdentificacion tipo(TipoIdentificacionJpa t) {
        return new TipoIdentificacion(t.id, t.codigo, t.nombre, t.patronFormato, t.longitudMinima, t.longitudMaxima);
    }

    static FranquiciaTarjeta franquicia(FranquiciaTarjetaJpa f) {
        return new FranquiciaTarjeta(f.id, f.codigo, f.nombre, enteros(f.longitudesNumero), f.longitudCodigoSeguridad,
                lista(f.prefijos));
    }

    static AreaEmpleado area(AreaEmpleadoJpa a) {
        return new AreaEmpleado(a.id, a.codigo, a.nombre, rol(a.rolAsociado));
    }

    static NivelSoporte nivel(NivelSoporteJpa n) {
        return new NivelSoporte(n.id, n.codigo, n.nombre, n.numero);
    }

    static CategoriaDistribuidor categoria(CategoriaDistribuidorJpa c) {
        return new CategoriaDistribuidor(c.id, c.codigo, c.nombre, c.porcentajeComision, c.ventasActivasMinimas, c.ventasActivasMaximas);
    }

    static PlanHosting plan(PlanHostingJpa p) {
        return new PlanHosting(p.id, p.codigo, p.nombre, p.precioMensual);
    }

    static PeriodoPago periodo(PeriodoPagoJpa p) {
        return new PeriodoPago(p.id, p.codigo, p.nombre, p.numeroMeses, p.porcentajeDescuento);
    }

    /** Los catálogos guardan listas como texto separado por comas ('13,16,19'), como en el modelo. */
    private static List<String> lista(String valor) {
        return Arrays.stream(valor.split(",")).map(String::trim).filter(s -> !s.isEmpty()).toList();
    }

    private static List<Integer> enteros(String valor) {
        return lista(valor).stream().map(Integer::valueOf).toList();
    }
}
