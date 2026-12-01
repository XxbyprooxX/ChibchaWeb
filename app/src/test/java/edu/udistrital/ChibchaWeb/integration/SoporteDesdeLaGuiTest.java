package edu.udistrital.ChibchaWeb.integration;

import edu.udistrital.ChibchaWeb.controlador.puertos.ServiciosPresentacion;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Cliente;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.EstadoTicket;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Ticket;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.AlmacenDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ServicioSoporte.FiltroTickets;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.Sesion;
import edu.udistrital.ChibchaWeb.modelo.persistencia.entidades.TicketJpa;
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
 * TCK-002…005 por el camino de la aplicación: pantallas de soporte → SoporteControlador → casos de uso (State del
 * Ticket) → PostgreSQL, con la lista de la GUI reconstruida desde PostgreSQL (K6).
 *
 * @trace CU-TCK-002 CU-TCK-003 CU-TCK-004 CU-TCK-005
 */
class SoporteDesdeLaGuiTest {
    private static EntityManagerFactory fabrica;
    private static ServiciosPresentacion servicios;

    @BeforeAll
    static void preparar() {
        fabrica = BaseDePruebas.fabrica("pruebas_gui_tck");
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
    }

    private static void iniciar(String usuario) throws Exception {
        servicios.iniciarSesion().iniciarSesion(usuario, AlmacenDatos.CLAVE_DEMO.toCharArray());
    }

    private static TicketJpa fila(long id) {
        try (EntityManager em = fabrica.createEntityManager()) {
            return em.find(TicketJpa.class, id);
        }
    }

    private static Ticket nuevoTicketDeLaura(String titulo) throws Exception {
        iniciar("cliente");
        Cliente laura = (Cliente) Sesion.persona();
        Ticket t = servicios.generarTicket().generarTicket(laura, laura.getSitiosWeb().getFirst(), titulo,
                "1. Entré al sitio", "Error 500", LocalDateTime.now().minusHours(1));
        Sesion.cerrar();
        return t;
    }

    @Test
    void cuTck002_fp_losTicketsDeLaGuiPresentadaEstanEnPostgreSQL() throws Exception {
        iniciar("soporte");

        List<Ticket> todos = servicios.consultarTickets().buscar(new FiltroTickets());

        assertTrue(todos.stream().anyMatch(t -> t.getTitulo().equals("Certificado SSL vencido")
                && t.getNivelActual().getNumero() == 2), todos.toString());
        assertTrue(todos.stream().anyMatch(t -> t.getEstado() == EstadoTicket.RESUELTO));
        assertEquals(todos.size(), AlmacenDatos.get().tickets.size());
        // DetalleTicket usa getSolucion().isBlank(): un ticket sin solución trae "", no null.
        assertTrue(todos.stream().allMatch(t -> t.getSolucion() != null));
    }

    @Test
    void cuTck002_fp_elTicketGeneradoQuedaEnPostgreSQLYEnLaGui() throws Exception {
        Ticket t = nuevoTicketDeLaura("Ticket GUI 1");

        TicketJpa fila = fila(t.getId());
        assertEquals("Ticket GUI 1", fila.titulo);
        assertEquals("PENDIENTE", fila.estado);
        assertTrue(AlmacenDatos.get().tickets.contains(t));
    }

    @Test
    void cuTck002_fe1_datosIncompletosLleganALaPantalla() throws Exception {
        iniciar("cliente");
        Cliente laura = (Cliente) Sesion.persona();

        assertThrows(ExcepcionNegocio.class, () -> servicios.generarTicket().generarTicket(laura,
                laura.getSitiosWeb().getFirst(), " ", "a", "b", LocalDateTime.now()));
    }

    @Test
    void cuTck003_fa2_elClienteSoloVeSusTickets() throws Exception {
        nuevoTicketDeLaura("Ticket GUI 2");
        iniciar("cliente");

        List<Ticket> suyos = servicios.consultarTickets().buscar(new FiltroTickets());

        assertFalse(suyos.isEmpty());
        assertTrue(suyos.stream().allMatch(t -> t.getReportante() == Sesion.persona()));
    }

    @Test
    void cuTck004_y_cuTck005_escalarYResolverPorElTecnicoDelNivel() throws Exception {
        Ticket t = nuevoTicketDeLaura("Ticket GUI 3");
        iniciar("soporte");
        servicios.escalarTicket().escalar(t, AlmacenDatos.get().nivel(2));
        assertEquals(2, fila(t.getId()).nivelActual.numero);

        // K2: el técnico de nivel 1 ya no puede atenderlo.
        assertThrows(ExcepcionNegocio.class,
                () -> servicios.resolverTicket().resolver(t, "Se revisó", EstadoTicket.RESUELTO));
        Sesion.cerrar();

        iniciar("soporte2");
        servicios.resolverTicket().resolver(t, "Se renovó el certificado", EstadoTicket.RESUELTO);

        assertEquals(EstadoTicket.RESUELTO, t.getEstado());
        TicketJpa fila = fila(t.getId());
        assertEquals("RESUELTO", fila.estado);
        assertEquals("Se renovó el certificado", fila.solucion);
        assertEquals("soporte2", fila.atendidoPor.cuenta.nombreUsuario);
    }

    @Test
    void cuTck005_fe1_sinElegirEstadoNoSeResuelve() throws Exception {
        Ticket t = nuevoTicketDeLaura("Ticket GUI 4");
        iniciar("soporte");

        assertThrows(ExcepcionNegocio.class,
                () -> servicios.resolverTicket().resolver(t, "x", EstadoTicket.PENDIENTE));
        assertEquals("PENDIENTE", fila(t.getId()).estado);
    }

    @Test
    void cuTck003_fe1_errorDeBaseDeDatosLlegaALaPantalla() throws Exception {
        iniciar("soporte");
        System.setProperty("chibchaweb.simularErrorBD", "true");

        assertThrows(ExcepcionBaseDatos.class, () -> servicios.consultarTickets().buscar(new FiltroTickets()));
    }
}
