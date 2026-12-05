package edu.udistrital.ChibchaWeb.integration;

import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.IniciarSesion;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ServicioIniciarSesion;
import edu.udistrital.ChibchaWeb.dobles.RelojFijo;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Cliente;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.EstadoCuenta;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.FranquiciaTarjeta;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.PeriodoPago;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.PlanHosting;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Rol;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.SitioWeb;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TarjetaCredito;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TipoIdentificacion;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Usuario;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.ErrorAccesoDatos;
import edu.udistrital.ChibchaWeb.modelo.dominio.valueobjects.Direccion;
import edu.udistrital.ChibchaWeb.modelo.persistencia.config.UnidadPersistencia;
import edu.udistrital.ChibchaWeb.modelo.persistencia.RepositorioParametrosJpa;
import edu.udistrital.ChibchaWeb.modelo.persistencia.RepositorioPersonasJpa;
import edu.udistrital.ChibchaWeb.modelo.persistencia.RepositorioRolesJpa;
import edu.udistrital.ChibchaWeb.modelo.persistencia.RepositorioUsuariosJpa;
import edu.udistrital.ChibchaWeb.modelo.persistencia.RepositoriosCatalogoJpa;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.AlmacenDatos;
import edu.udistrital.ChibchaWeb.transicion.DatosInicialesDesdeGui;
import jakarta.persistence.EntityManagerFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * {@code IRepositorioPersonas.guardar} con JPA (ACC-004): el cliente, su cuenta, su tarjeta (sin CVV) y su sitio se
 * guardan en una sola transacción y la cuenta nueva puede iniciar sesión (ACC-002).
 *
 * @trace CU-ACC-004 dominio:IRepositorioPersonas dominio:IRepositorioRoles
 */
class GuardarPerfilJpaTest {
    private static final String ESQUEMA = "pruebas_guardar_perfil";
    private static final String CLAVE = "Clave#2026a";
    private static EntityManagerFactory fabrica;

    @BeforeAll
    static void preparar() {
        DatosInicialesDesdeGuiTest.exigirBase();
        fabrica = UnidadPersistencia.crear(ESQUEMA, "drop-and-create");
        new DatosInicialesDesdeGui(fabrica, AlmacenDatos.get()).cargar();
    }

    @AfterAll
    static void cerrar() {
        if (fabrica != null) {
            fabrica.close();
        }
    }

    private static Cliente clienteNuevo(String usuario, String correo, String identificacion) {
        var catalogos = new RepositoriosCatalogoJpa(fabrica);
        TipoIdentificacion cc = catalogos.tiposIdentificacion().buscarPorCodigo("CC").orElseThrow();
        Rol rolCliente = new RepositorioRolesJpa(fabrica).buscarPorCodigo("CLIENTE").orElseThrow();
        String sal = "sal-" + usuario;
        Usuario cuenta = new Usuario(null, usuario, Usuario.calcularHash(sal, CLAVE), sal, rolCliente, EstadoCuenta.ACTIVA, 0, null);
        Cliente cliente = new Cliente(null, cc, identificacion, "Luz Marina Rojas", correo, "3001234567",
                new Direccion("Calle 26 # 13-19", "Bogotá", "Cundinamarca", "Colombia", "110311"), cuenta);
        PlanHosting oro = catalogos.planes().buscarPorCodigo("ORO").orElseThrow();
        PeriodoPago anual = catalogos.periodos().buscarPorCodigo("ANU").orElseThrow();
        cliente.agregarSitio(new SitioWeb(null, "", oro, anual, true));
        FranquiciaTarjeta visa = catalogos.franquicias().buscarPorCodigo("VISA").orElseThrow();
        cliente.agregarTarjeta(new TarjetaCredito(null, "4111111111111111", "LUZ MARINA ROJAS", 12, 2029, visa));
        return cliente;
    }

    @Test
    void guardaClienteCuentaTarjetaYSitioYLaCuentaPuedeIniciarSesion() {
        new RepositorioPersonasJpa(fabrica).guardar(clienteNuevo("lrojas", "luz.rojas@correo.co", "1012000111"));

        Usuario cuenta = new RepositorioUsuariosJpa(fabrica).buscarPorNombreUsuario("lrojas").orElseThrow();
        Cliente guardado = assertInstanceOf(Cliente.class,
                new RepositorioPersonasJpa(fabrica).buscarPorCuenta(cuenta).orElseThrow());
        assertEquals("Luz Marina Rojas", guardado.nombreCompleto());
        assertEquals(1, guardado.tarjetas().size());
        assertEquals(1, guardado.sitiosWeb().size());
        assertTrue(new RepositorioPersonasJpa(fabrica).existeCorreo("luz.rojas@correo.co"));

        var inicio = new ServicioIniciarSesion(new RepositorioUsuariosJpa(fabrica), new RepositorioPersonasJpa(fabrica),
                new RepositorioParametrosJpa(fabrica), new RelojFijo(LocalDate.of(2026, 11, 30))).iniciarSesion("lrojas", CLAVE);
        assertTrue(inicio.exitoso(), inicio.mensaje());
        assertEquals("CLIENTE", inicio.sesion().codigoRol());
    }

    @Test
    void siFallaLaBaseNoQuedaNadaAMedias() {
        // El correo ya es de Laura (cuenta de demostración): viola UQ_persona_correo al guardar.
        Cliente repetido = clienteNuevo("otraluz", "laura.gomez@correo.co", "1012000222");

        assertThrows(ErrorAccesoDatos.class, () -> new RepositorioPersonasJpa(fabrica).guardar(repetido));

        assertFalse(new RepositorioUsuariosJpa(fabrica).existeNombreUsuario("otraluz"), "ni la cuenta queda guardada");
    }

    @Test
    void elRolDelCatalogoTraeSusModulos() {
        Rol cliente = new RepositorioRolesJpa(fabrica).buscarPorCodigo("CLIENTE").orElseThrow();
        assertFalse(cliente.obtenerModulosHabilitados().isEmpty());
        assertTrue(new RepositorioRolesJpa(fabrica).buscarPorCodigo("NO_EXISTE").isEmpty());
    }
}
