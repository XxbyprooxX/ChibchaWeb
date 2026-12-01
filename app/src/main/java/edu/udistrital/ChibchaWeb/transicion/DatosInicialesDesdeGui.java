package edu.udistrital.ChibchaWeb.transicion;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.AlcancePermiso;
import edu.udistrital.ChibchaWeb.modelo.persistencia.entidades.*;
import edu.udistrital.ChibchaWeb.vista.navegacion.Rutas;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Cliente;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Distribuidor;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Empleado;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Modulo;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Pagador;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Persona;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Rol;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Usuario;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.AlmacenDatos;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

import java.security.SecureRandom;
import java.util.Arrays;
import java.util.List;
import java.util.HexFormat;
import java.util.Map;
import java.util.Optional;
import java.util.function.Supplier;
import java.util.stream.Collectors;

/**
 * Datos iniciales de PostgreSQL (decisión Q1 = a del plan de ACC-004), tomados de la GUI presentada para que la app
 * se vea igual. Carga catálogos, roles, módulos, permisos (un {@code PermisoSimple} por módulo, asignado según
 * {@code Modulo.permite}), parámetros de la empresa y las cuentas de demostración con su persona. Cada cuenta recibe
 * una sal aleatoria (RNF-07) y la clave de demostración. Es idempotente: solo inserta lo que falta, por código o por
 * nombre de usuario, y nunca regenera una credencial existente.
 *
 * @trace CU-ACC-004 CU-ACC-002 CU-CLI-003 dominio:Rol dominio:ParametroSistema dominio:SolicitudEliminacion
 */
public final class DatosInicialesDesdeGui {
    private static final int BYTES_SAL = 16;
    private static final String SIMPLE = "SIMPLE";

    private final EntityManagerFactory fabrica;
    private final AlmacenDatos almacen;
    private final SecureRandom aleatorio = new SecureRandom();

    public DatosInicialesDesdeGui(EntityManagerFactory fabrica, AlmacenDatos almacen) {
        this.fabrica = fabrica;
        this.almacen = almacen;
    }

    /** Inserta en una sola transacción lo que todavía no está en la base. */
    public void cargar() {
        try (EntityManager em = fabrica.createEntityManager()) {
            em.getTransaction().begin();
            try {
                Map<Rol, RolJpa> roles = cargarRoles(em);
                cargarPermisos(em, roles);
                cargarPermisosDeConsulta(em, roles);
                cargarParametros(em);
                cargarCatalogos(em, roles);
                em.flush();
                almacen.usuarios.forEach(u -> cargarCuenta(em, u, roles));
                em.flush();
                cargarSolicitudesEliminacion(em);
                completarCupos(em);
                cargarTickets(em);
                em.getTransaction().commit();
            } catch (RuntimeException e) {
                if (em.getTransaction().isActive()) {
                    em.getTransaction().rollback();
                }
                throw e;
            }
        }
    }

    // ------------------------------------------------------------ roles, módulos y permisos
    private Map<Rol, RolJpa> cargarRoles(EntityManager em) {
        return Arrays.stream(Rol.values()).collect(Collectors.toMap(r -> r, r -> porCodigo(em, RolJpa.class, r.name(),
                () -> catalogo(new RolJpa(), r.name(), r.getEtiqueta()))));
    }

    private void cargarPermisos(EntityManager em, Map<Rol, RolJpa> roles) {
        for (Modulo m : Modulo.values()) {
            if (m == Modulo.INICIO) {
                continue; // Inicio no es un módulo del modelo: la GUI lo muestra siempre.
            }
            String gestion = RepositoriosAlmacenGui.GESTION.get(m);
            ModuloSistemaJpa modulo = porCodigo(em, ModuloSistemaJpa.class, m.name(), () -> {
                ModuloSistemaJpa nuevo = catalogo(new ModuloSistemaJpa(), m.name(), m.getTitulo());
                nuevo.orden = m.ordinal();
                nuevo.rutaVista = Rutas.rutaDe(m);
                nuevo.casoDeUsoGestion = gestion;
                return nuevo;
            });
            PermisoJpa permiso = porCodigo(em, PermisoJpa.class, "GESTIONAR_" + m.name(), () -> {
                PermisoJpa nuevo = catalogo(new PermisoJpa(), "GESTIONAR_" + m.name(), m.getTitulo());
                nuevo.tipoPermiso = SIMPLE;
                nuevo.codigoOperacion = gestion;
                nuevo.modulo = modulo;
                return nuevo;
            });
            roles.forEach((rolGui, rol) -> {
                if (m.permite(rolGui) && rol.asignaciones.stream().noneMatch(a -> a.permiso == permiso)) {
                    AsignacionPermisoJpa asignacion = new AsignacionPermisoJpa();
                    asignacion.rol = rol;
                    asignacion.permiso = permiso;
                    asignacion.alcance = AlcancePermiso.TODOS.name();
                    rol.asignaciones.add(asignacion);
                }
            });
        }
    }

    /**
     * Permisos CONS-002/003/004 con su alcance por rol (decisión R1 del plan de CONS, tomada de la GUI presentada):
     * el cliente, el distribuidor, el empleado y el de soporte solo ven sus propios datos; los demás, todos.
     */
    private static final Map<String, Map<Rol, AlcancePermiso>> CONSULTAS = Map.of(
            "CONS-002", Map.of(Rol.CLIENTE, AlcancePermiso.PROPIO, Rol.ADMINISTRADOR, AlcancePermiso.TODOS,
                    Rol.EMPLEADO, AlcancePermiso.TODOS, Rol.RRHH, AlcancePermiso.TODOS, Rol.SOPORTE, AlcancePermiso.TODOS,
                    Rol.DISTRIBUIDOR, AlcancePermiso.TODOS),
            "CONS-003", Map.of(Rol.DISTRIBUIDOR, AlcancePermiso.PROPIO, Rol.ADMINISTRADOR, AlcancePermiso.TODOS,
                    Rol.EMPLEADO, AlcancePermiso.TODOS, Rol.RRHH, AlcancePermiso.TODOS, Rol.SOPORTE, AlcancePermiso.TODOS),
            "CONS-004", Map.of(Rol.EMPLEADO, AlcancePermiso.PROPIO, Rol.SOPORTE, AlcancePermiso.PROPIO,
                    Rol.ADMINISTRADOR, AlcancePermiso.TODOS, Rol.RRHH, AlcancePermiso.TODOS));

    private void cargarPermisosDeConsulta(EntityManager em, Map<Rol, RolJpa> roles) {
        ModuloSistemaJpa consultas = porCodigo(em, ModuloSistemaJpa.class, Modulo.CONSULTAS.name(), null);
        CONSULTAS.forEach((operacion, alcances) -> {
            PermisoJpa permiso = porCodigo(em, PermisoJpa.class, operacion, () -> {
                PermisoJpa nuevo = catalogo(new PermisoJpa(), operacion, "Consulta " + operacion);
                nuevo.tipoPermiso = SIMPLE;
                nuevo.codigoOperacion = operacion;
                nuevo.modulo = consultas;
                return nuevo;
            });
            alcances.forEach((rolGui, alcance) -> {
                RolJpa rol = roles.get(rolGui);
                if (rol.asignaciones.stream().noneMatch(a -> a.permiso == permiso)) {
                    AsignacionPermisoJpa asignacion = new AsignacionPermisoJpa();
                    asignacion.rol = rol;
                    asignacion.permiso = permiso;
                    asignacion.alcance = alcance.name();
                    rol.asignaciones.add(asignacion);
                }
            });
        });
    }

    private void cargarParametros(EntityManager em) {
        RepositoriosAlmacenGui.PARAMETROS_GUI.forEach((codigo, valor) -> porCodigo(em, ParametroSistemaJpa.class, codigo,
                () -> {
                    ParametroSistemaJpa nuevo = catalogo(new ParametroSistemaJpa(), codigo, codigo);
                    nuevo.valor = valor;
                    return nuevo;
                }));
    }

    // ------------------------------------------------------------ catálogos
    private void cargarCatalogos(EntityManager em, Map<Rol, RolJpa> roles) {
        almacen.tiposIdentificacion.forEach(t -> porCodigo(em, TipoIdentificacionJpa.class, t.getCodigo(), () -> {
            TipoIdentificacionJpa nuevo = catalogo(new TipoIdentificacionJpa(), t.getCodigo(), t.getNombre());
            nuevo.patronFormato = t.getPatronFormato();
            nuevo.longitudMinima = t.getLongitudMinima();
            nuevo.longitudMaxima = t.getLongitudMaxima();
            return nuevo;
        }));
        almacen.franquicias.forEach(f -> porCodigo(em, FranquiciaTarjetaJpa.class, f.getCodigo(), () -> {
            FranquiciaTarjetaJpa nuevo = catalogo(new FranquiciaTarjetaJpa(), f.getCodigo(), f.getNombre());
            nuevo.longitudesNumero = Arrays.stream(f.getLongitudesNumero()).mapToObj(String::valueOf)
                    .collect(Collectors.joining(","));
            nuevo.longitudCodigoSeguridad = f.getLongitudCodigoSeguridad();
            nuevo.prefijos = String.join(",", f.getPrefijos());
            return nuevo;
        }));
        almacen.planes.forEach(p -> porCodigo(em, PlanHostingJpa.class, p.getCodigo(), () -> {
            PlanHostingJpa nuevo = catalogo(new PlanHostingJpa(), p.getCodigo(), p.getNombre());
            nuevo.precioMensual = p.getPrecioMensual();
            return nuevo;
        }));
        almacen.periodos.forEach(p -> porCodigo(em, PeriodoPagoJpa.class, p.getCodigo(), () -> {
            PeriodoPagoJpa nuevo = catalogo(new PeriodoPagoJpa(), p.getCodigo(), p.getNombre());
            nuevo.numeroMeses = p.getNumeroMeses();
            nuevo.porcentajeDescuento = p.getPorcentajeDescuento();
            return nuevo;
        }));
        almacen.areas.forEach(a -> porCodigo(em, AreaEmpleadoJpa.class, a.getCodigo(), () -> {
            AreaEmpleadoJpa nuevo = catalogo(new AreaEmpleadoJpa(), a.getCodigo(), a.getNombre());
            nuevo.rolAsociado = roles.get(a.getRolAsociado());
            return nuevo;
        }));
        almacen.niveles.forEach(n -> porCodigo(em, NivelSoporteJpa.class, n.getCodigo(), () -> {
            NivelSoporteJpa nuevo = catalogo(new NivelSoporteJpa(), n.getCodigo(), n.getNombre());
            nuevo.numero = n.getNumero();
            return nuevo;
        }));
        almacen.categorias.forEach(c -> porCodigo(em, CategoriaDistribuidorJpa.class, c.getCodigo(), () -> {
            CategoriaDistribuidorJpa nuevo = catalogo(new CategoriaDistribuidorJpa(), c.getCodigo(), c.getNombre());
            nuevo.porcentajeComision = c.getPorcentajeComision();
            nuevo.ventasActivasMinimas = c.getVentasActivasMinimas();
            nuevo.ventasActivasMaximas = c.getVentasActivasMaximas() == Integer.MAX_VALUE ? null : c.getVentasActivasMaximas();
            return nuevo;
        }));
    }

    // ------------------------------------------------------------ cuentas y personas de demostración
    private void cargarCuenta(EntityManager em, Usuario cuentaGui, Map<Rol, RolJpa> roles) {
        boolean yaEsta = !em.createQuery("select u from UsuarioJpa u where u.nombreUsuario = :n", UsuarioJpa.class)
                .setParameter("n", cuentaGui.getNombreUsuario()).getResultList().isEmpty();
        if (yaEsta) {
            return;
        }
        UsuarioJpa cuenta = new UsuarioJpa();
        cuenta.nombreUsuario = cuentaGui.getNombreUsuario();
        cuenta.sal = HexFormat.of().formatHex(bytesAleatorios());
        cuenta.hashCredencial = edu.udistrital.ChibchaWeb.modelo.dominio.entities.Usuario.calcularHash(cuenta.sal, AlmacenDatos.CLAVE_DEMO);
        cuenta.estadoCuenta = cuentaGui.getEstadoCuenta().name();
        cuenta.rol = roles.get(cuentaGui.getRol());
        Optional<PersonaJpa> persona = persona(em, cuentaGui.getPersona());
        if (persona.isEmpty()) {
            // El administrador sembrado en la GUI es un Empleado sin área: la cuenta existe sin persona.
            em.persist(cuenta);
            return;
        }
        persona.get().cuenta = cuenta;
        em.persist(persona.get());
    }

    /** TCK (K6): los tickets de la GUI presentada se siembran una vez; después PostgreSQL es la fuente. */
    private void cargarTickets(EntityManager em) {
        boolean yaHay = !em.createQuery("select t.id from TicketJpa t", Long.class).setMaxResults(1)
                .getResultList().isEmpty();
        if (yaHay) {
            return;
        }
        for (var t : almacen.tickets.reversed()) {
            List<ClienteJpa> reportante = em.createQuery("select c from ClienteJpa c where c.cuenta.nombreUsuario = :n",
                    ClienteJpa.class).setParameter("n", t.getReportante().getNombreUsuario()).getResultList();
            if (reportante.isEmpty()) {
                continue;
            }
            TicketJpa fila = new TicketJpa();
            fila.titulo = t.getTitulo();
            fila.detalleAcciones = t.getDetalleAcciones();
            fila.comportamientoAnomalo = t.getComportamientoAnomalo();
            fila.fechaIncidente = t.getFechaIncidente();
            fila.fechaCreacion = t.getFechaCreacion();
            fila.reportante = reportante.getFirst();
            fila.sitioWeb = t.getSitioWeb() == null ? null : reportante.getFirst().sitiosWeb.stream()
                    .filter(s -> s.nombre.equals(t.getSitioWeb().getUrlDominio())).findFirst().orElse(null);
            fila.nivelActual = em.createQuery("select n from NivelSoporteJpa n where n.numero = :n", NivelSoporteJpa.class)
                    .setParameter("n", t.getNivelActual().getNumero()).getSingleResult();
            fila.estado = t.getEstado().name();
            fila.solucion = t.getSolucion();
            fila.fechaResolucion = t.getFechaResolucion();
            fila.atendidoPor = t.getAtendidoPor() == null ? null : em.createQuery(
                            "select e from EmpleadoJpa e where e.cuenta.nombreUsuario = :n", EmpleadoJpa.class)
                    .setParameter("n", t.getAtendidoPor().getNombreUsuario()).getResultStream().findFirst().orElse(null);
            em.persist(fila);
        }
    }

    /** PAG-002 (G3): las tarjetas guardadas antes de existir el cupo toman el de la GUI presentada. */
    private void completarCupos(EntityManager em) {
        java.util.stream.Stream.concat(almacen.clientes.stream(), almacen.distribuidores.stream())
                .flatMap(p -> p.getTarjetas().stream())
                .forEach(t -> em.createQuery("select t from TarjetaCreditoJpa t where t.numero = :n"
                                + " and t.cupoDisponible is null", TarjetaCreditoJpa.class)
                        .setParameter("n", t.getNumero()).getResultList()
                        .forEach(fila -> fila.cupoDisponible = t.getCupoDisponible()));
    }

    /**
     * Solicitudes de eliminación de la demostración (CLI-003, CLI-004): solo para los clientes que todavía no tienen
     * ninguna en la base, así no se duplican al volver a arrancar.
     */
    private void cargarSolicitudesEliminacion(EntityManager em) {
        for (var s : almacen.solicitudesEliminacion) {
            String usuario = s.getSolicitante().getNombreUsuario();
            List<ClienteJpa> cliente = em.createQuery("select c from ClienteJpa c where c.cuenta.nombreUsuario = :n",
                    ClienteJpa.class).setParameter("n", usuario).getResultList();
            boolean yaTiene = cliente.isEmpty() || !em.createQuery(
                    "select s from SolicitudEliminacionJpa s where s.solicitante = :c", SolicitudEliminacionJpa.class)
                    .setParameter("c", cliente.getFirst()).getResultList().isEmpty();
            if (yaTiene) {
                continue;
            }
            SolicitudEliminacionJpa fila = new SolicitudEliminacionJpa();
            fila.solicitante = cliente.getFirst();
            fila.fechaSolicitud = s.getFechaSolicitud();
            fila.motivo = s.getMotivo();
            fila.estado = s.getEstado().name();
            fila.fechaAtencion = s.getFechaAtencion();
            em.persist(fila);
        }
    }

    private byte[] bytesAleatorios() {
        byte[] sal = new byte[BYTES_SAL];
        aleatorio.nextBytes(sal);
        return sal;
    }

    private Optional<PersonaJpa> persona(EntityManager em, Persona p) {
        PersonaJpa persona = switch (p) {
            case Cliente c -> cliente(em, c);
            case Empleado e when e.getArea() != null -> empleado(em, e);
            case Distribuidor d -> distribuidor(em, d);
            default -> null;
        };
        if (persona == null) {
            return Optional.empty();
        }
        persona.tipoIdentificacion = porCodigo(em, TipoIdentificacionJpa.class, p.getTipoIdentificacion().getCodigo(), null);
        persona.identificacion = p.getIdentificacion();
        persona.nombreCompleto = p.getNombreCompleto();
        persona.correo = p.getCorreo();
        persona.telefono = p.getTelefono();
        persona.direccion = direccion(p);
        if (p instanceof Pagador pagador) {
            pagador.getTarjetas().forEach(t -> persona.tarjetas.add(tarjeta(em, persona, t)));
        }
        return Optional.of(persona);
    }

    private ClienteJpa cliente(EntityManager em, Cliente c) {
        ClienteJpa cliente = new ClienteJpa();
        c.getSitiosWeb().forEach(s -> {
            SitioWebJpa sitio = new SitioWebJpa();
            sitio.cliente = cliente;
            sitio.nombre = s.getUrlDominio();
            sitio.plan = porCodigo(em, PlanHostingJpa.class, s.getPlan().getCodigo(), null);
            sitio.periodoPago = porCodigo(em, PeriodoPagoJpa.class, s.getPeriodoPago().getCodigo(), null);
            cliente.sitiosWeb.add(sitio);
        });
        return cliente;
    }

    private EmpleadoJpa empleado(EntityManager em, Empleado e) {
        EmpleadoJpa empleado = new EmpleadoJpa();
        empleado.codigoEmpleado = e.getCodigoEmpleado();
        empleado.area = porCodigo(em, AreaEmpleadoJpa.class, e.getArea().getCodigo(), null);
        if (e.getNivelSoporte() != null) {
            empleado.nivelSoporte = porCodigo(em, NivelSoporteJpa.class, e.getNivelSoporte().getCodigo(), null);
        }
        return empleado;
    }

    private DistribuidorJpa distribuidor(EntityManager em, Distribuidor d) {
        DistribuidorJpa distribuidor = new DistribuidorJpa();
        distribuidor.codigoDistribuidor = d.getCodigoDistribuidor();
        distribuidor.categoria = porCodigo(em, CategoriaDistribuidorJpa.class, d.getCategoria().getCodigo(), null);
        return distribuidor;
    }

    private static DireccionJpa direccion(Persona p) {
        DireccionJpa direccion = new DireccionJpa();
        var d = p.getDireccion();
        direccion.linea = d.getLinea();
        direccion.ciudad = d.getCiudad();
        direccion.departamento = d.getDepartamento();
        direccion.pais = d.getPais();
        direccion.codigoPostal = d.getCodigoPostal();
        return direccion;
    }

    /** La tarjeta se guarda sin el código de seguridad: el modelo no lo almacena (TarjetaCredito). */
    private TarjetaCreditoJpa tarjeta(EntityManager em, PersonaJpa pagador,
                                      edu.udistrital.ChibchaWeb.controlador.simulado.modelo.TarjetaCredito t) {
        TarjetaCreditoJpa tarjeta = new TarjetaCreditoJpa();
        tarjeta.pagador = pagador;
        tarjeta.numero = t.getNumero();
        tarjeta.nombreTitular = t.getNombreTitular();
        tarjeta.mesVencimiento = t.getMesVencimiento();
        tarjeta.anioVencimiento = t.getAnioVencimiento();
        tarjeta.esPredeterminada = t.isPredeterminada();
        tarjeta.cupoDisponible = t.getCupoDisponible();
        tarjeta.franquicia = porCodigo(em, FranquiciaTarjetaJpa.class, t.getFranquicia().getCodigo(), null);
        return tarjeta;
    }

    // ------------------------------------------------------------ utilidades
    /** Fila del catálogo con ese código; si no existe y hay con qué crearla, la inserta. */
    private static <T> T porCodigo(EntityManager em, Class<T> clase, String codigo, Supplier<T> nueva) {
        Optional<T> existente = em.createQuery("select x from " + clase.getSimpleName() + " x where x.codigo = :c", clase)
                .setParameter("c", codigo).getResultStream().findFirst();
        if (existente.isPresent() || nueva == null) {
            return existente.orElseThrow(() -> new IllegalStateException("Falta " + clase.getSimpleName() + " " + codigo));
        }
        T fila = nueva.get();
        em.persist(fila);
        return fila;
    }

    private static <T> T catalogo(T fila, String codigo, String nombre) {
        try {
            fila.getClass().getField("codigo").set(fila, codigo);
            fila.getClass().getField("nombre").set(fila, nombre);
            return fila;
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException(e);
        }
    }
}
