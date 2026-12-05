package edu.udistrital.ChibchaWeb.acceptance;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.EstadoTicket;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Ticket;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoTicket.Codigo;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ResolverTicket;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ServicioResolverTicket;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Pruebas de aceptación de CU-TCK-005 Resolver Ticket (DA-TCK-005): «Asignar el ticket al técnico (En atención)» y
 * «Actualizar estado y solución» (Resuelto / No resuelto), con el State del modelo (K1, K2).
 *
 * @trace CU-TCK-005 DA-TCK-005
 */
class CuTck005ResolverTicketTest {
    private final SoporteDePrueba s = new SoporteDePrueba();
    private ResolverTicket resolver;
    private Long id;

    @BeforeEach
    void preparar() {
        id = s.ticketDeAna();
        resolver = new ServicioResolverTicket(s.repositorios.usuarios(), s.repositorios.personas(),
                s.repositorios.tickets(), s.reloj);
    }

    private Ticket ticket() {
        return s.repositorios.tickets().buscarPorId(id).orElseThrow();
    }

    @Test
    void cuTck005_fp_alAtenderQuedaEnAtencionConElTecnico() {
        assertEquals(Codigo.TICKET_GUARDADO, resolver.tomarTicket("soporte", id).codigo());

        assertEquals(EstadoTicket.EN_ATENCION, ticket().estado().codigo());
        assertEquals("soporte", ticket().atendidoPor().orElseThrow().cuenta().nombreUsuario());
    }

    @Test
    void cuTck005_fp_resueltoGuardaLaSolucionYLaFecha() {
        resolver.tomarTicket("soporte", id);

        assertEquals(Codigo.TICKET_GUARDADO, resolver.resolverTicket(id, "Se recreó el buzón", true).codigo());

        assertEquals(EstadoTicket.RESUELTO, ticket().estado().codigo());
        assertEquals("Se recreó el buzón", ticket().solucion().orElseThrow());
        assertEquals(SoporteDePrueba.AHORA, ticket().fechaResolucion().orElseThrow());
    }

    @Test
    void cuTck005_fa1_noResueltoGuardaLoIntentado() {
        resolver.tomarTicket("soporte", id);
        resolver.resolverTicket(id, "Se reinició el servidor", false);

        assertEquals(EstadoTicket.NO_RESUELTO, ticket().estado().codigo());
    }

    @Test
    void cuTck005_fa2_volverAAbrirResolverNoLoTomaDeNuevo() {
        resolver.tomarTicket("soporte", id);

        assertEquals(Codigo.TICKET_GUARDADO, resolver.tomarTicket("soporte", id).codigo());
    }

    @Test
    void cuTck005_fe1_sinSolucionNoSeActualizaYQuedaEnAtencion() {
        resolver.tomarTicket("soporte", id);

        assertEquals(Codigo.DATOS_NO_VALIDOS, resolver.resolverTicket(id, "  ", true).codigo());
        assertEquals(EstadoTicket.EN_ATENCION, ticket().estado().codigo());
    }

    @Test
    void cuTck005_fe1_unTecnicoDeOtroNivelNoLoAtiende() {
        assertEquals(Codigo.OPERACION_NO_PERMITIDA, resolver.tomarTicket("soporte2", id).codigo());
    }

    @Test
    void cuTck005_fe1_sinAtenderNoSeResuelve() {
        assertEquals(Codigo.OPERACION_NO_PERMITIDA, resolver.resolverTicket(id, "ok", true).codigo());
    }

    @Test
    void cuTck005_fe2_errorAlConectarALaBaseDeDatos() {
        s.repositorios.simularFallaDeConexion();

        assertEquals(Codigo.ERROR_CONEXION_BD, resolver.tomarTicket("soporte", id).codigo());
        assertEquals(Codigo.ERROR_CONEXION_BD, resolver.resolverTicket(id, "ok", true).codigo());
    }
}
