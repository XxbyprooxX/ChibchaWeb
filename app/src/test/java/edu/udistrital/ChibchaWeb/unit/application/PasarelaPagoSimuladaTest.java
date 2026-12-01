package edu.udistrital.ChibchaWeb.unit.application;

import edu.udistrital.ChibchaWeb.dobles.RepositoriosEnMemoria;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TarjetaCredito;
import edu.udistrital.ChibchaWeb.modelo.integracion.PasarelaPagoSimulada;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.ResultadoTransaccion;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Regla de la franquicia simulada (G3): rechaza sin cupo o al azar el 8 % de las veces.
 *
 * @trace CU-PAG-002 DA-PAG-002
 */
class PasarelaPagoSimuladaTest {
    private final TarjetaCredito tarjeta = new TarjetaCredito(1L, "4111111111111111", "ANA", 12, 2029,
            RepositoriosEnMemoria.conCatalogos().franquicias.getFirst(), true, new BigDecimal("1000"));

    @Test
    void cuPag002_fp_conCupoYSorteoFavorableApruebaConCodigo() {
        ResultadoTransaccion r = new PasarelaPagoSimulada(() -> 0.5).autorizarCargo(tarjeta, new BigDecimal("1000"), "x");

        assertTrue(r.aprobado());
        assertEquals("AUT-500000", r.codigoAutorizacion());
    }

    @Test
    void cuPag002_fa1_sinCupoSeRechaza() {
        assertFalse(new PasarelaPagoSimulada(() -> 0.5).autorizarCargo(tarjeta, new BigDecimal("1001"), "x").aprobado());
    }

    @Test
    void cuPag002_fa1_elSorteoDesfavorableRechaza() {
        assertFalse(new PasarelaPagoSimulada(() -> 0.05).autorizarCargo(tarjeta, BigDecimal.ONE, "x").aprobado());
    }
}
