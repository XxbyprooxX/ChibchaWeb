package edu.udistrital.ChibchaWeb.integration;

import edu.udistrital.ChibchaWeb.App;
import edu.udistrital.ChibchaWeb.presentation.puertos.PuertoIniciarSesion;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.EstadoCuenta;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Modulo;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Usuario;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.AlmacenDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.Sesion;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * ACC-002 por el camino que usa la aplicación: pantalla → IniciarSesionControlador → IniciarSesion → dominio →
 * Repository sobre el almacén de la GUI, con las cuentas de demostración.
 *
 * @trace CU-ACC-002 DS-ACC-002 DA-ACC-002
 */
class IniciarSesionDesdeLaGuiTest {
    private static jakarta.persistence.EntityManagerFactory fabrica;

    @org.junit.jupiter.api.BeforeAll
    static void abrirBase() {
        fabrica = BaseDePruebas.fabrica("pruebas_gui_acc002");
    }

    @org.junit.jupiter.api.AfterAll
    static void cerrarBase() {
        if (fabrica != null) {
            fabrica.close();
        }
    }

    private final AlmacenDatos almacen = AlmacenDatos.get();
    private final PuertoIniciarSesion login = App.componerServicios(fabrica).iniciarSesion();

    @AfterEach
    void cerrar() {
        Sesion.cerrar();
        System.clearProperty("chibchaweb.simularErrorBD");
    }

    /** RF-31 sin regresiones: cada cuenta de demostración ve los mismos módulos que con la regla fija de la GUI. */
    @Test
    void cuAcc002_fp_cadaRolVeLosMismosModulosQueAntes() throws Exception {
        List<String> diferencias = new ArrayList<>();
        for (Usuario u : List.copyOf(almacen.usuarios)) {
            if (u.getEstadoCuenta() != EstadoCuenta.ACTIVA) {
                continue;
            }
            Usuario enSesion = login.iniciarSesion(u.getNombreUsuario(), AlmacenDatos.CLAVE_DEMO.toCharArray());
            assertEquals(u, enSesion);
            for (Modulo m : Modulo.values()) {
                if (Sesion.permite(m) != m.permite(u.getRol())) {
                    diferencias.add(u.getNombreUsuario() + " (" + u.getRol() + "): " + m);
                }
            }
            Sesion.cerrar();
        }
        assertTrue(diferencias.isEmpty(), String.join("\n", diferencias));
    }

    @Test
    void cuAcc002_fe1_mensajeDeCredencialesYIntentoGuardadoEnLaBase() {
        var cuentas = new edu.udistrital.ChibchaWeb.infrastructure.persistence.RepositorioUsuariosJpa(fabrica);
        int antes = cuentas.buscarPorNombreUsuario("rrhh").orElseThrow().intentosFallidos();

        ExcepcionNegocio e = assertThrows(ExcepcionNegocio.class, () -> login.iniciarSesion("rrhh", "mala".toCharArray()));

        assertEquals("Usuario o contraseña incorrectos. Intentos restantes: " + (4 - antes), e.getMessage());
        assertEquals(antes + 1, cuentas.buscarPorNombreUsuario("rrhh").orElseThrow().intentosFallidos(),
                "el intento queda en PostgreSQL (Q1 = a)");
    }

    @Test
    void cuAcc002_fe2_errorDeBaseDeDatosSimulado() {
        System.setProperty("chibchaweb.simularErrorBD", "true");
        ExcepcionBaseDatos e = assertThrows(ExcepcionBaseDatos.class,
                () -> login.iniciarSesion("admin", AlmacenDatos.CLAVE_DEMO.toCharArray()));
        assertEquals("No fue posible establecer conexión con la base de datos.", e.getMessage());
    }
}
