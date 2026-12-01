package edu.udistrital.ChibchaWeb.unit.domain;

import edu.udistrital.ChibchaWeb.dobles.RepositoriosEnMemoria;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Cliente;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Empleado;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.EstadoTicket;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.NivelSoporte;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Ticket;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.TransicionNoPermitida;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Patrón State del Ticket (modelo v15): Pendiente, En atención, No resuelto y Resuelto, con sus transiciones.
 *
 * @trace dominio:Ticket dominio:EstadoTicket CU-TCK-002 CU-TCK-004 CU-TCK-005
 */
class TicketEstadosTest {
    private static final LocalDateTime AHORA = LocalDateTime.of(2026, 12, 1, 9, 0);
    private final RepositoriosEnMemoria repositorios = RepositoriosEnMemoria.conCatalogos();
    private final Cliente cliente = repositorios.registrarCliente(10L, "CC", "1012345678", "ana@correo.co", "anap");
    private final NivelSoporte nivel1 = repositorios.niveles.get(0);
    private final NivelSoporte nivel2 = repositorios.niveles.get(1);
    private final Empleado tecnico1 = new Empleado(30L, repositorios.tipos.get(0), "1015432198", "Santiago Pérez",
            "s@chibchaweb.co", "3001112233", null, new edu.udistrital.ChibchaWeb.modelo.dominio.entities.Usuario(30L,
            "soporte"), "EMP-030", repositorios.areas.stream().filter(a -> a.esSoporteTecnico()).findFirst().orElseThrow(),
            nivel1);

    private Ticket nuevo() {
        return new Ticket(null, "No carga", "1. Actualicé plugins", "Error 500", AHORA.minusHours(2), AHORA, cliente,
                cliente.sitiosWeb().getFirst(), nivel1);
    }

    @Test
    void alCrearseQuedaPendienteEnElNivelUno() {
        Ticket t = nuevo();

        assertEquals(EstadoTicket.PENDIENTE, t.estado().codigo());
        assertSame(nivel1, t.nivelActual());
        assertTrue(t.permiteModificacion());
        assertTrue(t.validarDatosObligatorios());
    }

    @Test
    void validarDatosObligatorios_exigeTituloDetalleYComportamiento() {
        Ticket t = new Ticket(null, " ", "a", "b", AHORA, AHORA, cliente, null, nivel1);

        assertFalse(t.validarDatosObligatorios());
    }

    @Test
    void fechaIncidenteFuturaNoEsValida() {
        Ticket t = new Ticket(null, "a", "b", "c", AHORA.plusMinutes(1), AHORA, cliente, null, nivel1);

        assertFalse(t.fechaIncidenteValida(AHORA));
        assertTrue(nuevo().fechaIncidenteValida(AHORA));
    }

    @Test
    void pendiente_tomarPasaAEnAtencionConElTecnico() {
        Ticket t = nuevo();
        t.tomar(tecnico1);

        assertEquals(EstadoTicket.EN_ATENCION, t.estado().codigo());
        assertSame(tecnico1, t.atendidoPor().orElseThrow());
    }

    @Test
    void pendiente_unTecnicoDeOtroNivelNoPuedeTomarlo() {
        Ticket t = nuevo();
        t.cambiarNivel(nivel2);

        assertThrows(TransicionNoPermitida.class, () -> t.tomar(tecnico1));
    }

    @Test
    void pendiente_cambiarNivelSiguePendienteYRechazaElMismoNivel() {
        Ticket t = nuevo();
        t.cambiarNivel(nivel2);

        assertEquals(EstadoTicket.PENDIENTE, t.estado().codigo());
        assertSame(nivel2, t.nivelActual());
        assertThrows(TransicionNoPermitida.class, () -> t.cambiarNivel(nivel2));
    }

    @Test
    void pendiente_noPermiteRegistrarSolucion() {
        assertThrows(TransicionNoPermitida.class, () -> nuevo().registrarSolucion("x", AHORA));
        assertThrows(TransicionNoPermitida.class, () -> nuevo().registrarNoResuelto("x", AHORA));
    }

    @Test
    void enAtencion_registrarSolucionPasaAResueltoConFecha() {
        Ticket t = nuevo();
        t.tomar(tecnico1);
        t.registrarSolucion("Se recreó el buzón", AHORA);

        assertEquals(EstadoTicket.RESUELTO, t.estado().codigo());
        assertEquals("Se recreó el buzón", t.solucion().orElseThrow());
        assertEquals(AHORA, t.fechaResolucion().orElseThrow());
        assertFalse(t.permiteModificacion());
    }

    @Test
    void enAtencion_registrarNoResueltoGuardaLoIntentado() {
        Ticket t = nuevo();
        t.tomar(tecnico1);
        t.registrarNoResuelto("Se reinició el servidor", AHORA);

        assertEquals(EstadoTicket.NO_RESUELTO, t.estado().codigo());
        assertEquals("Se reinició el servidor", t.solucion().orElseThrow());
    }

    @Test
    void enAtencion_cambiarNivelVuelveAPendienteYLiberaAlTecnico() {
        Ticket t = nuevo();
        t.tomar(tecnico1);
        t.cambiarNivel(nivel2);

        assertEquals(EstadoTicket.PENDIENTE, t.estado().codigo());
        assertTrue(t.atendidoPor().isEmpty());
    }

    @Test
    void noResuelto_sePuedeVolverATomarOCambiarDeNivel() {
        Ticket t = nuevo();
        t.tomar(tecnico1);
        t.registrarNoResuelto("x", AHORA);
        t.tomar(tecnico1);
        assertEquals(EstadoTicket.EN_ATENCION, t.estado().codigo());

        t.registrarNoResuelto("y", AHORA);
        t.cambiarNivel(nivel2);
        assertEquals(EstadoTicket.PENDIENTE, t.estado().codigo());
    }

    @Test
    void resuelto_noAdmiteMasTransiciones() {
        Ticket t = nuevo();
        t.tomar(tecnico1);
        t.registrarSolucion("ok", AHORA);

        assertThrows(TransicionNoPermitida.class, () -> t.cambiarNivel(nivel2));
        assertThrows(TransicionNoPermitida.class, () -> t.tomar(tecnico1));
    }

    @Test
    void reconstituirDesdeElCodigoGuardado() {
        Ticket t = Ticket.reconstituir(5L, "a", "b", "c", AHORA, AHORA, cliente, null, nivel2, EstadoTicket.NO_RESUELTO,
                null, "intentado", AHORA);

        assertEquals(EstadoTicket.NO_RESUELTO, t.estado().codigo());
        assertSame(t, t.estado().contexto());
    }

    // ---------------------------------------------------------------- Empleado.atiendeNivel (modelo v15)
    @Test
    void atiendeNivel_soloElTecnicoDeSoporteDeEseNivel() {
        assertTrue(tecnico1.atiendeNivel(nivel1));
        assertFalse(tecnico1.atiendeNivel(nivel2));
        assertFalse(tecnico1.atiendeNivel(null));
    }

    @Test
    void atiendeNivel_esFalsoSiNoEsDeSoporteOSinNivel() {
        Empleado facturacion = new Empleado(40L, repositorios.tipos.get(0), "1015432100", "Laura Ríos",
                "l@chibchaweb.co", "3001112244", null,
                new edu.udistrital.ChibchaWeb.modelo.dominio.entities.Usuario(40L, "laura"), "EMP-040",
                repositorios.areas.stream().filter(a -> !a.esSoporteTecnico()).findFirst().orElseThrow(), null);

        assertFalse(facturacion.atiendeNivel(nivel1));
    }
}
