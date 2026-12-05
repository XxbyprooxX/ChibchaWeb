package edu.udistrital.ChibchaWeb.acceptance;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.EstadoTicket;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Ticket;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.DatosTicket;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoTicket;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoTicket.Codigo;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.GenerarTicket;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ServicioGenerarTicket;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Pruebas de aceptación de CU-TCK-002 Generar Ticket (DA-TCK-002), con las reglas de la GUI presentada (K4).
 *
 * @trace CU-TCK-002 DA-TCK-002
 */
class CuTck002GenerarTicketTest {
    private final SoporteDePrueba s = new SoporteDePrueba();

    @Test
    void cuTck002_fp_elTicketQuedaRegistradoPendienteEnElNivelUno() {
        ResultadoTicket r = s.generar().generarTicket("anap", SoporteDePrueba.datos());

        assertEquals(Codigo.TICKET_GUARDADO, r.codigo());
        Ticket t = s.repositorios.ticketsGuardados().getFirst();
        assertEquals(EstadoTicket.PENDIENTE, t.estado().codigo());
        assertEquals(1, t.nivelActual().numero());
        assertEquals("anap", t.reportante().cuenta().nombreUsuario());
        assertEquals("ana.co", t.sitioWeb().orElseThrow().nombre());
        assertEquals(SoporteDePrueba.AHORA, t.fechaCreacion());
        assertEquals(t.id().orElseThrow(), r.ticketGuardado().orElseThrow().id());
    }

    @Test
    void cuTck002_fe1_datosObligatoriosIncompletos() {
        ResultadoTicket r = s.generar().generarTicket("anap",
                new DatosTicket("ana.co", " ", "a", "b", SoporteDePrueba.AHORA));

        assertEquals(Codigo.DATOS_NO_VALIDOS, r.codigo());
        assertTrue(s.repositorios.ticketsGuardados().isEmpty());
    }

    @Test
    void cuTck002_fe1_fechaDelIncidenteFutura() {
        ResultadoTicket r = s.generar().generarTicket("anap",
                new DatosTicket("ana.co", "a", "b", "c", SoporteDePrueba.AHORA.plusDays(1)));

        assertEquals("La fecha y hora del incidente no puede ser futura.", r.mensaje());
    }

    @Test
    void cuTck002_fe1_sinSitioDelCliente() {
        ResultadoTicket r = s.generar().generarTicket("anap",
                new DatosTicket("otro.co", "a", "b", "c", SoporteDePrueba.AHORA));

        assertEquals("Seleccione el sitio web afectado.", r.mensaje());
    }

    @Test
    void cuTck002_fe1_soloUnClienteGeneraTickets() {
        assertEquals(Codigo.DATOS_NO_VALIDOS, s.generar().generarTicket("soporte", SoporteDePrueba.datos()).codigo());
    }

    @Test
    void cuTck002_fe2_errorAlConectarALaBaseDeDatos() {
        s.repositorios.simularFallaDeConexion();

        assertEquals(Codigo.ERROR_CONEXION_BD, s.generar().generarTicket("anap", SoporteDePrueba.datos()).codigo());
    }

    @Test
    void cuTck002_fe2_sinElNivel1EnElCatalogoSaleComoErrorDeDatosSinExcepcion() {
        GenerarTicket sinNivel1 = new ServicioGenerarTicket(s.repositorios.usuarios(), s.repositorios.personas(),
                numero -> java.util.Optional.empty(), s.repositorios.tickets(), s.reloj);

        ResultadoTicket r = sinNivel1.generarTicket("anap", SoporteDePrueba.datos());

        assertEquals(Codigo.ERROR_CONEXION_BD, r.codigo());
        assertEquals("Falta el nivel de soporte 1 en el catálogo.", r.mensaje());
    }
}
