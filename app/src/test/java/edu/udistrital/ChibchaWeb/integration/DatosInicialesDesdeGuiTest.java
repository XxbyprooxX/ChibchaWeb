package edu.udistrital.ChibchaWeb.integration;

import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoInicioSesion;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.IniciarSesion;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ServicioIniciarSesion;
import edu.udistrital.ChibchaWeb.dobles.RelojFijo;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.ParametroSistema;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Usuario;
import edu.udistrital.ChibchaWeb.modelo.persistencia.config.UnidadPersistencia;
import edu.udistrital.ChibchaWeb.modelo.persistencia.RepositorioParametrosJpa;
import edu.udistrital.ChibchaWeb.modelo.persistencia.RepositorioPersonasJpa;
import edu.udistrital.ChibchaWeb.modelo.persistencia.RepositorioUsuariosJpa;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Modulo;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.AlmacenDatos;
import edu.udistrital.ChibchaWeb.transicion.DatosInicialesDesdeGui;
import jakarta.persistence.EntityManagerFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.sql.DriverManager;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

/**
 * Datos iniciales de PostgreSQL (decisión Q1 = a del plan de ACC-004): catálogos, roles, permisos, módulos,
 * parámetros y las cuentas de demostración de la GUI presentada, con sal aleatoria (RNF-07). Se puede ejecutar varias
 * veces sin duplicar nada.
 *
 * @trace CU-ACC-004 CU-ACC-002 dominio:ParametroSistema dominio:Rol
 */
class DatosInicialesDesdeGuiTest {
    private static final String ESQUEMA = "pruebas_datos_iniciales";
    private static EntityManagerFactory fabrica;

    @BeforeAll
    static void preparar() {
        exigirBase();
        fabrica = UnidadPersistencia.crear(ESQUEMA, "drop-and-create");
        new DatosInicialesDesdeGui(fabrica, AlmacenDatos.get()).cargar();
    }

    @AfterAll
    static void cerrar() {
        if (fabrica != null) {
            fabrica.close();
        }
    }

    private static IniciarSesion iniciarSesion() {
        return new ServicioIniciarSesion(new RepositorioUsuariosJpa(fabrica), new RepositorioPersonasJpa(fabrica),
                new RepositorioParametrosJpa(fabrica), new RelojFijo(LocalDate.of(2026, 11, 30)));
    }

    @Test
    void lasCuentasDeDemostracionEntranConSusModulosComoEnLaGui() {
        List<String> diferencias = new ArrayList<>();
        // Solo las cuentas de demostración: otras clases de prueba agregan cuentas con otra clave al mismo almacén.
        String hashDemo = edu.udistrital.ChibchaWeb.controlador.simulado.servicio.Seguridad.hash(AlmacenDatos.CLAVE_DEMO);
        var demo = AlmacenDatos.get().usuarios.stream().filter(u -> hashDemo.equals(u.getHashCredencial())).toList();
        assertTrue(demo.size() >= 10, "Faltan cuentas de demostración: " + demo.size());
        for (var cuentaGui : demo) {
            ResultadoInicioSesion r = iniciarSesion().iniciarSesion(cuentaGui.getNombreUsuario(), AlmacenDatos.CLAVE_DEMO);
            List<String> esperados = Arrays.stream(Modulo.values())
                    .filter(m -> m != Modulo.INICIO && m.permite(cuentaGui.getRol())).map(Enum::name).toList();
            List<String> obtenidos = r.exitoso() ? r.sesion().modulos().stream().map(m -> m.codigo()).toList() : List.of();
            if (!r.exitoso() || !esperados.equals(obtenidos)) {
                diferencias.add(cuentaGui.getNombreUsuario() + ": " + r.mensaje() + " " + obtenidos + " ≠ " + esperados);
            }
        }
        assertTrue(diferencias.isEmpty(), String.join("\n", diferencias));
    }

    @Test
    void cadaCuentaTieneSuPropiaSal() {
        Usuario cliente = new RepositorioUsuariosJpa(fabrica).buscarPorNombreUsuario("cliente").orElseThrow();
        Usuario empleado = new RepositorioUsuariosJpa(fabrica).buscarPorNombreUsuario("empleado").orElseThrow();
        assertFalse(cliente.sal().isEmpty());
        assertNotEquals(cliente.sal(), empleado.sal());
        assertNotEquals(cliente.hashCredencial(), empleado.hashCredencial(), "misma clave, distinta sal (RNF-07)");
    }

    @Test
    void lasPersonasDeDemostracionQuedanConSusDatos() {
        Usuario laura = new RepositorioUsuariosJpa(fabrica).buscarPorNombreUsuario("cliente").orElseThrow();
        assertEquals("Laura Gómez Pardo", new RepositorioPersonasJpa(fabrica).buscarPorCuenta(laura).orElseThrow().nombreCompleto());
        assertTrue(new RepositorioPersonasJpa(fabrica).existeCorreo("contacto@andinos.co"));
        assertTrue(new RepositorioPersonasJpa(fabrica).existeCodigoEmpleado("EMP-030"));
    }

    @Test
    void losParametrosDeLaEmpresaQuedanCargados() {
        RepositorioParametrosJpa parametros = new RepositorioParametrosJpa(fabrica);
        assertEquals("5", parametros.buscarPorCodigo(ParametroSistema.MAX_INTENTOS_SESION).orElseThrow().valor());
        assertEquals("5", parametros.buscarPorCodigo(ParametroSistema.MAX_ENVIOS_CODIGO).orElseThrow().valor());
        assertEquals("3", parametros.buscarPorCodigo(ParametroSistema.MAX_INTENTOS_CODIGO).orElseThrow().valor());
        assertEquals("10", parametros.buscarPorCodigo(ParametroSistema.VIGENCIA_TOKEN_MINUTOS).orElseThrow().valor());
        assertEquals("CLIENTE", parametros.buscarPorCodigo(ParametroSistema.ROL_CLIENTE).orElseThrow().valor());
    }

    @Test
    void cargarDosVecesNoDuplicaNiCambiaLasClaves() {
        Usuario antes = new RepositorioUsuariosJpa(fabrica).buscarPorNombreUsuario("cliente").orElseThrow();
        long filas = contarFilas();

        new DatosInicialesDesdeGui(fabrica, AlmacenDatos.get()).cargar();

        assertEquals(filas, contarFilas());
        Usuario despues = new RepositorioUsuariosJpa(fabrica).buscarPorNombreUsuario("cliente").orElseThrow();
        assertEquals(antes.sal(), despues.sal(), "no se vuelven a generar las credenciales");
    }

    private static long contarFilas() {
        try (var em = fabrica.createEntityManager()) {
            long total = 0;
            for (String entidad : List.of("RolJpa", "ModuloSistemaJpa", "PermisoJpa", "AsignacionPermisoJpa",
                    "ParametroSistemaJpa", "TipoIdentificacionJpa", "FranquiciaTarjetaJpa", "PlanHostingJpa",
                    "PeriodoPagoJpa", "AreaEmpleadoJpa", "NivelSoporteJpa", "CategoriaDistribuidorJpa", "UsuarioJpa",
                    "PersonaJpa", "TarjetaCreditoJpa", "SitioWebJpa")) {
                total += em.createQuery("select count(x) from " + entidad + " x", Long.class).getSingleResult();
            }
            return total;
        }
    }

    /**
     * Sin PostgreSQL estas pruebas no pueden correr. Por defecto {@code gradlew test} falla (CLAUDE.md §9: no se saltan
     * pruebas para que el build pase); con {@code -Dchibchaweb.requiereBD=false} se saltan a propósito.
     */
    static void exigirBase() {
        if (baseDisponible()) {
            return;
        }
        String mensaje = "PostgreSQL no está disponible: inicie el contenedor con docker start chibchaweb-db.";
        if (Boolean.getBoolean("chibchaweb.requiereBD")) {
            org.junit.jupiter.api.Assertions.fail(mensaje);
        }
        assumeTrue(false, mensaje);
    }

    static boolean baseDisponible() {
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
