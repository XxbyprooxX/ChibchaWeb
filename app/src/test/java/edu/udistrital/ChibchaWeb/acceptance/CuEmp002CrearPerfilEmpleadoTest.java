package edu.udistrital.ChibchaWeb.acceptance;

import edu.udistrital.ChibchaWeb.dobles.PasarelaPagoFalsa;
import edu.udistrital.ChibchaWeb.dobles.RelojAjustable;
import edu.udistrital.ChibchaWeb.dobles.RepositoriosEnMemoria;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Empleado;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.EstadoCuenta;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Usuario;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CodigoCrearPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.DatosPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoCrearPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.CrearPerfilEmpleado;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ServicioCrearPerfilEmpleado;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ServicioValidarDatos;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ValidarDatos;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Pruebas de aceptación de CU-EMP-002 Crear Perfil Empleado: ramas de DA-EMP-002 (incluye ACC-005).
 * «Reintentar/Salir» tras un error de datos son de la pantalla.
 *
 * @trace CU-EMP-002 DA-EMP-002
 */
class CuEmp002CrearPerfilEmpleadoTest {
    private RepositoriosEnMemoria repositorios;
    private CrearPerfilEmpleado crear;

    @BeforeEach
    void preparar() {
        repositorios = RepositoriosEnMemoria.conCatalogos();
        ValidarDatos validar = new ServicioValidarDatos(repositorios.catalogos(), repositorios.personas(), repositorios.usuarios(),
                new PasarelaPagoFalsa(), new RelojAjustable(LocalDateTime.of(2026, 11, 30, 10, 0)));
        crear = new ServicioCrearPerfilEmpleado(validar, repositorios.catalogos(), repositorios.personas(), () -> "sal-emp");
    }

    static DatosPerfil empleado(String usuario, String codigo, String area, Integer nivel) {
        DatosPerfil d = new DatosPerfil();
        d.codigoTipoIdentificacion = "CC";
        d.identificacion = "1098765432";
        d.nombreCompleto = "Laura Gómez";
        d.correo = "laura@chibchaweb.co";
        d.telefono = "3001234567";
        d.nombreUsuario = usuario;
        d.credencial = "Clave#2026a";
        d.confirmacionCredencial = "Clave#2026a";
        d.incluyeCredencial = true;
        d.codigoEmpleado = codigo;
        d.codigoArea = area;
        d.numeroNivelSoporte = nivel;
        return d;
    }

    @Test
    void cuEmp002_fp_seGuardanLaCuentaYElEmpleadoConElRolDeSuArea() {
        ResultadoCrearPerfil r = crear.crearPerfilEmpleado(empleado("lgomez", "EMP-099", "SOP", 1));

        assertEquals(CodigoCrearPerfil.PERFIL_CREADO, r.codigo());
        Empleado guardado = (Empleado) repositorios.personasGuardadas().getFirst();
        assertEquals("EMP-099", guardado.codigoEmpleado());
        assertEquals(1, guardado.nivelSoporte().orElseThrow().numero());
        Usuario cuenta = guardado.cuenta();
        assertEquals("SOPORTE", cuenta.rol().orElseThrow().codigo(), "el rol es el asociado al área");
        assertEquals(EstadoCuenta.ACTIVA, cuenta.estadoCuenta());
        assertEquals(Usuario.calcularHash("sal-emp", "Clave#2026a"), cuenta.hashCredencial());
    }

    @Test
    void cuEmp002_fe1_datosNoValidosNoSeGuardan() {
        ResultadoCrearPerfil r = crear.crearPerfilEmpleado(empleado("lgomez", "E-1", "FAC", null));

        assertEquals(CodigoCrearPerfil.DATOS_NO_VALIDOS, r.codigo());
        assertTrue(repositorios.personasGuardadas().isEmpty());
    }

    @Test
    void cuEmp002_fe1_unCodigoDeEmpleadoRepetidoEsDatoYaRegistrado() {
        repositorios.registrarEmpleado(5L, "79000005", "otro@chibchaweb.co", "otroemp", "EMP-099");

        ResultadoCrearPerfil r = crear.crearPerfilEmpleado(empleado("lgomez", "EMP-099", "FAC", null));

        assertEquals(CodigoCrearPerfil.DATOS_NO_VALIDOS, r.codigo());
    }

    @Test
    void cuEmp002_fe2_errorAlConectarALaBaseDeDatos() {
        repositorios.simularFallaDeConexion();

        assertEquals(CodigoCrearPerfil.ERROR_CONEXION_BD, crear.crearPerfilEmpleado(empleado("lgomez", "EMP-099", "FAC", null)).codigo());
    }

    @Test
    void cuEmp002_fe2_siFallaAlGuardarNoQuedaNada() {
        repositorios.simularFallaAlGuardar();

        assertEquals(CodigoCrearPerfil.ERROR_CONEXION_BD, crear.crearPerfilEmpleado(empleado("lgomez", "EMP-099", "FAC", null)).codigo());
        assertTrue(repositorios.personasGuardadas().isEmpty());
    }
}
