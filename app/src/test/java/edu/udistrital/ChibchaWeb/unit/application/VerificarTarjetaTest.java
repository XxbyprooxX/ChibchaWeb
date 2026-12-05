package edu.udistrital.ChibchaWeb.unit.application;

import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CodigoResultadoValidacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoValidacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ServicioValidarDatos;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ValidarDatos;
import edu.udistrital.ChibchaWeb.dobles.PasarelaPagoFalsa;
import edu.udistrital.ChibchaWeb.dobles.RelojFijo;
import edu.udistrital.ChibchaWeb.dobles.RepositoriosEnMemoria;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TarjetaCredito;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Orden de las verificaciones de la tarjeta ({@code ValidarDatos.verificarTarjeta}) y consulta a la franquicia solo al
 * final.
 *
 * @trace CU-ACC-005/FE-3 DA-ACC-005
 */
class VerificarTarjetaTest {
    private final RepositoriosEnMemoria r = RepositoriosEnMemoria.conCatalogos();
    private final PasarelaPagoFalsa pasarela = new PasarelaPagoFalsa();
    private final ValidarDatos verificar = new ServicioValidarDatos(r.catalogos(), r.personas(), r.usuarios(), pasarela,
            new RelojFijo(LocalDate.of(2026, 11, 30)));

    private TarjetaCredito tarjeta(String numero, String titular, int mes, int anio) {
        return new TarjetaCredito(null, numero, titular, mes, anio, r.franquicias.get(0));
    }

    @Test
    void unaTarjetaCorrectaSeValidaAnteLaFranquicia() {
        ResultadoValidacion res = verificar.verificarTarjeta(tarjeta("4111111111111111", "ANA", 12, 2030), "123");
        assertTrue(res.valido());
        assertTrue(pasarela.consultada());
    }

    @Test
    void cadaReglaDevuelveSuMensajeYNoConsultaLaFranquicia() {
        assertEquals("La longitud del número no corresponde a VISA.",
                verificar.verificarTarjeta(tarjeta("41111111111", "ANA", 12, 2030), "123").mensaje());
        assertEquals("Ingrese el nombre del titular de la tarjeta.",
                verificar.verificarTarjeta(tarjeta("4111111111111111", " ", 12, 2030), "123").mensaje());
        assertEquals("La tarjeta está vencida.",
                verificar.verificarTarjeta(tarjeta("4111111111111111", "ANA", 1, 2026), "123").mensaje());
        assertEquals("El código de seguridad debe tener 3 dígitos.",
                verificar.verificarTarjeta(tarjeta("4111111111111111", "ANA", 12, 2030), "1234").mensaje());
        assertFalse(pasarela.consultada());
    }

    @Test
    void elRechazoDeLaFranquiciaEsTarjetaNoValida() {
        pasarela.rechazar();
        ResultadoValidacion res = verificar.verificarTarjeta(tarjeta("4111111111111111", "ANA", 12, 2030), null);
        assertEquals(CodigoResultadoValidacion.TARJETA_NO_VALIDA, res.codigo());
    }
}
