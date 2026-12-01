package edu.udistrital.ChibchaWeb.integration;

import edu.udistrital.ChibchaWeb.controlador.puertos.PuertoModificarPerfilCliente;
import edu.udistrital.ChibchaWeb.controlador.puertos.ServiciosPresentacion;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Cliente;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.DatosPerfil;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Direccion;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Rol;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.AlmacenDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.Sesion;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Pagador;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Persona;
import edu.udistrital.ChibchaWeb.modelo.persistencia.RepositorioPersonasJpa;
import edu.udistrital.ChibchaWeb.modelo.persistencia.RepositorioUsuariosJpa;
import jakarta.persistence.EntityManagerFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * CLI-002 por el camino de la aplicación: ModificarPerfilClientePanel → PuertoModificarPerfilCliente
 * (ModificarPerfilClienteControlador) → ModificarPerfilCliente → ACC-005 → dominio → PostgreSQL, con el espejo en la
 * GUI (U2 = a).
 *
 * @trace CU-CLI-002 DA-CLI-002
 */
class ModificarPerfilClienteDesdeLaGuiTest {
    private static final String CLAVE = "Clave#2026a";
    private static EntityManagerFactory fabrica;
    private static ServiciosPresentacion servicios;
    private final AlmacenDatos almacen = AlmacenDatos.get();

    @BeforeAll
    static void preparar() {
        fabrica = BaseDePruebas.fabrica("pruebas_gui_cli002");
        servicios = BaseDePruebas.servicios(fabrica);
    }

    @AfterAll
    static void cerrar() {
        if (fabrica != null) {
            fabrica.close();
        }
    }

    @AfterEach
    void cerrarSesion() {
        Sesion.cerrar();
    }

    private Persona enPostgres(String usuario) {
        var cuenta = new RepositorioUsuariosJpa(fabrica).buscarPorNombreUsuario(usuario).orElseThrow();
        return new RepositorioPersonasJpa(fabrica).buscarPorCuenta(cuenta).orElseThrow();
    }

    /** Lo que el formulario muestra al abrir CLI-002, con los cambios que haga cada prueba. */
    private DatosPerfil formulario(String usuario, String correo, String identificacion) {
        DatosPerfil d = BaseDePruebas.datosCliente(usuario, correo, identificacion, "");
        d.credencial = "";
        d.confirmacionCredencial = "";
        d.incluyeCredencial = false;
        d.incluyeTarjeta = false;
        return d;
    }

    @Test
    void cuCli002_fp_losCambiosQuedanEnPostgreSQLYEnLaGui() throws Exception {
        BaseDePruebas.registrarCliente(servicios, "slara2", "sofia.lara2@correo.co", "1077200002", CLAVE);
        Cliente cliente = (Cliente) almacen.buscarUsuario("slara2").orElseThrow().getPersona();
        DatosPerfil d = formulario("slara2", "sofia.nueva2@correo.co", "1077200002");
        d.telefono = "3201234567";
        d.direccion = new Direccion("Carrera 15 # 93-60", "Bogotá", "Cundinamarca", "Colombia", "");
        PuertoModificarPerfilCliente puerto = servicios.modificarPerfilCliente();

        assertTrue(puerto.validar(d, Rol.CLIENTE, cliente).isValido());
        puerto.actualizarCliente(cliente, d);

        Persona guardada = enPostgres("slara2");
        assertEquals("sofia.nueva2@correo.co", guardada.correo());
        assertEquals("3201234567", guardada.telefono());
        assertEquals("Carrera 15 # 93-60", guardada.direccion().orElseThrow().linea());
        assertEquals(1, ((Pagador) guardada).tarjetas().size(), "conserva su tarjeta");
        assertEquals("sofia.nueva2@correo.co", cliente.getCorreo(), "la GUI ve el cambio");
    }

    @Test
    void cuCli002_fa1_conLaContrasenaNuevaPuedeIniciarSesion() throws Exception {
        BaseDePruebas.registrarCliente(servicios, "slara3", "sofia.lara3@correo.co", "1077200003", CLAVE);
        Cliente cliente = (Cliente) almacen.buscarUsuario("slara3").orElseThrow().getPersona();
        // CLI-002 se usa con la sesión del cliente abierta.
        servicios.iniciarSesion().iniciarSesion("slara3", CLAVE.toCharArray());
        Sesion.cerrar();
        DatosPerfil d = formulario("slara3", "sofia.lara3@correo.co", "1077200003");
        d.credencial = "Nueva#2026b";
        d.confirmacionCredencial = "Nueva#2026b";
        d.incluyeCredencial = true;

        servicios.modificarPerfilCliente().actualizarCliente(cliente, d);

        assertEquals("slara3", servicios.iniciarSesion().iniciarSesion("slara3", "Nueva#2026b".toCharArray()).getNombreUsuario());
        Sesion.cerrar();
        assertThrows(ExcepcionNegocio.class, () -> servicios.iniciarSesion().iniciarSesion("slara3", CLAVE.toCharArray()));
    }

    @Test
    void cuCli002_fa2_unaTarjetaNuevaQuedaPredeterminadaEnPostgreSQL() throws Exception {
        BaseDePruebas.registrarCliente(servicios, "slara4", "sofia.lara4@correo.co", "1077200004", CLAVE);
        Cliente cliente = (Cliente) almacen.buscarUsuario("slara4").orElseThrow().getPersona();
        DatosPerfil d = formulario("slara4", "sofia.lara4@correo.co", "1077200004");
        d.incluyeTarjeta = true;
        d.franquicia = almacen.franquicias.stream().filter(f -> f.getCodigo().equals("MASTERCARD")).findFirst().orElseThrow();
        d.numeroTarjeta = "5555555555554444";
        d.nombreTitular = "SOFIA LARA";
        d.mesVencimiento = 10;
        d.anioVencimiento = 2031;
        d.codigoSeguridad = "321";

        servicios.modificarPerfilCliente().actualizarCliente(cliente, d);

        Pagador guardado = (Pagador) enPostgres("slara4");
        assertEquals(2, guardado.tarjetas().size());
        assertEquals("5555555555554444", guardado.obtenerTarjetaPredeterminada().orElseThrow().numero());
    }

    @Test
    void cuCli002_fa3_conOtroNombreDeUsuarioSigueEntrandoConSuCuentaDePostgreSQL() throws Exception {
        BaseDePruebas.registrarCliente(servicios, "slara6", "sofia.lara6@correo.co", "1077200006", CLAVE);
        servicios.iniciarSesion().iniciarSesion("slara6", CLAVE.toCharArray());
        Sesion.cerrar();
        Cliente cliente = (Cliente) almacen.buscarUsuario("slara6").orElseThrow().getPersona();
        DatosPerfil d = formulario("sofia.lara6", "sofia.lara6@correo.co", "1077200006");

        servicios.modificarPerfilCliente().actualizarCliente(cliente, d);

        assertEquals("sofia.lara6", servicios.iniciarSesion().iniciarSesion("sofia.lara6", CLAVE.toCharArray()).getNombreUsuario());
        Sesion.cerrar();
        for (int i = 0; i < 5; i++) {
            assertThrows(ExcepcionNegocio.class,
                    () -> servicios.iniciarSesion().iniciarSesion("sofia.lara6", "mala".toCharArray()));
        }
        assertEquals(edu.udistrital.ChibchaWeb.modelo.dominio.entities.EstadoCuenta.BLOQUEADA,
                new RepositorioUsuariosJpa(fabrica).buscarPorNombreUsuario("sofia.lara6").orElseThrow().estadoCuenta(),
                "el bloqueo se guarda en PostgreSQL: la cuenta se sigue resolviendo por PostgreSQL");
    }

    @Test
    void cuCli002_fa2_repetirElNumeroDeLaTarjetaNoLaDuplica() throws Exception {
        BaseDePruebas.registrarCliente(servicios, "slara7", "sofia.lara7@correo.co", "1077200007", CLAVE);
        Cliente cliente = (Cliente) almacen.buscarUsuario("slara7").orElseThrow().getPersona();
        DatosPerfil d = formulario("slara7", "sofia.lara7@correo.co", "1077200007");
        d.incluyeTarjeta = true;
        d.franquicia = almacen.franquicias.get(0);
        d.numeroTarjeta = "4111111111111111";
        d.nombreTitular = "SOFIA LARA";
        d.mesVencimiento = 6;
        d.anioVencimiento = 2032;
        d.codigoSeguridad = "123";

        servicios.modificarPerfilCliente().actualizarCliente(cliente, d);

        Pagador guardado = (Pagador) enPostgres("slara7");
        assertEquals(1, guardado.tarjetas().size());
        assertEquals(2032, guardado.tarjetas().getFirst().anioVencimiento());
        assertEquals(1, cliente.getTarjetas().size(), "la GUI tampoco la duplica");
    }

    @Test
    void cuCli002_fe1_unCorreoDeOtroClienteNoSeGuarda() throws Exception {
        BaseDePruebas.registrarCliente(servicios, "slara5", "sofia.lara5@correo.co", "1077200005", CLAVE);
        Cliente cliente = (Cliente) almacen.buscarUsuario("slara5").orElseThrow().getPersona();
        DatosPerfil d = formulario("slara5", "mfcastro@correo.co", "1077200005");

        assertTrue(!servicios.modificarPerfilCliente().validar(d, Rol.CLIENTE, cliente).isValido());
        assertThrows(ExcepcionNegocio.class, () -> servicios.modificarPerfilCliente().actualizarCliente(cliente, d));
        assertEquals("sofia.lara5@correo.co", enPostgres("slara5").correo());
    }
}
