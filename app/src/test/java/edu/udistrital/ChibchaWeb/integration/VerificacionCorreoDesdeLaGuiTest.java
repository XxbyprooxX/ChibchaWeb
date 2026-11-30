package edu.udistrital.ChibchaWeb.integration;

import edu.udistrital.ChibchaWeb.App;
import edu.udistrital.ChibchaWeb.presentation.puertos.PuertoVerificacionCorreo;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionRed;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.NotificadorCorreo;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * ACC-006 por el camino de la aplicación: VerificacionCorreoDialog → PuertoVerificacionCorreo
 * (VerificacionCorreoControlador) → EnviarCodigoVerificacion / VerificarCodigo → dominio → INotificador (bandeja
 * simulada que la pantalla muestra).
 *
 * @trace CU-ACC-006 DS-ACC-006 DA-ACC-006
 */
class VerificacionCorreoDesdeLaGuiTest {
    private static jakarta.persistence.EntityManagerFactory fabrica;

    @org.junit.jupiter.api.BeforeAll
    static void abrirBase() {
        fabrica = BaseDePruebas.fabrica("pruebas_gui_acc006");
    }

    @org.junit.jupiter.api.AfterAll
    static void cerrarBase() {
        if (fabrica != null) {
            fabrica.close();
        }
    }

    private static final Pattern SEIS_DIGITOS = Pattern.compile("\\b(\\d{6})\\b");

    @AfterEach
    void limpiar() {
        System.clearProperty("chibchaweb.simularErrorRed");
        System.clearProperty("chibchaweb.simularErrorBD");
    }

    private static String codigoDe(NotificadorCorreo.CorreoEnviado correo) {
        Matcher m = SEIS_DIGITOS.matcher(correo.cuerpo);
        assertTrue(m.find(), "el correo trae el código de 6 dígitos");
        return m.group(1);
    }

    @Test
    void cuAcc006_fp_elCodigoDeLaBandejaVerificaElCorreo() throws Exception {
        PuertoVerificacionCorreo servicio = App.componerServicios(fabrica).verificacionCorreo("luz@correo.co");

        NotificadorCorreo.CorreoEnviado correo = servicio.enviarCodigo();

        assertEquals("luz@correo.co", correo.destinatario);
        assertEquals(1, servicio.getEnviosRealizados());
        assertEquals(3, servicio.getIntentosRestantes());
        assertTrue(servicio.validar(codigoDe(correo)));
    }

    @Test
    void cuAcc006_fe1_codigoIncorrectoDescuentaUnIntento() throws Exception {
        PuertoVerificacionCorreo servicio = App.componerServicios(fabrica).verificacionCorreo("luz@correo.co");
        servicio.enviarCodigo();

        assertFalse(servicio.validar("abc"));
        assertEquals(2, servicio.getIntentosRestantes());
    }

    @Test
    void cuAcc006_fe5_conLosIntentosAgotadosLaPantallaRecibeElMensaje() throws Exception {
        PuertoVerificacionCorreo servicio = App.componerServicios(fabrica).verificacionCorreo("luz@correo.co");
        servicio.enviarCodigo();
        for (int i = 0; i < 3; i++) {
            servicio.validar("x");
        }

        ExcepcionNegocio ex = assertThrows(ExcepcionNegocio.class, () -> servicio.validar("x"));
        assertEquals("Se agotaron los intentos de verificación.", ex.getMessage());
    }

    @Test
    void cuAcc006_fe2_elSextoEnvioEsElLimite() throws Exception {
        PuertoVerificacionCorreo servicio = App.componerServicios(fabrica).verificacionCorreo("luz@correo.co");
        for (int i = 0; i < 5; i++) {
            servicio.enviarCodigo();
        }

        ExcepcionNegocio ex = assertThrows(ExcepcionNegocio.class, servicio::enviarCodigo);
        assertEquals("Se alcanzó el límite de 5 envíos del código.", ex.getMessage());
    }

    @Test
    void cuAcc006_sinBaseDeDatosAlVerificarLaPantallaRecibeElMensajeDeDatos() throws Exception {
        PuertoVerificacionCorreo servicio = App.componerServicios(fabrica).verificacionCorreo("luz@correo.co");
        String codigo = codigoDe(servicio.enviarCodigo());
        System.setProperty("chibchaweb.simularErrorBD", "true");

        ExcepcionNegocio ex = assertThrows(ExcepcionNegocio.class, () -> servicio.validar(codigo));
        assertEquals("No fue posible establecer conexión con la base de datos.", ex.getMessage());
    }

    @Test
    void cuAcc006_fe4_errorDeRedSimulado() {
        System.setProperty("chibchaweb.simularErrorRed", "true");
        PuertoVerificacionCorreo servicio = App.componerServicios(fabrica).verificacionCorreo("luz@correo.co");

        ExcepcionRed ex = assertThrows(ExcepcionRed.class, servicio::enviarCodigo);
        assertEquals("No fue posible contactar el servidor de correo.", ex.getMessage());
    }
}
