package edu.udistrital.ChibchaWeb.acceptance;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.EstadoTicket;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CriterioConsultaTickets;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ListadoTickets;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResumenTicket;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ConsultarTickets;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ServicioConsultarTickets;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Pruebas de aceptación de CU-TCK-003 Consultar Tickets (DA-TCK-003): criterios fecha, estado, ID y nivel;
 * «¿Hay algún elemento en la lista?»; el cliente solo ve los suyos (K4).
 *
 * @trace CU-TCK-003 DA-TCK-003
 */
class CuTck003ConsultarTicketsTest {
    private final SoporteDePrueba s = new SoporteDePrueba();
    private ConsultarTickets consultar;
    private Long idAna;

    @BeforeEach
    void preparar() {
        idAna = s.ticketDeAna();
        s.repositorios.registrarCliente(12L, "CC", "1077777777", "luis@correo.co", "luis");
        consultar = new ServicioConsultarTickets(s.repositorios.usuarios(), s.repositorios.personas(), s.repositorios.tickets());
    }

    private static CriterioConsultaTickets porEstado(String estado) {
        return new CriterioConsultaTickets("", estado, null, null, null);
    }

    @Test
    void cuTck003_fp_elTecnicoVeLosTicketsQueCumplenElCriterio() {
        ListadoTickets r = consultar.consultarTickets("soporte", porEstado(EstadoTicket.PENDIENTE));

        assertEquals(List.of(idAna), r.tickets().stream().map(ResumenTicket::id).toList());
        assertEquals("anap", r.tickets().getFirst().usuarioReportante());
    }

    @Test
    void cuTck003_fp_porIdConElCodigoQueMuestraLaPantalla() {
        ListadoTickets r = consultar.consultarTickets("soporte",
                new CriterioConsultaTickets("TCK-%05d".formatted(idAna), null, null, null, null));

        assertEquals(1, r.tickets().size());
    }

    @Test
    void cuTck003_fp_porNivelYFecha() {
        assertEquals(1, consultar.consultarTickets("soporte", new CriterioConsultaTickets("", null, 1,
                SoporteDePrueba.AHORA.toLocalDate(), SoporteDePrueba.AHORA.toLocalDate())).tickets().size());
        assertTrue(consultar.consultarTickets("soporte", new CriterioConsultaTickets("", null, 2, null, null)).tickets()
                .isEmpty());
    }

    @Test
    void cuTck003_fa1_busquedaSinResultados() {
        assertTrue(consultar.consultarTickets("soporte", porEstado(EstadoTicket.RESUELTO)).tickets().isEmpty());
    }

    @Test
    void cuTck003_fa1_unIdNoValidoNoDevuelveResultados() {
        assertTrue(consultar.consultarTickets("soporte", new CriterioConsultaTickets("abc", null, null, null, null)).tickets()
                .isEmpty());
        assertTrue(consultar.consultarTickets("soporte", new CriterioConsultaTickets("TCK-", null, null, null, null))
                .tickets().isEmpty());
        assertTrue(consultar.consultarTickets("soporte",
                new CriterioConsultaTickets("12345678901234567890123", null, null, null, null)).tickets().isEmpty());
    }

    @Test
    void cuTck003_fa2_unClienteSoloVeSusTickets() {
        assertEquals(1, consultar.consultarTickets("anap", CriterioConsultaTickets.todos()).tickets().size());
        assertTrue(consultar.consultarTickets("otro", CriterioConsultaTickets.todos()).tickets().isEmpty());
    }

    @Test
    void cuTck003_fe1_errorAlConectarALaBaseDeDatos() {
        s.repositorios.simularFallaDeConexion();

        assertTrue(consultar.consultarTickets("soporte", CriterioConsultaTickets.todos()).errorConexionBd());
    }
}
