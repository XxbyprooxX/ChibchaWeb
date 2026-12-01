package edu.udistrital.ChibchaWeb.dobles;

import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.CatalogosPerfil;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.AreaEmpleado;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.CategoriaDistribuidor;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Cliente;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Distribuidor;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Empleado;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.FranquiciaTarjeta;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.NivelSoporte;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.PeriodoPago;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Persona;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.PlanHosting;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Rol;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.SitioWeb;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TarjetaCredito;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TipoIdentificacion;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Usuario;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.ErrorAccesoDatos;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.AlcancePermiso;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.EstadoCuenta;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.GrupoPermisos;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.ModuloSistema;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.ParametroSistema;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.PermisoSimple;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioParametros;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioRoles;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioPersonas;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioUsuarios;
import edu.udistrital.ChibchaWeb.modelo.dominio.valueobjects.Direccion;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/** Dobles en memoria de los Repository del dominio, con los catálogos de la GUI de demostración. */
public final class RepositoriosEnMemoria {
    public final List<TipoIdentificacion> tipos = List.of(
            new TipoIdentificacion(1L, "CC", "Cédula de ciudadanía", "\\d+", 6, 10),
            new TipoIdentificacion(2L, "NIT", "NIT", "\\d{9}(-\\d)?", 9, 11),
            new TipoIdentificacion(3L, "CE", "Cédula de extranjería", "[A-Za-z0-9]+", 6, 12));
    public final List<FranquiciaTarjeta> franquicias = List.of(
            new FranquiciaTarjeta(1L, "VISA", "VISA", List.of(13, 16, 19), 3, List.of("4")),
            new FranquiciaTarjeta(2L, "MASTERCARD", "MASTERCARD", List.of(16), 3, List.of("51", "52", "53", "54", "55")),
            new FranquiciaTarjeta(3L, "DINERS", "DINERS", List.of(14), 3, List.of("300", "36", "38")));
    public final List<AreaEmpleado> areas = List.of(
            new AreaEmpleado(1L, "FAC", "Facturación y Pagos", new Rol(1L, "EMPLEADO", "Empleado")),
            new AreaEmpleado(2L, "SOP", "Soporte Técnico", new Rol(2L, "SOPORTE", "Soporte")));
    public final List<NivelSoporte> niveles = List.of(new NivelSoporte(1L, "NIVEL_1", "Nivel 1", 1),
            new NivelSoporte(2L, "NIVEL_2", "Nivel 2", 2));
    public final List<CategoriaDistribuidor> categorias = List.of(
            new CategoriaDistribuidor(2L, "PREMIUM", "Premium", new BigDecimal("15"), 101, null),
            new CategoriaDistribuidor(1L, "BASICO", "Básico", new BigDecimal("10"), 0, 100));
    public final List<PlanHosting> planes = List.of(new PlanHosting(1L, "ORO", "Oro", new BigDecimal("45000")));
    public final List<PeriodoPago> periodos = List.of(new PeriodoPago(1L, "ANU", "Anual", 12, new BigDecimal("15")));

    /** Módulos de la interfaz, con su orden del menú. */
    public final List<ModuloSistema> modulos = List.of(
            new ModuloSistema(1L, "CLIENTES", "Gestión del Cliente", 1, "clientes", "CLI-001"),
            new ModuloSistema(2L, "EMPLEADOS", "Gestión de Empleados", 2, "empleados", "EMP-001"),
            new ModuloSistema(3L, "CONSULTAS", "Consultas", 4, "consultas", "CONS-001"));

    private final List<Persona> personasGuardadas = new ArrayList<>();
    private final Map<String, Usuario> cuentas = new HashMap<>();
    private final Map<String, edu.udistrital.ChibchaWeb.modelo.dominio.entities.Rol> roles = new HashMap<>();
    /** Parámetros de la empresa con los valores de la GUI presentada. */
    private static final java.util.Map<String, String> PARAMETROS = java.util.Map.of(
            ParametroSistema.MAX_INTENTOS_SESION, "5", ParametroSistema.MAX_ENVIOS_CODIGO, "5",
            ParametroSistema.MAX_INTENTOS_CODIGO, "3", ParametroSistema.VIGENCIA_TOKEN_MINUTOS, "10",
            ParametroSistema.ROL_CLIENTE, "CLIENTE", ParametroSistema.ROL_DISTRIBUIDOR, "DISTRIBUIDOR");

    private boolean sinConexion;
    private boolean fallaEnPersonas;
    private boolean fallaAlGuardar;
    private boolean sinParametros;

    private RepositoriosEnMemoria() {
    }

    public static RepositoriosEnMemoria conCatalogos() {
        return new RepositoriosEnMemoria();
    }

    public void simularFallaDeConexion() {
        sinConexion = true;
    }

    /** La conexión funciona, pero falla al leer las personas (para probar que nada quede a medias). */
    public void simularFallaAlBuscarPersonas() {
        fallaEnPersonas = true;
    }

    /** La tabla de parámetros queda vacía (configuración incompleta). */
    public void quitarParametros() {
        sinParametros = true;
    }

    /** Guarda un cliente completo (dirección, sitio y tarjeta) con su cuenta. */
    public Cliente registrarCliente(Long id, String codigoTipo, String identificacion, String correo, String usuario) {
        Cliente c = new Cliente(id, porCodigo(tipos, codigoTipo).orElseThrow(), identificacion, "Ana Pérez", correo,
                "3001112233", new Direccion("Cra 7 # 40-62", "Bogotá", "Cundinamarca", "Colombia", ""),
                new Usuario(id, usuario));
        c.agregarSitio(new SitioWeb(id, "ana.co", planes.get(0), periodos.get(0), true));
        c.agregarTarjeta(new TarjetaCredito(id, "4111111111111111", "ANA PEREZ", 12, 2029, franquicias.get(0)));
        personasGuardadas.add(c);
        return c;
    }

    public Empleado registrarEmpleado(Long id, String identificacion, String correo, String usuario, String codigo) {
        Empleado e = new Empleado(id, tipos.get(0), identificacion, "Pedro Ruiz", correo, "3001112233", null,
                new Usuario(id, usuario), codigo, areas.get(0), null);
        personasGuardadas.add(e);
        return e;
    }

    public Distribuidor registrarDistribuidor(Long id, String nit, String correo, String usuario, String codigo) {
        Distribuidor d = new Distribuidor(id, tipos.get(1), nit, "Redes S.A.S.", correo, "3001112233", null,
                new Usuario(id, usuario), codigo, categorias.get(1));
        personasGuardadas.add(d);
        return d;
    }

    /** Catálogos sin categorías de distribuidor activas (configuración incompleta). */
    public CatalogosPerfil catalogosSinCategorias() {
        CatalogosPerfil c = catalogos();
        return new CatalogosPerfil(c.tiposIdentificacion(), c.franquicias(), c.areas(), c.niveles(), List::of,
                c.planes(), c.periodos());
    }

    /**
     * Cuenta guardada con sal propia (la sal es el nombre de usuario invertido: distinta por cuenta y determinista).
     * Roles: ADMINISTRADOR ve Clientes y, por un grupo de permisos anidado, Empleados y Consultas; CLIENTE ve Clientes.
     */
    public Usuario registrarCuenta(Long id, String nombre, String clave, String codigoRol, EstadoCuenta estado) {
        String sal = new StringBuilder(nombre).reverse().toString();
        Usuario u = new Usuario(id, nombre, Usuario.calcularHash(sal, clave), sal, rol(codigoRol), estado, 0, null);
        cuentas.put(nombre.toLowerCase(), u);
        return u;
    }

    public Usuario cuenta(String nombre) {
        return cuentas.get(nombre.toLowerCase());
    }

    /** Permiso de consulta (CONS-002/003/004) con su alcance para un rol (matriz R1 del plan de CONS). */
    public void otorgar(String codigoRol, String codigoOperacion, AlcancePermiso alcance) {
        rol(codigoRol).agregarPermiso(new PermisoSimple(null, codigoOperacion, codigoOperacion, modulos.get(2),
                codigoOperacion), alcance);
    }

    private edu.udistrital.ChibchaWeb.modelo.dominio.entities.Rol rol(String codigo) {
        return roles.computeIfAbsent(codigo, c -> {
            var rol = new edu.udistrital.ChibchaWeb.modelo.dominio.entities.Rol((long) roles.size() + 1, c, c);
            rol.agregarPermiso(new PermisoSimple(1L, "VER_CLIENTES", "Clientes", modulos.get(0), "CLI-001"), AlcancePermiso.PROPIO);
            if (c.equals("ADMINISTRADOR")) {
                GrupoPermisos administracion = new GrupoPermisos(2L, "ADMINISTRACION", "Administración", modulos.get(1));
                administracion.agregar(new PermisoSimple(3L, "EMP-002", "Crear empleado", modulos.get(1), "EMP-002"));
                administracion.agregar(new PermisoSimple(4L, "CONS-004", "Consultar empleado", modulos.get(2), "CONS-004"));
                rol.agregarPermiso(administracion, AlcancePermiso.TODOS);
            }
            return rol;
        });
    }

    public IRepositorioParametros parametros() {
        return codigo -> {
            conectar();
            return sinParametros ? Optional.empty() : Optional.ofNullable(PARAMETROS.get(codigo))
                    .map(valor -> new ParametroSistema(1L, codigo, codigo, valor));
        };
    }

    public CatalogosPerfil catalogos() {
        return new CatalogosPerfil(c -> porCodigo(tipos, c), c -> porCodigo(franquicias, c), c -> porCodigo(areas, c),
                n -> niveles.stream().filter(x -> x.numero() == n).findFirst(), () -> categorias,
                c -> porCodigo(planes, c), c -> porCodigo(periodos, c));
    }

    public IRepositorioPersonas personas() {
        return new IRepositorioPersonas() {
            @Override
            public Optional<Persona> buscarPorId(Long id) {
                conectar();
                return personasGuardadas.stream().filter(p -> p.id().filter(id::equals).isPresent()).findFirst();
            }

            @Override
            public Optional<Persona> buscarPorCuenta(Usuario usuario) {
                conectar();
                if (fallaEnPersonas) {
                    throw new ErrorAccesoDatos("No fue posible establecer conexión con la base de datos.");
                }
                return personasGuardadas.stream().filter(p -> p.esDuenaDe(usuario)).findFirst();
            }

            @Override
            public boolean existeIdentificacion(String codigoTipo, String identificacion) {
                conectar();
                return personasGuardadas.stream().anyMatch(p -> p.tieneIdentificacion(codigoTipo, identificacion));
            }

            @Override
            public boolean existeCorreo(String correo) {
                conectar();
                return personasGuardadas.stream().anyMatch(p -> p.tieneCorreo(correo));
            }

            @Override
            public boolean existeCodigoEmpleado(String codigo) {
                conectar();
                return personasGuardadas.stream().anyMatch(p -> p instanceof Empleado e && e.tieneCodigoEmpleado(codigo));
            }

            @Override
            public boolean existeCodigoDistribuidor(String codigo) {
                conectar();
                return personasGuardadas.stream().anyMatch(p -> p instanceof Distribuidor d && d.tieneCodigoDistribuidor(codigo));
            }

            @Override
            public <T extends Persona> List<T> listarPorTipo(Class<T> tipo) {
                conectar();
                return personasGuardadas.stream().filter(tipo::isInstance).map(tipo::cast).toList();
            }

            @Override
            public void eliminar(Persona persona) {
                conectar();
                if (fallaAlGuardar) {
                    throw new ErrorAccesoDatos("No fue posible establecer conexión con la base de datos.");
                }
                personasGuardadas.removeIf(p -> p.esLaMismaQue(persona));
                cuentas.remove(persona.cuenta().nombreUsuario().toLowerCase());
            }

            @Override
            public void guardar(Persona persona) {
                conectar();
                if (fallaAlGuardar) {
                    throw new ErrorAccesoDatos("No fue posible establecer conexión con la base de datos.");
                }
                // Una persona ya guardada (mismo id) se reemplaza: es una modificación (CLI-002).
                personasGuardadas.removeIf(p -> p.esLaMismaQue(persona));
                personasGuardadas.add(persona);
                cuentas.values().removeIf(c -> c == persona.cuenta());
                cuentas.put(persona.cuenta().nombreUsuario().toLowerCase(), persona.cuenta());
            }
        };
    }

    /** La conexión funciona para leer, pero falla al guardar (FE de ACC-004). */
    public void simularFallaAlGuardar() {
        fallaAlGuardar = true;
    }

    public IRepositorioRoles roles() {
        return codigo -> {
            conectar();
            return Optional.of(rol(codigo));
        };
    }

    public List<Persona> personasGuardadas() {
        return List.copyOf(personasGuardadas);
    }

    public IRepositorioUsuarios usuarios() {
        return new IRepositorioUsuarios() {
            @Override
            public boolean existeNombreUsuario(String nombre) {
                conectar();
                return personasGuardadas.stream().anyMatch(p -> p.tieneNombreUsuario(nombre)) || cuentas.containsKey(nombre.toLowerCase());
            }

            @Override
            public Optional<Usuario> buscarPorNombreUsuario(String nombre) {
                conectar();
                return Optional.ofNullable(cuentas.get(nombre.toLowerCase()));
            }

            @Override
            public Optional<Usuario> buscarPorCorreo(String correo) {
                conectar();
                return personasGuardadas.stream().filter(p -> p.tieneCorreo(correo)).findFirst()
                        .map(p -> cuentas.get(p.cuenta().nombreUsuario().toLowerCase()));
            }

            @Override
            public void guardar(Usuario usuario) {
                conectar();
                cuentas.put(usuario.nombreUsuario().toLowerCase(), usuario);
            }
        };
    }

    private final List<edu.udistrital.ChibchaWeb.modelo.dominio.entities.SolicitudEliminacion> solicitudes = new ArrayList<>();

    /** Solicitudes de eliminación (CLI-003, CLI-004); al guardar una nueva se le asigna id. */
    public edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioSolicitudesEliminacion solicitudes() {
        return new edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioSolicitudesEliminacion() {
            @Override
            public Optional<edu.udistrital.ChibchaWeb.modelo.dominio.entities.SolicitudEliminacion> buscarPorId(Long id) {
                conectar();
                return solicitudes.stream().filter(s -> s.id().filter(id::equals).isPresent()).findFirst();
            }

            @Override
            public List<edu.udistrital.ChibchaWeb.modelo.dominio.entities.SolicitudEliminacion> buscarPendientes() {
                conectar();
                return solicitudes.stream().filter(s -> s.estaPendiente()).toList().reversed();
            }

            @Override
            public void guardar(edu.udistrital.ChibchaWeb.modelo.dominio.entities.SolicitudEliminacion s) {
                conectar();
                if (fallaAlGuardar) {
                    throw new ErrorAccesoDatos("No fue posible establecer conexión con la base de datos.");
                }
                if (s.id().isEmpty()) {
                    solicitudes.add(new edu.udistrital.ChibchaWeb.modelo.dominio.entities.SolicitudEliminacion(
                            (long) solicitudes.size() + 1, s.solicitante(), s.fechaSolicitud(), s.motivo(), s.estado(),
                            s.fechaAtencion().orElse(null)));
                }
            }
        };
    }

    public List<edu.udistrital.ChibchaWeb.modelo.dominio.entities.SolicitudEliminacion> solicitudesGuardadas() {
        return List.copyOf(solicitudes);
    }

    private final List<edu.udistrital.ChibchaWeb.modelo.dominio.entities.SolicitudDominio> solicitudesDominio = new ArrayList<>();

    /** Solicitudes de dominio (DOM-002). */
    public edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioSolicitudesDominio solicitudesDominio() {
        return s -> {
            conectar();
            if (fallaAlGuardar) {
                throw new ErrorAccesoDatos("No fue posible establecer conexión con la base de datos.");
            }
            solicitudesDominio.add(s);
        };
    }

    public List<edu.udistrital.ChibchaWeb.modelo.dominio.entities.SolicitudDominio> solicitudesDominioGuardadas() {
        return List.copyOf(solicitudesDominio);
    }

    private final List<edu.udistrital.ChibchaWeb.modelo.dominio.entities.Cargo> cargos = new ArrayList<>();

    /** Cargos (PAG-002). */
    public edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioCargos cargos() {
        return c -> {
            conectar();
            if (fallaAlGuardar) {
                throw new ErrorAccesoDatos("No fue posible establecer conexión con la base de datos.");
            }
            cargos.add(c);
        };
    }

    public List<edu.udistrital.ChibchaWeb.modelo.dominio.entities.Cargo> cargosGuardados() {
        return List.copyOf(cargos);
    }

    private final List<edu.udistrital.ChibchaWeb.modelo.dominio.entities.Ticket> tickets = new ArrayList<>();

    /** Tickets (TCK-002…005): al guardar uno nuevo se le asigna id; los demás se reemplazan. */
    public edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioTickets tickets() {
        return new edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioTickets() {
            @Override
            public Long guardar(edu.udistrital.ChibchaWeb.modelo.dominio.entities.Ticket t) {
                conectar();
                if (fallaAlGuardar) {
                    throw new ErrorAccesoDatos("No fue posible establecer conexión con la base de datos.");
                }
                if (t.id().isPresent()) {
                    tickets.removeIf(x -> x.esLaMismaQue(t));
                    tickets.add(t);
                    return t.id().get();
                }
                long id = tickets.size() + 1L;
                tickets.add(edu.udistrital.ChibchaWeb.modelo.dominio.entities.Ticket.reconstituir(id, t.titulo(),
                        t.detalleAcciones(), t.comportamientoAnomalo(), t.fechaIncidente(), t.fechaCreacion(),
                        t.reportante(), t.sitioWeb().orElse(null), t.nivelActual(), t.estado().codigo(),
                        t.atendidoPor().orElse(null), t.solucion().orElse(null), t.fechaResolucion().orElse(null)));
                return id;
            }

            @Override
            public Optional<edu.udistrital.ChibchaWeb.modelo.dominio.entities.Ticket> buscarPorId(Long id) {
                conectar();
                return tickets.stream().filter(t -> t.id().filter(id::equals).isPresent()).findFirst();
            }

            @Override
            public List<edu.udistrital.ChibchaWeb.modelo.dominio.entities.Ticket> buscarPorCriterio(
                    edu.udistrital.ChibchaWeb.modelo.dominio.repositories.CriterioTickets c) {
                conectar();
                return tickets.stream()
                        .filter(t -> c.id() == null || t.id().filter(c.id()::equals).isPresent())
                        .filter(t -> c.codigoEstado() == null || t.estado().codigo().equals(c.codigoEstado()))
                        .filter(t -> c.numeroNivel() == null || t.nivelActual().numero() == c.numeroNivel())
                        .filter(t -> c.desde() == null || !t.fechaCreacion().toLocalDate().isBefore(c.desde()))
                        .filter(t -> c.hasta() == null || !t.fechaCreacion().toLocalDate().isAfter(c.hasta()))
                        .filter(t -> c.idReportante() == null
                                || t.reportante().id().filter(c.idReportante()::equals).isPresent())
                        .toList().reversed();
            }
        };
    }

    public List<edu.udistrital.ChibchaWeb.modelo.dominio.entities.Ticket> ticketsGuardados() {
        return List.copyOf(tickets);
    }

    private void conectar() {
        if (sinConexion) {
            throw new ErrorAccesoDatos("No fue posible establecer conexión con la base de datos.");
        }
    }

    private static <T extends edu.udistrital.ChibchaWeb.modelo.dominio.entities.CatalogoBase> Optional<T> porCodigo(List<T> lista, String codigo) {
        return lista.stream().filter(x -> x.tieneCodigo(codigo)).findFirst();
    }
}
