package edu.udistrital.ChibchaWeb.acceptance;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.EstadoTicket;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Ticket;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoTicket;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoTicket.Codigo;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ResolverTicket;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ServicioResolverTicket;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.EscalarTicket;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ServicioEscalarTicket;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Pruebas de aceptación de CU-TCK-004 Escalar Ticket (DA-TCK-004): «Actualizar nivel de servicio del ticket» con el
 * State del modelo (K3).
 *
 * @trace CU-TCK-004 DA-TCK-004
 */
class CuTck004EscalarTicketTest {
    private final SoporteDePrueba s = new SoporteDePrueba();
    private EscalarTicket escalar;
    private Long id;

    @BeforeEach
    void preparar() {
        id = s.ticketDeAna();
        escalar = new ServicioEscalarTicket(s.repositorios.tickets(), s.repositorios.catalogos().niveles());
    }

    private Ticket ticket() {
        return s.repositorios.tickets().buscarPorId(id).orElseThrow();
    }

    @Test
    void cuTck004_fp_elTicketPasaAlNivelElegidoYSiguePendiente() {
        ResultadoTicket r = escalar.escalarTicket(id, 2);

        assertEquals(Codigo.TICKET_GUARDADO, r.codigo());
        assertEquals(2, ticket().nivelActual().numero());
        assertEquals(EstadoTicket.PENDIENTE, ticket().estado().codigo());
    }

    @Test
    void cuTck004_fp_unTicketEnAtencionQuedaPendienteSinTecnico() {
        resolverTicket().tomarTicket("soporte", id);

        escalar.escalarTicket(id, 2);

        assertEquals(EstadoTicket.PENDIENTE, ticket().estado().codigo());
        assertTrue(ticket().atendidoPor().isEmpty());
    }

    @Test
    void cuTck004_fe1_alMismoNivelNoSePermite() {
        assertEquals(Codigo.OPERACION_NO_PERMITIDA, escalar.escalarTicket(id, 1).codigo());
    }

    @Test
    void cuTck004_fe1_unTicketResueltoNoSeEscala() {
        resolverTicket().tomarTicket("soporte", id);
        resolverTicket().resolverTicket(id, "ok", true);

        assertEquals(Codigo.OPERACION_NO_PERMITIDA, escalar.escalarTicket(id, 2).codigo());
    }

    @Test
    void cuTck004_fe2_errorAlConectarALaBaseDeDatos() {
        s.repositorios.simularFallaDeConexion();

        assertEquals(Codigo.ERROR_CONEXION_BD, escalar.escalarTicket(id, 2).codigo());
    }

    /** TCK-005, para llevar el ticket a En atención o a Resuelto antes de escalar. */
    private ResolverTicket resolverTicket() {
        return new ServicioResolverTicket(s.repositorios.usuarios(), s.repositorios.personas(), s.repositorios.tickets(),
                s.reloj);
    }
}
