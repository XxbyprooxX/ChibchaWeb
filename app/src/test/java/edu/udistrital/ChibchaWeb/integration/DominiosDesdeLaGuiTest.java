package edu.udistrital.ChibchaWeb.integration;

import edu.udistrital.ChibchaWeb.controlador.puertos.PuertoSolicitarRegistroDominio;
import edu.udistrital.ChibchaWeb.controlador.puertos.ServiciosPresentacion;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Cliente;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.EstadoSolicitudDominio;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.SolicitudDominio;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.AlmacenDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.dobles.RegistradorDominiosFalso;
import edu.udistrital.ChibchaWeb.dobles.RelojFijo;
import edu.udistrital.ChibchaWeb.modelo.servicios.integracion.GeneradorXmlSolicitud;
import edu.udistrital.ChibchaWeb.modelo.persistencia.RepositorioPersonasJpa;
import edu.udistrital.ChibchaWeb.modelo.persistencia.RepositorioSolicitudesDominioJpa;
import edu.udistrital.ChibchaWeb.modelo.persistencia.RepositorioUsuariosJpa;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoSolicitudDominio;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ServicioSolicitarRegistroDominio;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.SolicitarRegistroDominio;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionRed;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.Sesion;
import edu.udistrital.ChibchaWeb.modelo.persistencia.entidades.DominioJpa;
import edu.udistrital.ChibchaWeb.modelo.persistencia.entidades.SolicitudDominioJpa;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * DOM-002 por el camino de la aplicación: SolicitarRegistroDominioPanel → PuertoSolicitarRegistroDominio
 * (SolicitarRegistroDominioControlador) → SolicitarRegistroDominio → PostgreSQL, con el registrador simulado (S1) y
 * la copia de la GUI que muestran el diálogo del XML y «Mis solicitudes» (S4, S5).
 *
 * @trace CU-DOM-002 DA-DOM-002
 */
class DominiosDesdeLaGuiTest {
    private static EntityManagerFactory fabrica;
    private static ServiciosPresentacion servicios;

    @BeforeAll
    static void preparar() {
        fabrica = BaseDePruebas.fabrica("pruebas_gui_dom");
        servicios = BaseDePruebas.servicios(fabrica);
    }

    @AfterAll
    static void cerrar() {
        if (fabrica != null) {
            fabrica.close();
        }
    }

    @AfterEach
    void limpiar() {
        Sesion.cerrar();
        System.clearProperty("chibchaweb.simularErrorBD");
        System.clearProperty("chibchaweb.simularErrorRed");
    }

    private static Cliente iniciarComoCliente() throws Exception {
        servicios.iniciarSesion().iniciarSesion("cliente", AlmacenDatos.CLAVE_DEMO.toCharArray());
        return (Cliente) Sesion.persona();
    }

    private static <T> List<T> filas(Class<T> tipo, String jpql) {
        EntityManager em = fabrica.createEntityManager();
        try {
            return em.createQuery(jpql, tipo).getResultList();
        } finally {
            em.close();
        }
    }

    @Test
    void cuDom002_fp_laSolicitudQuedaEnPostgreSQLYEnLaGuiConElMismoResultado() throws Exception {
        Cliente cliente = iniciarComoCliente();
        PuertoSolicitarRegistroDominio puerto = servicios.solicitarRegistroDominio();
        List<String> urls = List.of("www.laurag1.com.co", "www.laurag2.co", "laurag3.com");
        int dominiosAntes = cliente.getDominios().size();
        assertEquals("", puerto.validarSolicitud("1020304050", urls));

        SolicitudDominio s = puerto.solicitarRegistro(cliente, "1020304050", urls);

        assertTrue(s.getContenidoXml().contains("<correo>laura.gomez@correo.co</correo>"), s.getContenidoXml());
        assertTrue(AlmacenDatos.get().solicitudesDominio.contains(s));
        SolicitudDominioJpa fila = filas(SolicitudDominioJpa.class,
                "select s from SolicitudDominioJpa s order by s.id desc").getFirst();
        assertEquals(s.getEstado().name(), fila.estado);
        assertEquals(s.getContenidoXml(), fila.contenidoXml);
        assertEquals(3, fila.opciones.size());
        boolean registrado = s.getEstado() == EstadoSolicitudDominio.REGISTRADA;
        assertEquals(registrado ? dominiosAntes + 1 : dominiosAntes, cliente.getDominios().size());
        assertEquals(registrado, filas(DominioJpa.class, "select d from DominioJpa d").stream()
                .anyMatch(d -> urls.contains(d.url)));
    }

    @Test
    void cuDom002_fp_elDominioRegistradoQuedaEnElClienteYNoSeDuplicaAlGuardarElPerfil() {
        RepositorioUsuariosJpa usuarios = new RepositorioUsuariosJpa(fabrica);
        RepositorioPersonasJpa personas = new RepositorioPersonasJpa(fabrica);
        SolicitarRegistroDominio caso = new ServicioSolicitarRegistroDominio(usuarios, personas,
                new RepositorioSolicitudesDominioJpa(fabrica), new RegistradorDominiosFalso("www.fijo2.co"),
                new GeneradorXmlSolicitud(), new RelojFijo(LocalDateTime.of(2026, 12, 1, 9, 0)));

        ResultadoSolicitudDominio r = caso.solicitarRegistro("jrodriguez", "79865432",
                List.of("www.fijo1.co", "www.fijo2.co", "www.fijo3.co"));

        assertEquals(ResultadoSolicitudDominio.Codigo.DOMINIO_REGISTRADO, r.codigo());
        var cliente = (edu.udistrital.ChibchaWeb.modelo.dominio.entities.Cliente) usuarios.buscarPorNombreUsuario("jrodriguez").flatMap(personas::buscarPorCuenta)
                .orElseThrow();
        assertEquals(List.of("www.fijo2.co"), cliente.dominios().stream().map(d -> d.url()).toList());
        personas.guardar(cliente);
        var otraVez = (edu.udistrital.ChibchaWeb.modelo.dominio.entities.Cliente) usuarios.buscarPorNombreUsuario("jrodriguez").flatMap(personas::buscarPorCuenta)
                .orElseThrow();
        assertEquals(1, otraVez.dominios().size());
    }

    @Test
    void cuDom002_fe1_unaCuentaQueNoEsClienteEnPostgreSQLRecibeUnMensaje() throws Exception {
        Cliente cliente = iniciarComoCliente();
        Cliente sinCuenta = new Cliente(999_999L);

        ExcepcionNegocio e = assertThrows(ExcepcionNegocio.class, () -> servicios.solicitarRegistroDominio()
                .solicitarRegistro(sinCuenta, "1020304050", List.of("www.n1.co", "www.n2.co", "www.n3.co")));
        assertEquals("Solo un cliente puede solicitar el registro de un dominio.", e.getMessage());
        assertFalse(cliente.getDominios().stream().anyMatch(d -> d.getUrl().equals("www.n1.co")));
    }

    @Test
    void cuDom002_fe1_laPantallaRecibeLosErroresDeValidacion() throws Exception {
        iniciarComoCliente();

        String errores = servicios.solicitarRegistroDominio().validarSolicitud("12AB",
                List.of("www.a.co", "www.a.co", "mal url"));

        assertTrue(errores.contains("La cédula o NIT del propietario no es válida."), errores);
        assertTrue(errores.contains("La URL de la opción 3"), errores);
        assertTrue(errores.contains("deben ser diferentes"), errores);
    }

    @Test
    void cuDom002_fe2_errorDeBaseDeDatosLlegaALaPantalla() throws Exception {
        Cliente cliente = iniciarComoCliente();
        System.setProperty("chibchaweb.simularErrorBD", "true");

        assertThrows(ExcepcionBaseDatos.class, () -> servicios.solicitarRegistroDominio()
                .solicitarRegistro(cliente, "1020304050", List.of("www.bd1.co", "www.bd2.co", "www.bd3.co")));
    }

    @Test
    void cuDom002_fe3_registradorSinRespuestaNoDejaNadaGuardado() throws Exception {
        Cliente cliente = iniciarComoCliente();
        System.setProperty("chibchaweb.simularErrorRed", "true");
        List<String> urls = List.of("www.red1.co", "www.red2.co", "www.red3.co");

        assertThrows(ExcepcionRed.class, () -> servicios.solicitarRegistroDominio()
                .solicitarRegistro(cliente, "1020304050", urls));
        assertFalse(filas(SolicitudDominioJpa.class, "select s from SolicitudDominioJpa s").stream()
                .anyMatch(s -> s.contenidoXml != null && s.contenidoXml.contains("www.red1.co")));
    }
}
