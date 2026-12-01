package edu.udistrital.ChibchaWeb.unit.domain;

import edu.udistrital.ChibchaWeb.dobles.RepositoriosEnMemoria;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Cargo;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Cliente;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Empleado;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.EstadoCargo;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TarjetaCredito;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Reglas de {@link Cargo} (modelo v15: validarMonto, aprobar, rechazar, estaAprobado) y el cupo simulado de
 * {@link TarjetaCredito} (G3).
 *
 * @trace dominio:Cargo dominio:TarjetaCredito CU-PAG-002
 */
class CargoTest {
    private static final LocalDateTime AHORA = LocalDateTime.of(2026, 12, 1, 9, 0);
    private final RepositoriosEnMemoria repositorios = RepositoriosEnMemoria.conCatalogos();
    private final Cliente cliente = repositorios.registrarCliente(10L, "CC", "1012345678", "ana@correo.co", "anap");
    private final Empleado cobrador = repositorios.registrarEmpleado(20L, "1022334455", "e@chibchaweb.co", "emp", "E-1");

    private Cargo cargo(String monto) {
        TarjetaCredito tarjeta = cliente.obtenerTarjetaPredeterminada().orElseThrow();
        return new Cargo(null, AHORA, new BigDecimal(monto), "Hosting anual", cliente, tarjeta, cobrador);
    }

    @Test
    void unCargoNuevoQuedaPendiente() {
        assertEquals(EstadoCargo.PENDIENTE, cargo("1000").estado());
    }

    @Test
    void validarMonto_exigeMayorQueCero() {
        assertTrue(cargo("1").validarMonto());
        assertFalse(cargo("0").validarMonto());
        assertFalse(cargo("-5").validarMonto());
    }

    @Test
    void aprobar_guardaElCodigoDeAutorizacion() {
        Cargo c = cargo("1000");
        c.aprobar("AUT-123456");

        assertTrue(c.estaAprobado());
        assertEquals("AUT-123456", c.codigoAutorizacion().orElseThrow());
    }

    @Test
    void rechazar_noDejaCodigo() {
        Cargo c = cargo("1000");
        c.rechazar();

        assertEquals(EstadoCargo.RECHAZADO, c.estado());
        assertFalse(c.estaAprobado());
        assertTrue(c.codigoAutorizacion().isEmpty());
    }

    @Test
    void cupoDisponible_unaTarjetaNuevaTieneElCupoSimuladoYSeDescuenta() {
        TarjetaCredito t = cliente.obtenerTarjetaPredeterminada().orElseThrow();
        assertEquals(TarjetaCredito.CUPO_SIMULADO, t.cupoDisponible());
        assertTrue(t.verificarSaldo(TarjetaCredito.CUPO_SIMULADO));
        assertFalse(t.verificarSaldo(TarjetaCredito.CUPO_SIMULADO.add(BigDecimal.ONE)));

        t.descontarCupo(new BigDecimal("1000000"));

        assertEquals(TarjetaCredito.CUPO_SIMULADO.subtract(new BigDecimal("1000000")), t.cupoDisponible());
    }
}
