package edu.udistrital.ChibchaWeb.integration;

import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CodigoResultadoValidacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.DatosPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoInicioSesion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoValidacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.SolicitudValidacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.TipoPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.CatalogosPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.IniciarSesion;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ServicioIniciarSesion;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ServicioValidarDatos;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ValidarDatos;
import edu.udistrital.ChibchaWeb.dobles.PasarelaPagoFalsa;
import edu.udistrital.ChibchaWeb.dobles.RelojFijo;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Cliente;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Persona;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Rol;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Usuario;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.ErrorAccesoDatos;
import edu.udistrital.ChibchaWeb.modelo.persistencia.config.UnidadPersistencia;
import edu.udistrital.ChibchaWeb.modelo.persistencia.RepositorioParametrosJpa;
import edu.udistrital.ChibchaWeb.modelo.persistencia.RepositorioPersonasJpa;
import edu.udistrital.ChibchaWeb.modelo.persistencia.RepositorioUsuariosJpa;
import edu.udistrital.ChibchaWeb.modelo.persistencia.RepositoriosCatalogoJpa;
import edu.udistrital.ChibchaWeb.modelo.persistencia.entidades.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.sql.DriverManager;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Repository JPA de ACC-005 contra PostgreSQL ({@code chibchaweb-db}), en un esquema propio que se crea y se borra en
 * cada ejecución. Si la base no está arriba las pruebas se saltan con un aviso (no fallan el build).
 *
 * @trace CU-ACC-005 DA-ACC-005
 */
class RepositoriosJpaTest {
    private static final String ESQUEMA = "pruebas_integracion";
    private static final String CLAVE = "Chibcha2026*";
    private static EntityManagerFactory fabrica;
    private static Long idCliente;

    @BeforeAll
    static void prepararBase() {
        DatosInicialesDesdeGuiTest.exigirBase();
        fabrica = UnidadPersistencia.crear(ESQUEMA, "drop-and-create");
        idCliente = sembrar();
    }

    @AfterAll
    static void cerrar() {
        if (fabrica != null) {
            fabrica.close();
        }
    }

    @Test
    void buscaPorIdConSuSubtipoTarjetasYSitios() {
        Optional<Persona> p = new RepositorioPersonasJpa(fabrica).buscarPorId(idCliente);
        Cliente cliente = assertInstanceOf(Cliente.class, p.orElseThrow());
        assertTrue(cliente.tieneTarjetas());
        assertTrue(cliente.tieneSitiosActivos());
        assertTrue(cliente.verificarEstructura(), "un cliente guardado completo tiene estructura válida");
    }

    @Test
    void consultasDeExistenciaDeAcc005() {
        RepositorioPersonasJpa personas = new RepositorioPersonasJpa(fabrica);
        assertTrue(personas.existeIdentificacion("cc", "1012345678"));
        assertFalse(personas.existeIdentificacion("CE", "1012345678"), "la identificación se busca por tipo y número");
        assertTrue(personas.existeCorreo("ANA@CORREO.CO"));
        assertTrue(personas.existeCodigoEmpleado("emp-001"));
        assertFalse(personas.existeCodigoDistribuidor("DIS-001"));
        assertTrue(new RepositorioUsuariosJpa(fabrica).existeNombreUsuario("AnaPerez"));
    }

    @Test
    void cuAcc005_conRepositoriosJpa() {
        RepositoriosCatalogoJpa c = new RepositoriosCatalogoJpa(fabrica);
        CatalogosPerfil catalogos = new CatalogosPerfil(c.tiposIdentificacion(), c.franquicias(), c.areas(), c.niveles(),
                c.categorias(), c.planes(), c.periodos());
        ValidarDatos validar = new ServicioValidarDatos(catalogos,
                new RepositorioPersonasJpa(fabrica), new RepositorioUsuariosJpa(fabrica),
                new PasarelaPagoFalsa(), new RelojFijo(LocalDate.of(2026, 11, 30)));

        DatosPerfil nuevo = clienteNuevo("1098765432", "laura@correo.co", "lgomez");
        assertEquals(CodigoResultadoValidacion.DATOS_VALIDOS,
                validar.validarDatos(SolicitudValidacion.alCrear(TipoPerfil.CLIENTE, nuevo)).codigo());

        ResultadoValidacion duplicado = validar.validarDatos(SolicitudValidacion.alCrear(TipoPerfil.CLIENTE,
                clienteNuevo("1012345678", "ana@correo.co", "anaperez")));
        assertEquals(CodigoResultadoValidacion.DATOS_YA_REGISTRADOS, duplicado.codigo());
        assertEquals("Ya existe un perfil registrado con: identificación, correo electrónico, usuario.", duplicado.mensaje());

        DatosPerfil sinCambios = clienteNuevo("1012345678", "ana@correo.co", "anaperez");
        sinCambios.incluyeTarjeta = false;
        sinCambios.incluyeCredencial = false;
        assertEquals(CodigoResultadoValidacion.DATOS_VALIDOS,
                validar.validarDatos(SolicitudValidacion.alModificar(TipoPerfil.CLIENTE, sinCambios, idCliente)).codigo(),
                "al modificar conserva su tarjeta y no se cuenta a sí mismo");
    }

    @Test
    void cuAcc002_laCuentaLlegaConSuRolYElCompositeDePermisos() {
        Usuario ana = new RepositorioUsuariosJpa(fabrica).buscarPorNombreUsuario("AnaPerez").orElseThrow();
        assertTrue(ana.verificarCredencial(CLAVE));
        var rol = ana.rol().orElseThrow();
        assertEquals("CLIENTE", rol.codigo());
        assertTrue(rol.tienePermiso("CONS-002"), "el permiso llega por el grupo (Composite)");
        assertEquals(List.of("CLIENTES", "CONSULTAS"), rol.obtenerModulosHabilitados().stream().map(m -> m.codigo()).toList());
        assertEquals("5", new RepositorioParametrosJpa(fabrica).buscarPorCodigo("MAX_INTENTOS_SESION").orElseThrow().valor());
        assertEquals("Ana Pérez", new RepositorioPersonasJpa(fabrica).buscarPorCuenta(ana).orElseThrow().nombreCompleto());
    }

    @Test
    void cuAcc002_conRepositoriosJpaGuardaIntentosYAcceso() {
        IniciarSesion iniciar = new ServicioIniciarSesion(new RepositorioUsuariosJpa(fabrica), new RepositorioPersonasJpa(fabrica),
                new RepositorioParametrosJpa(fabrica), new RelojFijo(LocalDate.of(2026, 11, 30)));

        assertEquals("Usuario o contraseña incorrectos. Intentos restantes: 4", iniciar.iniciarSesion("pruiz", "mala").mensaje());
        assertEquals(1, new RepositorioUsuariosJpa(fabrica).buscarPorNombreUsuario("pruiz").orElseThrow().intentosFallidos());

        ResultadoInicioSesion r = iniciar.iniciarSesion("pruiz", CLAVE);
        assertTrue(r.exitoso());
        assertEquals("Pedro Ruiz", r.sesion().nombrePersona());
        Usuario pedro = new RepositorioUsuariosJpa(fabrica).buscarPorNombreUsuario("pruiz").orElseThrow();
        assertEquals(0, pedro.intentosFallidos());
        assertEquals(LocalDate.of(2026, 11, 30).atStartOfDay(), pedro.fechaUltimoAcceso().orElseThrow(), "RelojFijo(fecha) = medianoche");
    }

    @Test
    void cuAcc002_losPermisosYModulosInactivosNoHabilitanNada() {
        Rol ventas = new RepositorioUsuariosJpa(fabrica).buscarPorNombreUsuario("lvega").orElseThrow().rol().orElseThrow();

        assertFalse(ventas.tienePermiso("CLI-003"), "permiso asignado pero inactivo");
        assertFalse(ventas.tienePermiso("CLI-004"), "hijo inactivo de un grupo activo");
        assertFalse(ventas.tienePermiso("MIG-001"), "permiso activo de un módulo inactivo");
        assertTrue(ventas.tienePermiso("CONS-003"));
        assertEquals(List.of("CONSULTAS"), ventas.obtenerModulosHabilitados().stream().map(m -> m.codigo()).toList());
    }

    @Test
    void cuAcc005_fe4_unaBaseInalcanzableEsErrorDeAccesoADatos() {
        EntityManagerFactory cerrada = UnidadPersistencia.crear(ESQUEMA, "none");
        cerrada.close();
        assertThrows(ErrorAccesoDatos.class, () -> new RepositorioPersonasJpa(cerrada).existeCorreo("x@y.co"));
    }

    // ------------------------------------------------------------------ datos
    private static DatosPerfil clienteNuevo(String identificacion, String correo, String usuario) {
        DatosPerfil d = new DatosPerfil();
        d.codigoTipoIdentificacion = "CC";
        d.identificacion = identificacion;
        d.nombreCompleto = "Laura Gómez";
        d.correo = correo;
        d.telefono = "3001234567";
        d.direccionLinea = "Calle 26 # 13-19";
        d.direccionCiudad = "Bogotá";
        d.nombreUsuario = usuario;
        d.credencial = "Clave#2026a";
        d.confirmacionCredencial = "Clave#2026a";
        d.incluyeCredencial = true;
        d.codigoPlan = "ORO";
        d.codigoPeriodoPago = "ANU";
        d.incluyeTarjeta = true;
        d.codigoFranquicia = "VISA";
        d.numeroTarjeta = "4111111111111111";
        d.nombreTitular = "LAURA GOMEZ";
        d.mesVencimiento = 12;
        d.anioVencimiento = 2028;
        d.codigoSeguridad = "123";
        return d;
    }

    private static Long sembrar() {
        EntityManager em = fabrica.createEntityManager();
        em.getTransaction().begin();
        ModuloSistemaJpa clientes = modulo("CLIENTES", "Gestión del Cliente", 1, "clientes", "CLI-001");
        ModuloSistemaJpa consultas = modulo("CONSULTAS", "Consultas", 4, "consultas", "CONS-001");
        em.persist(clientes);
        em.persist(consultas);
        PermisoJpa verClientes = permiso("SIMPLE", "CLI-002", clientes);
        PermisoJpa consultar = permiso("SIMPLE", "CONS-002", consultas);
        PermisoJpa grupo = permiso("GRUPO", null, clientes);
        grupo.codigo = "GESTION_CLIENTE";
        grupo.hijos.add(verClientes);
        grupo.hijos.add(consultar);
        em.persist(verClientes);
        em.persist(consultar);
        em.persist(grupo);
        RolJpa rol = catalogo(new RolJpa(), "SOPORTE", "Soporte");
        em.persist(rol);
        RolJpa rolCliente = catalogo(new RolJpa(), "CLIENTE", "Cliente");
        AsignacionPermisoJpa asignacion = new AsignacionPermisoJpa();
        asignacion.rol = rolCliente;
        asignacion.permiso = grupo;
        asignacion.alcance = "PROPIO";
        rolCliente.asignaciones.add(asignacion);
        em.persist(rolCliente);
        ParametroSistemaJpa maximo = catalogo(new ParametroSistemaJpa(), "MAX_INTENTOS_SESION", "Máximo de intentos");
        maximo.valor = "5";
        em.persist(maximo);
        TipoIdentificacionJpa cc = catalogo(new TipoIdentificacionJpa(), "CC", "Cédula de ciudadanía");
        cc.patronFormato = "\\d+";
        cc.longitudMinima = 6;
        cc.longitudMaxima = 10;
        em.persist(cc);
        TipoIdentificacionJpa ce = catalogo(new TipoIdentificacionJpa(), "CE", "Cédula de extranjería");
        ce.patronFormato = "[A-Za-z0-9]+";
        ce.longitudMinima = 6;
        ce.longitudMaxima = 12;
        em.persist(ce);
        FranquiciaTarjetaJpa visa = catalogo(new FranquiciaTarjetaJpa(), "VISA", "VISA");
        visa.longitudesNumero = "13,16,19";
        visa.longitudCodigoSeguridad = 3;
        visa.prefijos = "4";
        em.persist(visa);
        AreaEmpleadoJpa soporte = new AreaEmpleadoJpa();
        soporte.codigo = "SOP";
        soporte.nombre = "Soporte Técnico";
        soporte.rolAsociado = rol;
        em.persist(soporte);
        CategoriaDistribuidorJpa basico = catalogo(new CategoriaDistribuidorJpa(), "BASICO", "Básico");
        basico.porcentajeComision = new BigDecimal("10");
        em.persist(basico);
        PlanHostingJpa oro = catalogo(new PlanHostingJpa(), "ORO", "Oro");
        oro.precioMensual = new BigDecimal("45000");
        em.persist(oro);
        PeriodoPagoJpa anual = catalogo(new PeriodoPagoJpa(), "ANU", "Anual");
        anual.numeroMeses = 12;
        anual.porcentajeDescuento = new BigDecimal("15");
        em.persist(anual);

        ClienteJpa ana = new ClienteJpa();
        persona(ana, cc, "1012345678", "Ana Pérez", "ana@correo.co", "anaperez", rolCliente);
        ana.direccion = new DireccionJpa();
        ana.direccion.linea = "Cra 7 # 40-62";
        ana.direccion.ciudad = "Bogotá";
        TarjetaCreditoJpa tarjeta = new TarjetaCreditoJpa();
        tarjeta.pagador = ana;
        tarjeta.numero = "4111111111111111";
        tarjeta.nombreTitular = "ANA PEREZ";
        tarjeta.mesVencimiento = 12;
        tarjeta.anioVencimiento = 2029;
        tarjeta.esPredeterminada = true;
        tarjeta.franquicia = visa;
        ana.tarjetas.add(tarjeta);
        SitioWebJpa sitio = new SitioWebJpa();
        sitio.cliente = ana;
        sitio.nombre = "ana.co";
        sitio.plan = oro;
        sitio.periodoPago = anual;
        ana.sitiosWeb.add(sitio);
        em.persist(ana);

        EmpleadoJpa pedro = new EmpleadoJpa();
        persona(pedro, cc, "1022334455", "Pedro Ruiz", "pedro@chibchaweb.co", "pruiz", rol);
        pedro.codigoEmpleado = "EMP-001";
        pedro.area = soporte;
        em.persist(pedro);
        sembrarRolConInactivos(em, cc, clientes, consultas, soporte);
        em.getTransaction().commit();
        em.close();
        return ana.id;
    }

    /** Rol VENTAS: un permiso inactivo, un grupo con un hijo inactivo y un permiso de un módulo inactivo. */
    private static void sembrarRolConInactivos(EntityManager em, TipoIdentificacionJpa cc, ModuloSistemaJpa clientes,
                                               ModuloSistemaJpa consultas, AreaEmpleadoJpa area) {
        ModuloSistemaJpa migracion = modulo("MIGRACION", "Migración", 9, "migracion", "MIG-001");
        migracion.activo = false;
        em.persist(migracion);
        PermisoJpa inactivo = permiso("SIMPLE", "CLI-003", clientes);
        inactivo.activo = false;
        PermisoJpa hijoInactivo = permiso("SIMPLE", "CLI-004", clientes);
        hijoInactivo.activo = false;
        PermisoJpa hijoActivo = permiso("SIMPLE", "CONS-003", consultas);
        PermisoJpa grupo = permiso("GRUPO", null, consultas);
        grupo.codigo = "GRUPO_VENTAS";
        grupo.hijos.add(hijoInactivo);
        grupo.hijos.add(hijoActivo);
        PermisoJpa deModuloInactivo = permiso("SIMPLE", "MIG-001", migracion);
        for (PermisoJpa p : List.of(inactivo, hijoInactivo, hijoActivo, grupo, deModuloInactivo)) {
            em.persist(p);
        }
        RolJpa ventas = catalogo(new RolJpa(), "VENTAS", "Ventas");
        for (PermisoJpa p : List.of(inactivo, grupo, deModuloInactivo)) {
            AsignacionPermisoJpa a = new AsignacionPermisoJpa();
            a.rol = ventas;
            a.permiso = p;
            a.alcance = "PROPIO";
            ventas.asignaciones.add(a);
        }
        em.persist(ventas);
        EmpleadoJpa luis = new EmpleadoJpa();
        persona(luis, cc, "1033445566", "Luis Vega", "luis@chibchaweb.co", "lvega", ventas);
        luis.codigoEmpleado = "EMP-002";
        luis.area = area;
        em.persist(luis);
    }

    private static void persona(PersonaJpa p, TipoIdentificacionJpa tipo, String id, String nombre, String correo, String usuario,
                                RolJpa rol) {
        p.tipoIdentificacion = tipo;
        p.identificacion = id;
        p.nombreCompleto = nombre;
        p.correo = correo;
        p.telefono = "3001112233";
        p.cuenta = new UsuarioJpa();
        p.cuenta.nombreUsuario = usuario;
        p.cuenta.sal = "sal-" + usuario;
        p.cuenta.hashCredencial = edu.udistrital.ChibchaWeb.modelo.dominio.entities.Usuario.calcularHash(p.cuenta.sal, CLAVE);
        p.cuenta.estadoCuenta = "ACTIVA";
        p.cuenta.rol = rol;
    }

    private static ModuloSistemaJpa modulo(String codigo, String nombre, int orden, String ruta, String gestion) {
        ModuloSistemaJpa m = catalogo(new ModuloSistemaJpa(), codigo, nombre);
        m.orden = orden;
        m.rutaVista = ruta;
        m.casoDeUsoGestion = gestion;
        return m;
    }

    private static PermisoJpa permiso(String tipo, String operacion, ModuloSistemaJpa modulo) {
        PermisoJpa p = catalogo(new PermisoJpa(), operacion == null ? "GRUPO" : operacion, operacion == null ? "Grupo" : operacion);
        p.tipoPermiso = tipo;
        p.codigoOperacion = operacion;
        p.modulo = modulo;
        return p;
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

    private static boolean baseDisponible() {
        String url = Optional.ofNullable(System.getenv(UnidadPersistencia.URL)).orElse("jdbc:postgresql://localhost:5432/chibchaweb");
        String usuario = Optional.ofNullable(System.getenv(UnidadPersistencia.USUARIO)).orElse("chibcha");
        String clave = Optional.ofNullable(System.getenv(UnidadPersistencia.CLAVE)).orElse("chibcha");
        try (var conexion = DriverManager.getConnection(url, usuario, clave)) {
            return conexion.isValid(2);
        } catch (Exception e) {
            return false;
        }
    }
}
