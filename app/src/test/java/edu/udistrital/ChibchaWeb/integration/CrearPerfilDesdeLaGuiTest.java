package edu.udistrital.ChibchaWeb.integration;

import edu.udistrital.ChibchaWeb.domain.entities.Usuario;
import edu.udistrital.ChibchaWeb.infrastructure.persistence.RepositorioPersonasJpa;
import edu.udistrital.ChibchaWeb.infrastructure.persistence.RepositorioUsuariosJpa;
import edu.udistrital.ChibchaWeb.presentation.puertos.PuertoCrearPerfil;
import edu.udistrital.ChibchaWeb.presentation.puertos.PuertoVerificacionCorreo;
import edu.udistrital.ChibchaWeb.presentation.puertos.ServiciosPresentacion;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Cliente;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.DatosPerfil;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Direccion;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Rol;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.AlmacenDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.Sesion;
import jakarta.persistence.EntityManagerFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * ACC-004 por el camino de la aplicación: CrearPerfilPanel → PuertoCrearPerfil (CrearPerfilControlador) →
 * ValidarRegistroCliente / CrearPerfilCliente → dominio → PostgreSQL, con ACC-006 por el diálogo de verificación y la
 * copia de transición en la memoria de la GUI.
 *
 * @trace CU-ACC-004 DS-ACC-004 DA-ACC-004
 */
class CrearPerfilDesdeLaGuiTest {
    private static final Pattern SEIS_DIGITOS = Pattern.compile("\\b(\\d{6})\\b");
    private static EntityManagerFactory fabrica;
    private static ServiciosPresentacion servicios;
    private final AlmacenDatos almacen = AlmacenDatos.get();

    @BeforeAll
    static void preparar() {
        fabrica = BaseDePruebas.fabrica("pruebas_gui_acc004");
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
        d.nombreCompleto = "Camila Torres";
        d.correo = correo;
        d.telefono = "3105550000";
        d.direccion = new Direccion("Calle 100 # 10-10", "Bogotá", "Cundinamarca", "Colombia", "");
        d.nombreUsuario = usuario;
        d.credencial = "Clave#2026a";
        d.confirmacionCredencial = "Clave#2026a";
        d.incluyeCredencial = true;
        d.plan = almacen.planes.get(1);
        d.periodoPago = almacen.periodos.get(0);
        d.incluyeTarjeta = true;
        d.franquicia = almacen.franquicias.get(0);
        d.numeroTarjeta = "4111111111111111";
        d.nombreTitular = "CAMILA TORRES";
        d.mesVencimiento = 12;
        d.anioVencimiento = 2030;
        d.codigoSeguridad = "123";
        return d;
    }

    private static void verificarCorreo(String correo) throws Exception {
        PuertoVerificacionCorreo verificacion = servicios.verificacionCorreo(correo);
        Matcher m = SEIS_DIGITOS.matcher(verificacion.enviarCodigo().cuerpo);
        assertTrue(m.find());
        assertTrue(verificacion.validar(m.group(1)));
    }

    @Test
    void cuAcc004_fp_elClienteQuedaEnPostgreSQLYPuedeIniciarSesion() throws Exception {
        PuertoCrearPerfil registro = servicios.crearPerfil();
        registro.nuevoRegistro();
        DatosPerfil datos = cliente("ctorres", "camila.torres@correo.co", "1077000222");
        assertTrue(registro.validar(datos, Rol.CLIENTE, null).isValido());
        verificarCorreo(datos.correo);

        Cliente creado = registro.crearCliente(datos);

        assertEquals("Camila Torres", creado.getNombreCompleto(), "la pantalla recibe el cliente (copia de la GUI)");
        Usuario cuenta = new RepositorioUsuariosJpa(fabrica).buscarPorNombreUsuario("ctorres").orElseThrow();
        assertTrue(new RepositorioPersonasJpa(fabrica).buscarPorCuenta(cuenta).isPresent(), "guardado en PostgreSQL");
        assertEquals(Rol.CLIENTE, servicios.iniciarSesion().iniciarSesion("ctorres", "Clave#2026a".toCharArray()).getRol());
    }

    @Test
    void cuAcc004_fe2_alTercerRechazoElRegistroSeCierra() {
        PuertoCrearPerfil registro = servicios.crearPerfil();
        registro.nuevoRegistro();
        DatosPerfil malo = cliente("cmal", "sin-arroba", "1077000333");
        for (int i = 0; i < 2; i++) {
            assertFalse(registro.validar(malo, Rol.CLIENTE, null).isValido());
            assertFalse(registro.registroCerrado());
        }
        registro.validar(malo, Rol.CLIENTE, null);
        assertTrue(registro.registroCerrado());

        registro.nuevoRegistro();
        assertFalse(registro.registroCerrado(), "al volver a mostrar el formulario empieza un registro nuevo");
    }

    @Test
    void cuAcc004_fe3_sinVerificarElCorreoNoSeCrea() {
        PuertoCrearPerfil registro = servicios.crearPerfil();
        registro.nuevoRegistro();
        DatosPerfil datos = cliente("csinverificar", "sin.verificar@correo.co", "1077000444");

        ExcepcionNegocio e = assertThrows(ExcepcionNegocio.class, () -> registro.crearCliente(datos));

        assertEquals("No se creó el perfil porque el correo electrónico no fue verificado.", e.getMessage());
        assertFalse(new RepositorioUsuariosJpa(fabrica).existeNombreUsuario("csinverificar"));
    }

    @Test
    void unaCuentaQueSoloEstaEnPostgreSQLTambienAbreSesionEnLaGui() throws Exception {
        PuertoCrearPerfil registro = servicios.crearPerfil();
        registro.nuevoRegistro();
        DatosPerfil datos = cliente("cotrarun", "otra.ejecucion@correo.co", "1077000555");
        verificarCorreo(datos.correo);
        registro.crearCliente(datos);
        // Simula una ejecución anterior: la copia de la GUI ya no existe, solo la fila de PostgreSQL.
        almacen.usuarios.removeIf(u -> u.getNombreUsuario().equals("cotrarun"));
        almacen.clientes.removeIf(c -> c.getCorreo().equals("otra.ejecucion@correo.co"));

        var enSesion = servicios.iniciarSesion().iniciarSesion("cotrarun", "Clave#2026a".toCharArray());

        assertEquals("cotrarun", enSesion.getNombreUsuario());
        assertEquals("Camila Torres", Sesion.persona().getNombreCompleto());
    }
}
