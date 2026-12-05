package edu.udistrital.ChibchaWeb.unit.application;

import edu.udistrital.ChibchaWeb.dobles.RepositoriosEnMemoria;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TarjetaCredito;
import edu.udistrital.ChibchaWeb.modelo.servicios.integracion.AdaptadorFranquiciaSimulada;
import edu.udistrital.ChibchaWeb.modelo.servicios.integracion.SimuladorFranquicia;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.ResultadoTransaccion;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Adapter de la franquicia (plan v16, 4.1): {@link AdaptadorFranquiciaSimulada} traduce la regla de la API simulada
 * {@link SimuladorFranquicia} (G3: rechaza sin cupo o al azar el 8 % de las veces) a {@code ResultadoTransaccion}.
 *
 * @trace CU-PAG-002 DA-PAG-002
 */
class AdaptadorFranquiciaSimuladaTest {
    private final TarjetaCredito tarjeta = new TarjetaCredito(1L, "4111111111111111", "ANA", 12, 2029,
            RepositoriosEnMemoria.conCatalogos().franquicias.getFirst(), true, new BigDecimal("1000"));

    @Test
    void cuPag002_fp_conCupoYSorteoFavorableApruebaConCodigo() {
        ResultadoTransaccion r = franquicia(0.5).autorizarCargo(tarjeta, new BigDecimal("1000"), "x");

        assertTrue(r.aprobado());
        assertEquals("AUT-500000", r.codigoAutorizacion());
    }

    @Test
    void cuPag002_fa1_sinCupoSeRechaza() {
        assertFalse(franquicia(0.5).autorizarCargo(tarjeta, new BigDecimal("1001"), "x").aprobado());
    }

    @Test
    void cuPag002_fa1_elSorteoDesfavorableRechaza() {
        assertFalse(franquicia(0.05).autorizarCargo(tarjeta, BigDecimal.ONE, "x").aprobado());
    }

    @Test
    void cuAcc005_fp_laFranquiciaAceptaLaTarjeta() {
        assertTrue(franquicia(0.5).validarTarjeta(tarjeta));
    }

    @Test
    void elAdaptadoRespondeConCodigosDeLaRed() {
        SimuladorFranquicia api = new SimuladorFranquicia(() -> 0.5);
        assertEquals("00|AUT-500000", api.procesar("4111111111111111", 100_000, 100_000));
        assertEquals("51|", api.procesar("4111111111111111", 100_001, 100_000));
        assertEquals("05|", new SimuladorFranquicia(() -> 0.05).procesar("4111111111111111", 1, 100_000));
    }

    private static AdaptadorFranquiciaSimulada franquicia(double sorteo) {
        return new AdaptadorFranquiciaSimulada(new SimuladorFranquicia(() -> sorteo));
    }
}
