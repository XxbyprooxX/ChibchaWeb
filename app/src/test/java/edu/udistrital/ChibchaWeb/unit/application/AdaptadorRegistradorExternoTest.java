package edu.udistrital.ChibchaWeb.unit.application;

import edu.udistrital.ChibchaWeb.modelo.servicios.integracion.AdaptadorRegistradorExterno;
import edu.udistrital.ChibchaWeb.modelo.servicios.integracion.ApiRegistradorExterno;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.ErrorRed;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Adapter del registrador de dominios (plan v16, 4.1): {@link AdaptadorRegistradorExterno} traduce el estado de texto y
 * el código HTTP de {@link ApiRegistradorExterno} (Adaptee) a lo que espera {@code IRegistradorDominios}.
 *
 * @trace CU-DOM-002 DA-DOM-002
 */
class AdaptadorRegistradorExternoTest {
    private static final String ERROR_RED = "chibchaweb.simularErrorRed";

    @AfterEach
    void limpiar() {
        System.clearProperty(ERROR_RED);
    }

    @Test
    void cuDom002_fp_unaOpcionDisponibleSeTraduceATrue() {
        assertTrue(new AdaptadorRegistradorExterno(new ApiRegistradorExterno(() -> 0.9)).verificarDisponibilidad("www.a.co"));
    }

    @Test
    void cuDom002_fa1_unaOpcionTomadaSeTraduceAFalse() {
        assertFalse(new AdaptadorRegistradorExterno(new ApiRegistradorExterno(() -> 0.1)).verificarDisponibilidad("www.a.co"));
    }

    @Test
    void cuDom002_fp_elArchivoAceptadoNoLanzaError() {
        assertDoesNotThrow(() -> new AdaptadorRegistradorExterno(new ApiRegistradorExterno(() -> 0.5))
                .enviarSolicitud("<solicitud/>"));
    }

    @Test
    void cuDom002_s3_unCodigoHttpDeFallaSeTraduceAErrorRed() {
        System.setProperty(ERROR_RED, "true");
        assertThrows(ErrorRed.class, () -> new AdaptadorRegistradorExterno(new ApiRegistradorExterno(() -> 0.5))
                .enviarSolicitud("<solicitud/>"));
    }
}
