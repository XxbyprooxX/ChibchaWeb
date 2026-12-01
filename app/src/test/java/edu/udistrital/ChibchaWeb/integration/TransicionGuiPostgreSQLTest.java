package edu.udistrital.ChibchaWeb.integration;

import edu.udistrital.ChibchaWeb.App;
import edu.udistrital.ChibchaWeb.controlador.puertos.PuertoCrearPerfil;
import edu.udistrital.ChibchaWeb.controlador.puertos.PuertoRecuperarContrasena;
import edu.udistrital.ChibchaWeb.controlador.puertos.PuertoVerificacionCorreo;
import edu.udistrital.ChibchaWeb.controlador.puertos.ServiciosPresentacion;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.CodigoResultadoValidacion;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.DatosPerfil;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Direccion;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Empleado;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Rol;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.AlmacenDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.Seguridad;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.Sesion;
import jakarta.persistence.EntityManagerFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Transición de Q1 = a (plan de ACC-004): los CU migrados usan PostgreSQL, pero las pantallas aún simuladas crean,
 * cambian y eliminan cuentas en la memoria de la GUI. El inicio de sesión y el registro respetan esos cambios.
 *
 * @trace CU-ACC-002 CU-ACC-003 CU-ACC-004
 */
class TransicionGuiPostgreSQLTest {
    private static final Pattern SEIS_DIGITOS = Pattern.compile("\\b(\\d{6})\\b");
    private static final String CLAVE = "Clave#2026a";
    private static EntityManagerFactory fabrica;
    private static ServiciosPresentacion servicios;
    private final AlmacenDatos almacen = AlmacenDatos.get();

    @BeforeAll
    static void preparar() {
        fabrica = BaseDePruebas.fabrica("pruebas_transicion");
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

    private DatosPerfil cliente(String usuario, String correo, String identificacion) {
        DatosPerfil d = new DatosPerfil();
        d.tipoIdentificacion = almacen.tiposIdentificacion.get(0);
        d.identificacion = identificacion;
        d.nombreCompleto = "Paula Ríos";
        d.correo = correo;
        d.telefono = "3105550000";
        d.direccion = new Direccion("Calle 100 # 10-10", "Bogotá", "Cundinamarca", "Colombia", "");
        d.nombreUsuario = usuario;
        d.credencial = CLAVE;
        d.confirmacionCredencial = CLAVE;
        d.incluyeCredencial = true;
        d.plan = almacen.planes.get(1);
        d.periodoPago = almacen.periodos.get(0);
        d.incluyeTarjeta = true;
        d.franquicia = almacen.franquicias.get(0);
        d.numeroTarjeta = "4111111111111111";
        d.nombreTitular = "PAULA RIOS";
        d.mesVencimiento = 12;
        d.anioVencimiento = 2030;
        d.codigoSeguridad = "123";
        return d;
    }

    /** Empleado como lo crea EMP-002 simulado: solo en la memoria de la GUI. */
    private Empleado empleadoSimulado(String correo, String identificacion) {
        Empleado empleado = new Empleado(almacen.siguienteId());
        empleado.setTipoIdentificacion(almacen.tiposIdentificacion.get(0));
        empleado.setIdentificacion(identificacion);
        empleado.setNombreCompleto("Empleado Simulado");
        empleado.setCorreo(correo);
        empleado.setTelefono("3001112233");
        empleado.setDireccion(new Direccion("Carrera 7 # 71-21", "Bogotá", "Cundinamarca", "Colombia", ""));
        empleado.setCodigoEmpleado("EMP-9" + identificacion.substring(identificacion.length() - 2));
        empleado.setArea(almacen.area("FAC"));
        almacen.empleados.add(empleado);
        return empleado;
    }

    private void registrar(DatosPerfil datos) throws Exception {
        PuertoCrearPerfil registro = servicios.crearPerfil();
        registro.nuevoRegistro();
        assertTrue(registro.validar(datos, Rol.CLIENTE, null).isValido());
        PuertoVerificacionCorreo verificacion = servicios.verificacionCorreo(datos.correo);
        Matcher m = SEIS_DIGITOS.matcher(verificacion.enviarCodigo().cuerpo);
        assertTrue(m.find());
        assertTrue(verificacion.validar(m.group(1)));
        registro.crearCliente(datos);
    }

    @Test
    void unPerfilEliminadoEnUnaPantallaSimuladaYaNoPuedeIniciarSesion() throws Exception {
        registrar(cliente("prios1", "paula.rios1@correo.co", "1077100001"));
        assertEquals("prios1", servicios.iniciarSesion().iniciarSesion("prios1", CLAVE.toCharArray()).getNombreUsuario());
        Sesion.cerrar();

        // Como CLI-003/CLI-004 simulados: la cuenta sale de la memoria de la GUI.
        almacen.usuarios.removeIf(u -> u.getNombreUsuario().equals("prios1"));

        assertThrows(ExcepcionNegocio.class, () -> servicios.iniciarSesion().iniciarSesion("prios1", CLAVE.toCharArray()));
    }

    @Test
    void unaCuentaCreadaEnUnaPantallaSimuladaPuedeIniciarSesion() throws Exception {
        almacen.registrarUsuario("esimulado", CLAVE, Rol.EMPLEADO, empleadoSimulado("esimulado@chibchaweb.co", "79000001"));

        assertEquals(Rol.EMPLEADO, servicios.iniciarSesion().iniciarSesion("esimulado", CLAVE.toCharArray()).getRol());
    }

    @Test
    void unaClaveCambiadaEnUnaPantallaSimuladaEsLaQueVale() throws Exception {
        registrar(cliente("prios2", "paula.rios2@correo.co", "1077100002"));
        // Como CLI-002 o ACC-003 simulados: la clave nueva queda en la GUI.
        almacen.buscarUsuario("prios2").orElseThrow().setHashCredencial(Seguridad.hash("Nueva#2026b"));

        assertThrows(ExcepcionNegocio.class, () -> servicios.iniciarSesion().iniciarSesion("prios2", CLAVE.toCharArray()));
        assertEquals("prios2", servicios.iniciarSesion().iniciarSesion("prios2", "Nueva#2026b".toCharArray()).getNombreUsuario());
    }

    @Test
    void cuAcc003_unaCuentaCreadaEnUnaPantallaSimuladaRecuperaSuClave() throws Exception {
        almacen.registrarUsuario("esimulado3", CLAVE, Rol.EMPLEADO, empleadoSimulado("esimulado3@chibchaweb.co", "79000003"));
        PuertoRecuperarContrasena recuperar = servicios.recuperarContrasena();

        String token = recuperar.solicitarRecuperacion("esimulado3");
        recuperar.cambiarContrasena(token, "Nueva#2026b".toCharArray(), "Nueva#2026b".toCharArray());

        assertEquals("esimulado3", servicios.iniciarSesion().iniciarSesion("esimulado3", "Nueva#2026b".toCharArray()).getNombreUsuario());
    }

    @Test
    void cuAcc003_siUnaPantallaSimuladaVuelveACambiarLaClaveEsaEsLaQueVale() throws Exception {
        almacen.registrarUsuario("esimulado4", CLAVE, Rol.EMPLEADO, empleadoSimulado("esimulado4@chibchaweb.co", "79000004"));
        PuertoRecuperarContrasena recuperar = servicios.recuperarContrasena();
        String token = recuperar.solicitarRecuperacion("esimulado4");
        recuperar.cambiarContrasena(token, "Nueva#2026b".toCharArray(), "Nueva#2026b".toCharArray());

        // Luego EMP-003 simulado cambia la clave con su hash sin sal.
        almacen.buscarUsuario("esimulado4").orElseThrow().setHashCredencial(Seguridad.hash("Otra#2026c"));

        assertEquals("esimulado4", servicios.iniciarSesion().iniciarSesion("esimulado4", "Otra#2026c".toCharArray()).getNombreUsuario());
    }

    @Test
    void cuAcc003_elEnlaceVaAlCorreoQueCambioUnaPantallaSimulada() throws Exception {
        registrar(cliente("prios5", "paula.rios5@correo.co", "1077100005"));
        // Como CLI-002 simulado: el correo nuevo solo queda en la GUI.
        almacen.buscarUsuario("prios5").orElseThrow().getPersona().setCorreo("paula.nueva5@correo.co");

        PuertoRecuperarContrasena recuperar = servicios.recuperarContrasena();
        String token = recuperar.solicitarRecuperacion("paula.nueva5@correo.co");

        assertEquals("paula.nueva5@correo.co", recuperar.correoDeToken(token));
    }

    @Test
    void cuAcc002_elBloqueoDeUnaCuentaDePostgreSQLSeVeEnLasPantallasSimuladas() throws Exception {
        registrar(cliente("prios6", "paula.rios6@correo.co", "1077100006"));
        for (int i = 0; i < 5; i++) {
            assertThrows(ExcepcionNegocio.class, () -> servicios.iniciarSesion().iniciarSesion("prios6", "mala".toCharArray()));
        }

        assertEquals(edu.udistrital.ChibchaWeb.controlador.simulado.modelo.EstadoCuenta.BLOQUEADA,
                almacen.buscarUsuario("prios6").orElseThrow().getEstadoCuenta());
    }

    @Test
    void elRegistroNoAceptaDatosQueSoloEstanEnLaMemoriaDeLaGui() {
        almacen.registrarUsuario("sologui", CLAVE, Rol.EMPLEADO, empleadoSimulado("solo.en.gui@chibchaweb.co", "79000002"));
        PuertoCrearPerfil registro = servicios.crearPerfil();
        registro.nuevoRegistro();

        var r = registro.validar(cliente("sologui", "solo.en.gui@chibchaweb.co", "1077100003"), Rol.CLIENTE, null);

        assertEquals(CodigoResultadoValidacion.DATOS_YA_REGISTRADOS, r.getCodigo());
        assertTrue(r.getMensaje().contains("usuario"), r.getMensaje());
    }

    @Test
    void alReiniciarLaAppLosClientesDePostgreSQLVuelvenALaGui() throws Exception {
        registrar(cliente("prios3", "paula.rios3@correo.co", "1077100004"));
        // Otra ejecución: la memoria de la GUI no tiene la copia; al componer la app se vuelve a copiar.
        almacen.usuarios.removeIf(u -> u.getNombreUsuario().equals("prios3"));
        almacen.clientes.removeIf(c -> c.getCorreo().equals("paula.rios3@correo.co"));

        ServiciosPresentacion reiniciada = App.componerServicios(fabrica);

        assertEquals("prios3", reiniciada.iniciarSesion().iniciarSesion("prios3", CLAVE.toCharArray()).getNombreUsuario());
        assertEquals("Paula Ríos", Sesion.persona().getNombreCompleto());
    }
}
