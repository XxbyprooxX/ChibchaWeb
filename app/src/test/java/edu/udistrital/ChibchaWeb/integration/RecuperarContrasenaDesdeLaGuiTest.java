package edu.udistrital.ChibchaWeb.integration;

import edu.udistrital.ChibchaWeb.controlador.puertos.PuertoRecuperarContrasena;
import edu.udistrital.ChibchaWeb.controlador.puertos.ServiciosPresentacion;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.AlmacenDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.Sesion;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.EstadoCuenta;
import edu.udistrital.ChibchaWeb.modelo.persistencia.RepositorioUsuariosJpa;
import jakarta.persistence.EntityManagerFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * ACC-003 por el camino de la aplicación: RecuperarContrasenaPanel → PuertoRecuperarContrasena
 * (RecuperarContrasenaControlador) → SolicitarRecuperacion / RestablecerCredencial → dominio → PostgreSQL, con el
 * enlace por la bandeja de correo simulada. La clave nueva sirve en ACC-002.
 *
 * @trace CU-ACC-003 DA-ACC-003
 */
class RecuperarContrasenaDesdeLaGuiTest {
    private static final String NUEVA = "Nueva#2026b";
    private static EntityManagerFactory fabrica;
    private static ServiciosPresentacion servicios;

    @BeforeAll
    static void preparar() {
        fabrica = BaseDePruebas.fabrica("pruebas_gui_acc003");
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

    @Test
    void cuAcc003_fp_conElEnlaceDelCorreoLaNuevaClaveSirveParaIniciarSesion() throws Exception {
        PuertoRecuperarContrasena recuperar = servicios.recuperarContrasena();

        String token = recuperar.solicitarRecuperacion("mcastro");

        assertEquals("mfcastro@correo.co", recuperar.correoDeToken(token));
        recuperar.cambiarContrasena(token, NUEVA.toCharArray(), NUEVA.toCharArray());
        assertEquals("mcastro", servicios.iniciarSesion().iniciarSesion("mcastro", NUEVA.toCharArray()).getNombreUsuario());
        Sesion.cerrar();
        assertThrows(ExcepcionNegocio.class,
                () -> servicios.iniciarSesion().iniciarSesion("mcastro", AlmacenDatos.CLAVE_DEMO.toCharArray()));
    }

    @Test
    void cuAcc003_fe1_cuentaNoEncontrada() {
        ExcepcionNegocio e = assertThrows(ExcepcionNegocio.class,
                () -> servicios.recuperarContrasena().solicitarRecuperacion("no.existe@correo.co"));
        assertEquals("No se encontró una cuenta asociada a \"no.existe@correo.co\".", e.getMessage());
    }

    @Test
    void cuAcc003_fe5_laConfirmacionDistintaSeRechaza() throws Exception {
        PuertoRecuperarContrasena recuperar = servicios.recuperarContrasena();
        String token = recuperar.solicitarRecuperacion("asuarez");

        ExcepcionNegocio e = assertThrows(ExcepcionNegocio.class,
                () -> recuperar.cambiarContrasena(token, NUEVA.toCharArray(), "Otra#2026c".toCharArray()));
        assertEquals("La confirmación no coincide con la nueva contraseña.", e.getMessage());
    }

    @Test
    void cuAcc003_fa1_unaCuentaBloqueadaPorAcc002VuelveAEntrar() throws Exception {
        for (int i = 0; i < 5; i++) {
            assertThrows(ExcepcionNegocio.class,
                    () -> servicios.iniciarSesion().iniciarSesion("pmendoza", "mala".toCharArray()));
        }
        RepositorioUsuariosJpa cuentas = new RepositorioUsuariosJpa(fabrica);
        assertEquals(EstadoCuenta.BLOQUEADA, cuentas.buscarPorNombreUsuario("pmendoza").orElseThrow().estadoCuenta());

        PuertoRecuperarContrasena recuperar = servicios.recuperarContrasena();
        String token = recuperar.solicitarRecuperacion("pedro.mendoza@correo.co");
        recuperar.cambiarContrasena(token, NUEVA.toCharArray(), NUEVA.toCharArray());

        assertEquals(EstadoCuenta.ACTIVA, cuentas.buscarPorNombreUsuario("pmendoza").orElseThrow().estadoCuenta());
        assertEquals("pmendoza", servicios.iniciarSesion().iniciarSesion("pmendoza", NUEVA.toCharArray()).getNombreUsuario());
    }

    @Test
    void cuAcc003_fe4_alPedirOtroEnlaceElAnteriorDejaDeValer() throws Exception {
        String token = servicios.recuperarContrasena().solicitarRecuperacion("jrodriguez");

        // Otro formulario (u otra ejecución): el enlace queda en PostgreSQL y un enlace nuevo reemplaza al anterior.
        PuertoRecuperarContrasena otraEjecucion = BaseDePruebas.servicios(fabrica).recuperarContrasena();
        otraEjecucion.solicitarRecuperacion("jrodriguez");
        assertThrows(ExcepcionNegocio.class,
                () -> otraEjecucion.cambiarContrasena(token, NUEVA.toCharArray(), NUEVA.toCharArray()),
                "al pedir otro enlace, el anterior deja de valer");
    }
}
