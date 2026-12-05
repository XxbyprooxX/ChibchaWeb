package edu.udistrital.ChibchaWeb.acceptance;

import edu.udistrital.ChibchaWeb.dobles.PasarelaPagoFalsa;
import edu.udistrital.ChibchaWeb.dobles.RelojFijo;
import edu.udistrital.ChibchaWeb.dobles.RepositoriosEnMemoria;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Cargo;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Cliente;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.EstadoCargo;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.EstadoCuenta;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TarjetaCredito;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoCargo;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoCargo.Codigo;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.CargarPagoATarjetaDeCredito;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.CargarPagoATarjetaDeCredito.Solicitud;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ServicioCargarPago;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ServicioValidarDatos;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ValidarDatos;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Pruebas de aceptación de CU-PAG-002 Cargar Pago a Tarjeta de Crédito: ramas de DA-PAG-002 («¿Pago aprobado?» y el
 * evento de base de datos) con la franquicia simulada (G1–G3).
 *
 * @trace CU-PAG-002 DA-PAG-002
 */
class CuPag002CargarPagoATarjetaTest {
    private static final LocalDateTime AHORA = LocalDateTime.of(2026, 12, 1, 9, 0);
    private RepositoriosEnMemoria repositorios;
    private PasarelaPagoFalsa pasarela;
    private CargarPagoATarjetaDeCredito cargar;
    private Cliente ana;

    @BeforeEach
    void preparar() {
        repositorios = RepositoriosEnMemoria.conCatalogos();
        repositorios.registrarCuenta(10L, "anap", "Chibcha2026*", "CLIENTE", EstadoCuenta.ACTIVA);
        ana = repositorios.registrarCliente(10L, "CC", "1012345678", "ana@correo.co", "anap");
        repositorios.registrarCuenta(20L, "admin", "Chibcha2026*", "ADMIN", EstadoCuenta.ACTIVA);
        repositorios.registrarEmpleado(20L, "1022334455", "admin@chibchaweb.co", "admin", "EMP-001");
        repositorios.registrarCuenta(30L, "redes", "Chibcha2026*", "DISTRIBUIDOR", EstadoCuenta.ACTIVA);
        repositorios.registrarDistribuidor(30L, "900123456-7", "redes@correo.co", "redes", "DIS-001")
                .agregarTarjeta(new TarjetaCredito(30L, "5105105105105100", "REDES SAS", 11, 2030,
                        repositorios.franquicias.get(1)));
        pasarela = new PasarelaPagoFalsa();
        RelojFijo reloj = new RelojFijo(AHORA);
        cargar = new ServicioCargarPago(repositorios.usuarios(), repositorios.personas(), repositorios.cargos(),
                new ServicioValidarDatos(repositorios.catalogos(), repositorios.personas(), repositorios.usuarios(),
                        pasarela, reloj), pasarela, reloj);
    }

    private static Solicitud cobro(String pagador, String monto) {
        return new Solicitud(pagador, "admin", "", "Hosting anual", new BigDecimal(monto));
    }

    @Test
    void cuPag002_fp_listaClientesYDistribuidores() {
        List<String> pagadores = cargar.listarPagadores().nombresUsuario();

        assertEquals(List.of("anap", "redes"), pagadores);
    }

    @Test
    void cuPag002_fp_pagoAprobadoQuedaRegistradoYDescuentaElCupo() {
        ResultadoCargo r = cargar.cargarPago(cobro("anap", "450000"));

        assertEquals(Codigo.PAGO_APROBADO, r.codigo());
        assertEquals(PasarelaPagoFalsa.CODIGO, r.codigoAutorizacion());
        Cargo cargo = repositorios.cargosGuardados().getFirst();
        assertEquals(EstadoCargo.APROBADO, cargo.estado());
        assertSame(ana, cargo.pagador());
        assertEquals("admin", cargo.cobrador().cuenta().nombreUsuario());
        assertEquals(AHORA, cargo.fecha());
        TarjetaCredito tarjeta = ana.obtenerTarjetaPredeterminada().orElseThrow();
        assertEquals(TarjetaCredito.CUPO_SIMULADO.subtract(new BigDecimal("450000")), tarjeta.cupoDisponible());
    }

    @Test
    void cuPag002_fp_unDistribuidorTambienEsPagador() {
        assertEquals(Codigo.PAGO_APROBADO, cargar.cargarPago(cobro("redes", "150000")).codigo());
    }

    @Test
    void cuPag002_fp_seCobraALaTarjetaEscogidaEnLaPantalla() {
        ResultadoCargo r = cargar.cargarPago(new Solicitud("anap", "admin", "4111 1111 1111 1111", "Dominio",
                new BigDecimal("1000")));

        assertEquals("4111111111111111", r.numeroTarjeta());
    }

    @Test
    void cuPag002_fa1_pagoRechazadoPorLaFranquiciaQuedaRegistradoSinCodigo() {
        pasarela.rechazarCargos();

        ResultadoCargo r = cargar.cargarPago(cobro("anap", "450000"));

        assertEquals(Codigo.PAGO_RECHAZADO, r.codigo());
        Cargo cargo = repositorios.cargosGuardados().getFirst();
        assertEquals(EstadoCargo.RECHAZADO, cargo.estado());
        assertTrue(cargo.codigoAutorizacion().isEmpty());
        assertEquals(TarjetaCredito.CUPO_SIMULADO, ana.obtenerTarjetaPredeterminada().orElseThrow().cupoDisponible());
    }

    @Test
    void cuPag002_fe1_tarjetaQueLaFranquiciaNoValidaNoSeCobra() {
        pasarela.rechazar();

        ResultadoCargo r = cargar.cargarPago(cobro("anap", "1000"));

        assertEquals(Codigo.DATOS_NO_VALIDOS, r.codigo());
        assertEquals(0, pasarela.cargosEnviados());
    }

    @Test
    void cuPag002_fe1_montoNoValidoNoSeEnviaALaFranquicia() {
        ResultadoCargo r = cargar.cargarPago(cobro("anap", "0"));

        assertEquals(Codigo.DATOS_NO_VALIDOS, r.codigo());
        assertEquals(0, pasarela.cargosEnviados());
        assertTrue(repositorios.cargosGuardados().isEmpty());
    }

    @Test
    void cuPag002_fe1_motivoObligatorio() {
        ResultadoCargo r = cargar.cargarPago(new Solicitud("anap", "admin", "", "  ", new BigDecimal("1000")));

        assertEquals(Codigo.DATOS_NO_VALIDOS, r.codigo());
        assertEquals(0, pasarela.cargosEnviados());
    }

    @Test
    void cuPag002_fe1_tarjetaQueNoEsDelPagador() {
        ResultadoCargo r = cargar.cargarPago(new Solicitud("anap", "admin", "5105105105105100", "Hosting",
                new BigDecimal("1000")));

        assertEquals(Codigo.DATOS_NO_VALIDOS, r.codigo());
        assertEquals(0, pasarela.cargosEnviados());
    }

    @Test
    void cuPag002_fe1_unEmpleadoNoEsPagador() {
        assertEquals(Codigo.DATOS_NO_VALIDOS, cargar.cargarPago(cobro("admin", "1000")).codigo());
    }

    @Test
    void cuPag002_fe2_errorAlConectarALaBaseDeDatos() {
        repositorios.simularFallaDeConexion();

        assertEquals(Codigo.ERROR_CONEXION_BD, cargar.cargarPago(cobro("anap", "1000")).codigo());
    }

    @Test
    void cuPag002_fe2_elListadoInformaElErrorDeBaseDeDatos() {
        repositorios.simularFallaDeConexion();

        assertTrue(cargar.listarPagadores().errorConexionBd());
    }

    @Test
    void cuPag002_fe2_siFallaAlGuardarElCargoNoSeInforma() {
        repositorios.simularFallaAlGuardar();

        assertEquals(Codigo.ERROR_CONEXION_BD, cargar.cargarPago(cobro("anap", "1000")).codigo());
        assertTrue(repositorios.cargosGuardados().isEmpty());
    }
}
