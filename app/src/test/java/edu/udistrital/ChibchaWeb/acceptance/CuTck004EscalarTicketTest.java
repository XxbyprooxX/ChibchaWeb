package edu.udistrital.ChibchaWeb.acceptance;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.EstadoTicket;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Ticket;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoTicket;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoTicket.Codigo;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.AtenderTicket;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.EscalarTicket;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ResolverTicket;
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
        escalar = new EscalarTicket(s.repositorios.tickets(), s.repositorios.catalogos().niveles());
    }

    private Ticket ticket() {
        return s.repositorios.tickets().buscarPorId(id).orElseThrow();
    }

    @Test
    void cuTck004_fp_elTicketPasaAlNivelElegidoYSiguePendiente() {
        ResultadoTicket r = escalar.ejecutar(id, 2);

        assertEquals(Codigo.TICKET_GUARDADO, r.codigo());
        assertEquals(2, ticket().nivelActual().numero());
        assertEquals(EstadoTicket.PENDIENTE, ticket().estado().codigo());
    }

    @Test
    void cuTck004_fp_unTicketEnAtencionQuedaPendienteSinTecnico() {
        new AtenderTicket(s.repositorios.usuarios(), s.repositorios.personas(), s.repositorios.tickets())
                .ejecutar("soporte", id);

        escalar.ejecutar(id, 2);

        assertEquals(EstadoTicket.PENDIENTE, ticket().estado().codigo());
        assertTrue(ticket().atendidoPor().isEmpty());
    }

    @Test
    void cuTck004_fe1_alMismoNivelNoSePermite() {
        assertEquals(Codigo.OPERACION_NO_PERMITIDA, escalar.ejecutar(id, 1).codigo());
    }

    @Test
    void cuTck004_fe1_unTicketResueltoNoSeEscala() {
        new AtenderTicket(s.repositorios.usuarios(), s.repositorios.personas(), s.repositorios.tickets())
                .ejecutar("soporte", id);
        new ResolverTicket(s.repositorios.tickets(), s.reloj).ejecutar(id, "ok", true);

        assertEquals(Codigo.OPERACION_NO_PERMITIDA, escalar.ejecutar(id, 2).codigo());
    }

    @Test
    void cuTck004_fe2_errorAlConectarALaBaseDeDatos() {
        s.repositorios.simularFallaDeConexion();

        assertEquals(Codigo.ERROR_CONEXION_BD, escalar.ejecutar(id, 2).codigo());
    }
}
