package edu.udistrital.ChibchaWeb.unit.domain;

import edu.udistrital.ChibchaWeb.dobles.RepositoriosEnMemoria;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.CategoriaDistribuidor;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.FranquiciaTarjeta;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TarjetaCredito;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TipoIdentificacion;
import edu.udistrital.ChibchaWeb.modelo.dominio.valueobjects.Direccion;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Validaciones atómicas de la tarjeta y reglas de los catálogos que usa ACC-005.
 *
 * @trace dominio:TarjetaCredito dominio:FranquiciaTarjeta dominio:TipoIdentificacion dominio:Direccion CU-ACC-005
 */
class TarjetaCreditoTest {
    private static final RepositoriosEnMemoria R = RepositoriosEnMemoria.conCatalogos();
    private static final FranquiciaTarjeta VISA = R.franquicias.get(0);

    private static TarjetaCredito visa(String numero, int mes, int anio) {
        return new TarjetaCredito(null, numero, "TITULAR", mes, anio, VISA);
    }

    @Test
    void verificaLongitudPrefijoYDigitoDeControl() {
        TarjetaCredito valida = visa("4111 1111 1111 1111", 12, 2030);
        assertTrue(valida.numeroSoloDigitos());
        assertTrue(valida.verificarNumeroDigitos());
        assertTrue(valida.verificarFranquicia());
        assertTrue(valida.verificarDigitoControl());
        assertFalse(visa("4111111111111112", 12, 2030).verificarDigitoControl());
        assertFalse(visa("5111111111111118", 12, 2030).verificarFranquicia());
        assertFalse(visa("41111111111", 12, 2030).verificarNumeroDigitos());
        assertFalse(visa("4111-abcd", 12, 2030).numeroSoloDigitos());
    }

    @Test
    void vigenteHastaElUltimoDiaDelMesDeVencimiento() {
        LocalDate hoy = LocalDate.of(2026, 11, 30);
        assertTrue(visa("4111111111111111", 11, 2026).verificarVigencia(hoy));
        assertFalse(visa("4111111111111111", 10, 2026).verificarVigencia(hoy));
        assertFalse(visa("4111111111111111", 13, 2026).verificarVigencia(hoy));
    }

    @Test
    void codigoDeSeguridadSegunLaFranquiciaYNumeroEnmascarado() {
        TarjetaCredito t = visa("4111111111111111", 12, 2030);
        assertTrue(t.verificarCodigoSeguridad("123"));
        assertFalse(t.verificarCodigoSeguridad("12"));
        assertFalse(t.verificarCodigoSeguridad("12a"));
        assertEquals("************1111", t.obtenerNumeroEnmascarado());
    }

    @Test
    void tipoIdentificacionAplicaLongitudYPatron() {
        TipoIdentificacion nit = R.tipos.get(1);
        assertTrue(nit.validarFormato("900123456-7"));
        assertFalse(nit.validarFormato("90012"));
        assertEquals("NIT (9 a 11 caracteres)", nit.describirFormato());
    }

    @Test
    void direccionCompletaConLineaYCiudad() {
        assertTrue(new Direccion("Calle 1", "Bogotá", null, null, null).estaCompleta());
        assertFalse(new Direccion("Calle 1", " ", null, null, null).estaCompleta());
    }

    @Test
    void alReconstituirSeConservaLaTarjetaPredeterminadaGuardada() {
        var cliente = new edu.udistrital.ChibchaWeb.modelo.dominio.entities.Cliente(1L, R.tipos.get(0), "1012345678", "Ana",
                "ana@correo.co", "3001234567", null, null);
        cliente.restaurarTarjeta(new TarjetaCredito(10L, "4111111111111111", "ANA", 12, 2030, VISA, false));
        cliente.restaurarTarjeta(new TarjetaCredito(11L, "4012888888881881", "ANA", 12, 2030, VISA, true));
        assertEquals(11L, cliente.obtenerTarjetaPredeterminada().orElseThrow().id().orElseThrow());
    }

    @Test
    void laCategoriaInicialEsLaDeMenorUmbral() {
        assertEquals("BASICO", CategoriaDistribuidor.inicial(R.categorias).orElseThrow().codigo());
    }
}
