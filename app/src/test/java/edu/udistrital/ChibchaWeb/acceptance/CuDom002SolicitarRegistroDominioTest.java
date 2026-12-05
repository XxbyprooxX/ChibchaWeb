package edu.udistrital.ChibchaWeb.acceptance;

import edu.udistrital.ChibchaWeb.dobles.RegistradorDominiosFalso;
import edu.udistrital.ChibchaWeb.dobles.RelojFijo;
import edu.udistrital.ChibchaWeb.dobles.RepositoriosEnMemoria;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Cliente;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Dominio;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.EstadoCuenta;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.EstadoSolicitudDominio;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.SolicitudDominio;
import edu.udistrital.ChibchaWeb.modelo.servicios.integracion.GeneradorXmlSolicitud;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoSolicitudDominio;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoSolicitudDominio.Codigo;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ServicioSolicitarRegistroDominio;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.SolicitarRegistroDominio;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Pruebas de aceptación de CU-DOM-002 Solicitar Registro de Dominio: ramas de DA-DOM-002 («¿Datos válidos?», envío
 * del XML y evento «El registrador registra el dominio») con el registrador externo simulado (S1, S3).
 *
 * @trace CU-DOM-002 DA-DOM-002
 */
class CuDom002SolicitarRegistroDominioTest {
    private static final LocalDateTime AHORA = LocalDateTime.of(2026, 11, 30, 10, 0);
    private RepositoriosEnMemoria repositorios;

    @BeforeEach
    void preparar() {
        repositorios = RepositoriosEnMemoria.conCatalogos();
        repositorios.registrarCuenta(10L, "anap", "Chibcha2026*", "CLIENTE", EstadoCuenta.ACTIVA);
        repositorios.registrarCliente(10L, "CC", "1012345678", "ana@correo.co", "anap");
        repositorios.registrarCuenta(20L, "soporte1", "Chibcha2026*", "EMPLEADO", EstadoCuenta.ACTIVA);
        repositorios.registrarEmpleado(20L, "1022334455", "soporte@chibchaweb.co", "soporte1", "EMP-001");
    }

    private SolicitarRegistroDominio caso(RegistradorDominiosFalso registrador) {
        return new ServicioSolicitarRegistroDominio(repositorios.usuarios(), repositorios.personas(),
                repositorios.solicitudesDominio(), registrador, new GeneradorXmlSolicitud(), new RelojFijo(AHORA));
    }

    private Cliente ana() {
        return (Cliente) repositorios.personasGuardadas().stream()
                .filter(p -> p.cuenta().nombreUsuario().equals("anap")).findFirst().orElseThrow();
    }

    private static List<String> opciones() {
        return List.of("www.misitio.com.co", "www.misitio.co", "misitio.com");
    }

    @Test
    void cuDom002_fp_elRegistradorRegistraLaPrimeraOpcionDisponibleYQuedaEnElCliente() {
        RegistradorDominiosFalso registrador = new RegistradorDominiosFalso("www.misitio.com.co", "misitio.com");

        ResultadoSolicitudDominio r = caso(registrador).solicitarRegistro("anap", "1012345678", opciones());

        assertEquals(Codigo.DOMINIO_REGISTRADO, r.codigo());
        assertEquals("www.misitio.com.co", r.urlRegistrada());
        assertEquals(List.of(true, false, true), r.opcionesValidas());
        Dominio dominio = ana().dominios().getFirst();
        assertEquals("www.misitio.com.co", dominio.url());
        assertEquals(LocalDate.of(2026, 11, 30), dominio.fechaRegistro());
        assertEquals(LocalDate.of(2027, 11, 30), dominio.fechaVencimiento().orElseThrow());
        SolicitudDominio guardada = repositorios.solicitudesDominioGuardadas().getFirst();
        assertEquals(EstadoSolicitudDominio.REGISTRADA, guardada.estado());
        assertEquals(registrador.enviados().getFirst(), guardada.contenidoXml().orElseThrow());
    }

    @Test
    void cuDom002_fp_siLaPrimeraNoEstaDisponibleSeRegistraLaSiguientePorPrioridad() {
        ResultadoSolicitudDominio r = caso(new RegistradorDominiosFalso("www.misitio.co", "misitio.com"))
                .solicitarRegistro("anap", "1012345678", opciones());

        assertEquals("www.misitio.co", r.urlRegistrada());
        assertEquals(1, ana().dominios().size());
    }

    @Test
    void cuDom002_fp_elXmlEnviadoLlevaPropietarioYOpcionesConSuPrioridad() {
        RegistradorDominiosFalso registrador = new RegistradorDominiosFalso();

        caso(registrador).solicitarRegistro("anap", "900123456-7", opciones());

        String xml = registrador.enviados().getFirst();
        assertTrue(xml.contains("<identificacion>900123456-7</identificacion>"), xml);
        assertTrue(xml.contains("<correo>ana@correo.co</correo>"), xml);
        assertTrue(xml.contains("<opcion prioridad=\"2\">www.misitio.co</opcion>"), xml);
    }

    @Test
    void cuDom002_fa1_ningunaOpcionDisponibleLaSolicitudQuedaEnviadaSinDominio() {
        ResultadoSolicitudDominio r = caso(new RegistradorDominiosFalso()).solicitarRegistro("anap", "1012345678", opciones());

        assertEquals(Codigo.SOLICITUD_ENVIADA, r.codigo());
        assertEquals("", r.urlRegistrada());
        assertTrue(ana().dominios().isEmpty());
        assertEquals(EstadoSolicitudDominio.ENVIADA, repositorios.solicitudesDominioGuardadas().getFirst().estado());
    }

    @Test
    void cuDom002_fe1_identificacionNoValidaNoSeEnviaNada() {
        RegistradorDominiosFalso registrador = new RegistradorDominiosFalso("www.misitio.com.co");

        ResultadoSolicitudDominio r = caso(registrador).solicitarRegistro("anap", "12AB", opciones());

        assertEquals(Codigo.DATOS_NO_VALIDOS, r.codigo());
        assertEquals(SolicitudDominio.MENSAJE_IDENTIFICACION, r.mensaje());
        assertTrue(registrador.enviados().isEmpty());
        assertTrue(repositorios.solicitudesDominioGuardadas().isEmpty());
    }

    @Test
    void cuDom002_fe1_urlConFormatoNoValidoIndicaLaOpcion() {
        ResultadoSolicitudDominio r = caso(new RegistradorDominiosFalso())
                .solicitarRegistro("anap", "1012345678", List.of("www.misitio.com.co", "mi sitio"));

        assertEquals(Codigo.DATOS_NO_VALIDOS, r.codigo());
        assertEquals(SolicitudDominio.MENSAJE_URL.formatted(2), r.mensaje());
    }

    @Test
    void cuDom002_fe1_opcionesRepetidasNoSonValidas() {
        ResultadoSolicitudDominio r = caso(new RegistradorDominiosFalso())
                .solicitarRegistro("anap", "1012345678", List.of("www.misitio.co", "WWW.MISITIO.CO"));

        assertEquals(SolicitudDominio.MENSAJE_DISTINTAS, r.mensaje());
    }

    @Test
    void cuDom002_fe1_sinOpcionesOMasDeTresNoEsValido() {
        SolicitarRegistroDominio caso = caso(new RegistradorDominiosFalso());

        assertEquals(SolicitudDominio.MENSAJE_CANTIDAD, caso.solicitarRegistro("anap", "1012345678", List.of()).mensaje());
        assertEquals(SolicitudDominio.MENSAJE_CANTIDAD, caso.solicitarRegistro("anap", "1012345678",
                List.of("a1.co", "a2.co", "a3.co", "a4.co")).mensaje());
    }

    @Test
    void cuDom002_fe1_soloUnClientePuedeSolicitar() {
        ResultadoSolicitudDominio r = caso(new RegistradorDominiosFalso()).solicitarRegistro("soporte1", "1012345678", opciones());

        assertEquals(Codigo.DATOS_NO_VALIDOS, r.codigo());
        assertTrue(repositorios.solicitudesDominioGuardadas().isEmpty());
    }

    @Test
    void cuDom002_fe2_errorAlConectarALaBaseDeDatos() {
        repositorios.simularFallaDeConexion();

        assertEquals(Codigo.ERROR_CONEXION_BD,
                caso(new RegistradorDominiosFalso()).solicitarRegistro("anap", "1012345678", opciones()).codigo());
    }

    @Test
    void cuDom002_fe2_siFallaAlGuardarNoQuedaElDominio() {
        repositorios.simularFallaAlGuardar();

        ResultadoSolicitudDominio r = caso(new RegistradorDominiosFalso("www.misitio.com.co"))
                .solicitarRegistro("anap", "1012345678", opciones());

        assertEquals(Codigo.ERROR_CONEXION_BD, r.codigo());
        assertTrue(repositorios.solicitudesDominioGuardadas().isEmpty());
        assertTrue(ana().dominios().isEmpty());
    }

    @Test
    void cuDom002_fe3_elRegistradorNoRespondeYNoSeGuardaNada() {
        RegistradorDominiosFalso registrador = new RegistradorDominiosFalso("www.misitio.com.co");
        registrador.simularCaida();

        ResultadoSolicitudDominio r = caso(registrador).solicitarRegistro("anap", "1012345678", opciones());

        assertEquals(Codigo.ERROR_RED, r.codigo());
        assertEquals("El registrador externo no responde.", r.mensaje());
        assertTrue(ana().dominios().isEmpty());
        assertTrue(repositorios.solicitudesDominioGuardadas().isEmpty());
    }

    @Test
    void cuDom002_validarInformacion_devuelveLosErroresSinTocarLaBaseDeDatos() {
        repositorios.simularFallaDeConexion();
        SolicitarRegistroDominio validar = caso(new RegistradorDominiosFalso());

        assertEquals("", validar.validarSolicitud("1012345678", opciones()));
        assertEquals(SolicitudDominio.MENSAJE_IDENTIFICACION + "\n" + SolicitudDominio.MENSAJE_URL.formatted(1),
                validar.validarSolicitud("x", List.of("no valida")));
    }
}
