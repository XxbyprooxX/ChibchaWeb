package edu.udistrital.ChibchaWeb.acceptance;

import edu.udistrital.ChibchaWeb.dobles.RelojFijo;
import edu.udistrital.ChibchaWeb.dobles.RepositoriosEnMemoria;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Empleado;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.EstadoCuenta;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.DatosTicket;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.GenerarTicket;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ServicioGenerarTicket;

import java.time.LocalDateTime;

/** Escenario común de TCK: la clienta «anap», un técnico de nivel 1 («soporte») y otro de nivel 2 («soporte2»). */
final class SoporteDePrueba {
    static final LocalDateTime AHORA = LocalDateTime.of(2026, 12, 1, 9, 0);
    final RepositoriosEnMemoria repositorios = RepositoriosEnMemoria.conCatalogos();
    final RelojFijo reloj = new RelojFijo(AHORA);

    SoporteDePrueba() {
        repositorios.registrarCuenta(10L, "anap", "Chibcha2026*", "CLIENTE", EstadoCuenta.ACTIVA);
        repositorios.registrarCliente(10L, "CC", "1012345678", "ana@correo.co", "anap");
        repositorios.registrarCuenta(11L, "otro", "Chibcha2026*", "CLIENTE", EstadoCuenta.ACTIVA);
        repositorios.registrarCliente(11L, "CC", "1099999999", "otro@correo.co", "otro");
        tecnico(30L, "soporte", 0);
        tecnico(31L, "soporte2", 1);
    }

    private void tecnico(Long id, String usuario, int indiceNivel) {
        repositorios.registrarCuenta(id, usuario, "Chibcha2026*", "SOPORTE", EstadoCuenta.ACTIVA);
        Empleado e = new Empleado(id, repositorios.tipos.get(0), "10154321" + id, "Técnico " + id, usuario + "@cw.co",
                "3001112233", null, repositorios.cuenta(usuario), "EMP-" + id, repositorios.areas.get(1),
                repositorios.niveles.get(indiceNivel));
        repositorios.personas().guardar(e);
    }

    GenerarTicket generar() {
        return new ServicioGenerarTicket(repositorios.usuarios(), repositorios.personas(), repositorios.catalogos().niveles(),
                repositorios.tickets(), reloj);
    }

    static DatosTicket datos() {
        return new DatosTicket("ana.co", "El sitio no carga", "1. Actualicé plugins", "Error 500", AHORA.minusHours(1));
    }

    /** Un ticket de «anap» recién generado (Pendiente, nivel 1). */
    Long ticketDeAna() {
        return generar().generarTicket("anap", datos()).ticketGuardado().orElseThrow().id();
    }
}
