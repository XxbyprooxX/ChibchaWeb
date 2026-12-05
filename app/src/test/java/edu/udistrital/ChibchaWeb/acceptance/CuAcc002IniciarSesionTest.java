package edu.udistrital.ChibchaWeb.acceptance;

import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CodigoInicioSesion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoInicioSesion;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.IniciarSesion;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ServicioIniciarSesion;
import edu.udistrital.ChibchaWeb.dobles.RelojFijo;
import edu.udistrital.ChibchaWeb.dobles.RepositoriosEnMemoria;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.EstadoCuenta;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Usuario;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Pruebas de aceptación de CU-ACC-002 Iniciar Sesión: flujos de DA-ACC-002 (ADR-004) y ramas de DS-ACC-002.
 *
 * @trace CU-ACC-002 DS-ACC-002 DA-ACC-002
 */
class CuAcc002IniciarSesionTest {
    private static final String CLAVE = "Chibcha2026*";
    private static final LocalDateTime AHORA = LocalDateTime.of(2026, 11, 30, 10, 15);

    private RepositoriosEnMemoria repositorios;
    private IniciarSesion iniciarSesion;

    @BeforeEach
    void preparar() {
        repositorios = RepositoriosEnMemoria.conCatalogos();
        repositorios.registrarCuenta(5L, "admin", CLAVE, "ADMINISTRADOR", EstadoCuenta.ACTIVA);
        iniciarSesion = new ServicioIniciarSesion(repositorios.usuarios(), repositorios.personas(), repositorios.parametros(),
                new RelojFijo(AHORA));
    }

    // ---------------------------------------------------------------- FP
    @Test
    void cuAcc002_fp_credencialesValidasCarganPerfilRolYModulos() {
        repositorios.cuenta("admin").registrarIntentoFallido();

        ResultadoInicioSesion r = iniciarSesion.iniciarSesion("ADMIN", CLAVE);

        assertEquals(CodigoInicioSesion.SESION_INICIADA, r.codigo());
        assertTrue(r.exitoso());
        assertEquals("admin", r.sesion().nombreUsuario());
        assertEquals("ADMINISTRADOR", r.sesion().codigoRol());
        assertEquals(List.of("CLIENTES", "EMPLEADOS", "CONSULTAS"),
                r.sesion().modulos().stream().map(m -> m.codigo()).toList(), "módulos del rol, en orden (RF-31)");
        Usuario cuenta = repositorios.cuenta("admin");
        assertEquals(0, cuenta.intentosFallidos(), "un acceso exitoso reinicia los intentos");
        assertEquals(AHORA, cuenta.fechaUltimoAcceso().orElseThrow(), "el acceso guarda fecha y hora");
    }

    // ---------------------------------------------------------------- FE-1
    @Test
    void cuAcc002_fe1_credencialInvalidaSumaUnIntento() {
        ResultadoInicioSesion r = iniciarSesion.iniciarSesion("admin", "Otra#2026");

        assertEquals(CodigoInicioSesion.CREDENCIALES_INVALIDAS, r.codigo());
        assertEquals("Usuario o contraseña incorrectos. Intentos restantes: 4", r.mensaje());
        assertNull(r.sesion());
        assertEquals(1, repositorios.cuenta("admin").intentosFallidos(), "el intento queda guardado");
    }

    @Test
    void cuAcc002_fe1_usuarioInexistente() {
        ResultadoInicioSesion r = iniciarSesion.iniciarSesion("nadie", CLAVE);

        assertEquals(CodigoInicioSesion.CREDENCIALES_INVALIDAS, r.codigo());
        assertEquals("Usuario o contraseña incorrectos.", r.mensaje());
    }

    @Test
    void cuAcc002_fe1_alLlegarAlMaximoDeIntentosSeBloqueaLaCuenta() {
        for (int i = 0; i < 4; i++) {
            iniciarSesion.iniciarSesion("admin", "mal");
        }

        ResultadoInicioSesion r = iniciarSesion.iniciarSesion("admin", "mal");

        assertEquals(CodigoInicioSesion.CUENTA_BLOQUEADA, r.codigo());
        assertEquals("Se superó el número máximo de intentos. La cuenta ha sido bloqueada.", r.mensaje());
        assertEquals(EstadoCuenta.BLOQUEADA, repositorios.cuenta("admin").estadoCuenta());
        assertFalse(iniciarSesion.iniciarSesion("admin", CLAVE).exitoso(), "bloqueada ya no entra ni con la clave correcta");
    }

    @Test
    void cuAcc002_fe1_cuentaBloqueadaNoSumaIntentos() {
        repositorios.registrarCuenta(6L, "bloqueado", CLAVE, "CLIENTE", EstadoCuenta.BLOQUEADA);

        ResultadoInicioSesion r = iniciarSesion.iniciarSesion("bloqueado", CLAVE);

        assertEquals(CodigoInicioSesion.CUENTA_BLOQUEADA, r.codigo());
        assertEquals("La cuenta está bloqueada por exceso de intentos fallidos. Utilice la opción Recuperar Contraseña.",
                r.mensaje());
        assertEquals(0, repositorios.cuenta("bloqueado").intentosFallidos());
    }

    @Test
    void cuAcc002_fe1_cuentaInactiva() {
        repositorios.registrarCuenta(7L, "inactivo", CLAVE, "CLIENTE", EstadoCuenta.INACTIVA);

        ResultadoInicioSesion r = iniciarSesion.iniciarSesion("inactivo", CLAVE);

        assertEquals(CodigoInicioSesion.CUENTA_INACTIVA, r.codigo());
        assertEquals("La cuenta se encuentra inactiva.", r.mensaje());
    }

    @Test
    void cuAcc002_fe1_cuentaPendienteDeVerificarElCorreo() {
        repositorios.registrarCuenta(8L, "nuevo", CLAVE, "CLIENTE", EstadoCuenta.PENDIENTE_VERIFICACION);

        ResultadoInicioSesion r = iniciarSesion.iniciarSesion("nuevo", CLAVE);

        assertEquals(CodigoInicioSesion.CUENTA_NO_VERIFICADA, r.codigo());
        assertEquals("La cuenta aún no ha verificado su correo electrónico.", r.mensaje());
    }

    // ---------------------------------------------------------------- FE-2
    @Test
    void cuAcc002_fe2_errorConexionBaseDatos() {
        repositorios.simularFallaDeConexion();

        ResultadoInicioSesion r = iniciarSesion.iniciarSesion("admin", CLAVE);

        assertEquals(CodigoInicioSesion.ERROR_CONEXION_BD, r.codigo());
        assertEquals("No fue posible establecer conexión con la base de datos.", r.mensaje());
    }

    @Test
    void cuAcc002_fe2_faltaElParametroDeIntentosNoDejaLaPantallaSinRespuesta() {
        repositorios.quitarParametros();

        ResultadoInicioSesion r = iniciarSesion.iniciarSesion("admin", "mal");

        assertEquals(CodigoInicioSesion.ERROR_CONEXION_BD, r.codigo());
        assertEquals("Falta el parámetro MAX_INTENTOS_SESION.", r.mensaje());
    }

    @Test
    void cuAcc002_fe2_siFallaLaCargaDelPerfilNoSeRegistraElAcceso() {
        repositorios.cuenta("admin").registrarIntentoFallido();
        repositorios.simularFallaAlBuscarPersonas();

        ResultadoInicioSesion r = iniciarSesion.iniciarSesion("admin", CLAVE);

        assertEquals(CodigoInicioSesion.ERROR_CONEXION_BD, r.codigo());
        Usuario cuenta = repositorios.cuenta("admin");
        assertEquals(1, cuenta.intentosFallidos(), "sin sesión abierta no se reinician los intentos");
        assertTrue(cuenta.fechaUltimoAcceso().isEmpty(), "sin sesión abierta no hay último acceso");
    }
}
