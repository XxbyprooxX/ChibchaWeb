package edu.udistrital.ChibchaWeb.acceptance;

import edu.udistrital.ChibchaWeb.dobles.GeneradorSecuencial;
import edu.udistrital.ChibchaWeb.dobles.NotificadorFalso;
import edu.udistrital.ChibchaWeb.dobles.RelojAjustable;
import edu.udistrital.ChibchaWeb.dobles.RepositoriosEnMemoria;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.EstadoCuenta;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Usuario;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CodigoRecuperacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoRecuperacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.RestablecerCredencial;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.SolicitarRecuperacion;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Pruebas de aceptación de CU-ACC-003 Recuperar Contraseña: ramas de DA-ACC-003 (ADR-004) y las reglas de la decisión
 * R1 = a (confirmación, clave segura, desbloqueo). ACC-003 no tiene DS: trazabilidad CU → DA → dominio (ADR-006).
 *
 * @trace CU-ACC-003 DA-ACC-003
 */
class CuAcc003RecuperarContrasenaTest {
    private static final String CLAVE = "Chibcha2026*";
    private static final String NUEVA = "Nueva#2026b";
    private static final String CORREO = "ana@correo.co";

    private RepositoriosEnMemoria repositorios;
    private RelojAjustable reloj;
    private NotificadorFalso notificador;
    private SolicitarRecuperacion solicitar;
    private RestablecerCredencial restablecer;

    @BeforeEach
    void preparar() {
        repositorios = RepositoriosEnMemoria.conCatalogos();
        repositorios.registrarCuenta(10L, "ana", CLAVE, "CLIENTE", EstadoCuenta.ACTIVA);
        repositorios.registrarCliente(10L, "CC", "1012345678", CORREO, "ana");
        reloj = new RelojAjustable(LocalDateTime.of(2026, 11, 30, 10, 0));
        notificador = new NotificadorFalso();
        solicitar = new SolicitarRecuperacion(repositorios.usuarios(), repositorios.personas(), repositorios.parametros(),
                reloj, new GeneradorSecuencial(), notificador);
        restablecer = new RestablecerCredencial(repositorios.usuarios(), reloj, () -> "sal-nueva");
    }

    // ---------------------------------------------------------------- FP
    @Test
    void cuAcc003_fp_elEnlaceLlegaAlCorreoYLaNuevaClaveQuedaGuardada() {
        ResultadoRecuperacion envio = solicitar.ejecutar("ana");

        assertEquals(CodigoRecuperacion.ENLACE_ENVIADO, envio.codigo());
        assertEquals("ana", envio.nombreUsuario());
        assertEquals(CORREO, envio.correo());
        assertEquals(List.of(CORREO + ":" + SolicitarRecuperacion.ENLACE + "111111"), notificador.enlaces());

        ResultadoRecuperacion r = restablecer.ejecutar("ana", "111111", NUEVA, NUEVA);

        assertEquals(CodigoRecuperacion.CLAVE_ACTUALIZADA, r.codigo(), r.mensaje());
        Usuario cuenta = repositorios.cuenta("ana");
        assertTrue(cuenta.verificarCredencial(NUEVA), "postcondición: la contraseña nueva queda en el almacén Usuario");
        assertFalse(cuenta.verificarCredencial(CLAVE));
        assertEquals("sal-nueva", cuenta.sal(), "sal nueva (RNF-07)");
    }

    @Test
    void cuAcc003_fp_tambienSeBuscaPorCorreo() {
        ResultadoRecuperacion envio = solicitar.ejecutar("ANA@correo.co");

        assertEquals(CodigoRecuperacion.ENLACE_ENVIADO, envio.codigo());
        assertEquals("ana", envio.nombreUsuario());
    }

    // ---------------------------------------------------------------- FE-1 cuenta no encontrada
    @Test
    void cuAcc003_fe1_cuentaNoEncontrada() {
        ResultadoRecuperacion r = solicitar.ejecutar("nadie");

        assertEquals(CodigoRecuperacion.CUENTA_NO_ENCONTRADA, r.codigo());
        assertEquals("No se encontró una cuenta asociada a \"nadie\".", r.mensaje());
        assertTrue(notificador.enlaces().isEmpty());
    }

    @Test
    void cuAcc003_fe1_unaCuentaInactivaNoRecibeEnlace() {
        repositorios.registrarCuenta(11L, "inactiva", CLAVE, "CLIENTE", EstadoCuenta.INACTIVA);
        repositorios.registrarCliente(11L, "CC", "1012345679", "inactiva@correo.co", "inactiva");

        assertEquals(CodigoRecuperacion.CUENTA_NO_ENCONTRADA, solicitar.ejecutar("inactiva").codigo());
    }

    // ---------------------------------------------------------------- FE-2 error de red
    @Test
    void cuAcc003_fe2_errorDeRedAlEnviarElEnlace() {
        notificador.simularErrorDeRed();

        ResultadoRecuperacion r = solicitar.ejecutar("ana");

        assertEquals(CodigoRecuperacion.ERROR_RED, r.codigo());
        assertEquals("No fue posible contactar el servidor de correo.", r.mensaje());
    }

    // ---------------------------------------------------------------- FE-3 error de base de datos
    @Test
    void cuAcc003_fe3_errorDeBaseDeDatos() {
        repositorios.simularFallaDeConexion();

        assertEquals(CodigoRecuperacion.ERROR_CONEXION_BD, solicitar.ejecutar("ana").codigo());
        assertEquals(CodigoRecuperacion.ERROR_CONEXION_BD, restablecer.ejecutar("ana", "111111", NUEVA, NUEVA).codigo());
    }

    // ---------------------------------------------------------------- FE-4 enlace no válido
    @Test
    void cuAcc003_fe4_unEnlaceUsadoVencidoOAjenoNoSirve() {
        solicitar.ejecutar("ana");
        assertEquals(CodigoRecuperacion.ENLACE_NO_VALIDO, restablecer.ejecutar("ana", "999999", NUEVA, NUEVA).codigo());

        assertEquals(CodigoRecuperacion.CLAVE_ACTUALIZADA, restablecer.ejecutar("ana", "111111", NUEVA, NUEVA).codigo());
        ResultadoRecuperacion usado = restablecer.ejecutar("ana", "111111", "Otra#2026c", "Otra#2026c");
        assertEquals(CodigoRecuperacion.ENLACE_NO_VALIDO, usado.codigo());
        assertEquals("El enlace de recuperación no es válido o ya fue utilizado.", usado.mensaje());

        solicitar.ejecutar("ana");
        reloj.avanzarMinutos(11);
        assertEquals(CodigoRecuperacion.ENLACE_NO_VALIDO, restablecer.ejecutar("ana", "222222", NUEVA, NUEVA).codigo(),
                "vencido (VIGENCIA_TOKEN_MINUTOS)");
    }

    // ---------------------------------------------------------------- FE-5 reglas de la nueva clave (R1 = a)
    @Test
    void cuAcc003_fe5_laConfirmacionDebeCoincidir() {
        solicitar.ejecutar("ana");

        ResultadoRecuperacion r = restablecer.ejecutar("ana", "111111", NUEVA, "Otra#2026c");

        assertEquals(CodigoRecuperacion.DATOS_NO_VALIDOS, r.codigo());
        assertEquals("La confirmación no coincide con la nueva contraseña.", r.mensaje());
        assertTrue(repositorios.cuenta("ana").verificarCredencial(CLAVE), "la clave no cambia");
    }

    @Test
    void cuAcc003_fe5_laNuevaClaveDebeSerSegura() {
        solicitar.ejecutar("ana");

        ResultadoRecuperacion r = restablecer.ejecutar("ana", "111111", "corta", "corta");

        assertEquals(CodigoRecuperacion.DATOS_NO_VALIDOS, r.codigo());
        assertEquals(Usuario.MENSAJE_CLAVE, r.mensaje());
    }

    // ---------------------------------------------------------------- FA-1 cuenta bloqueada (R1 = a)
    @Test
    void cuAcc003_fa1_unaCuentaBloqueadaQuedaActivaConLaNuevaClave() {
        repositorios.cuenta("ana").registrarIntentoFallido();
        repositorios.cuenta("ana").bloquear();
        solicitar.ejecutar("ana");

        restablecer.ejecutar("ana", "111111", NUEVA, NUEVA);

        Usuario cuenta = repositorios.cuenta("ana");
        assertEquals(EstadoCuenta.ACTIVA, cuenta.estadoCuenta());
        assertEquals(0, cuenta.intentosFallidos());
    }
}
