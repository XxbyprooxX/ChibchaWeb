package edu.udistrital.ChibchaWeb.presentation.simulado.servicio;

import edu.udistrital.ChibchaWeb.presentation.puertos.*;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/** TCK-002 Generar, TCK-003 Consultar, TCK-004 Escalar y TCK-005 Resolver tickets. */
public class ServicioSoporte implements PuertoGenerarTicket, PuertoConsultarTickets, PuertoEscalarTicket, PuertoResolverTicket {
    public static final class FiltroTickets {
        public String id = "";
        public EstadoTicket estado;
        public NivelSoporte nivel;
        public LocalDate desde;
        public LocalDate hasta;
    }

    private final AlmacenDatos almacen = AlmacenDatos.get();

    public Ticket generarTicket(Cliente cliente, SitioWeb sitio, String titulo, String acciones, String anomalia,
                                LocalDateTime fechaIncidente) throws ExcepcionBaseDatos, ExcepcionNegocio {
        if (titulo.isBlank() || acciones.isBlank() || anomalia.isBlank()) {
            throw new ExcepcionNegocio("Complete el título, el detalle de acciones y el comportamiento anómalo.");
        }
        if (fechaIncidente.isAfter(LocalDateTime.now())) {
            throw new ExcepcionNegocio("La fecha y hora del incidente no puede ser futura.");
        }
        if (sitio == null) {
            throw new ExcepcionNegocio("Seleccione el sitio web afectado.");
        }
        almacen.verificarConexion();
        Ticket t = new Ticket(almacen.siguienteId(), titulo.trim(), acciones.trim(), anomalia.trim(), fechaIncidente,
                LocalDateTime.now(), cliente, sitio, almacen.nivel(1));
        almacen.tickets.add(0, t);
        return t;
    }

    public List<Ticket> buscar(FiltroTickets f) throws ExcepcionBaseDatos {
        almacen.verificarConexion();
        Stream<Ticket> s = almacen.tickets.stream();
        if (Sesion.rol() == Rol.CLIENTE) {
            s = s.filter(t -> t.getReportante() == Sesion.persona());
        }
        if (f.id != null && !f.id.isBlank()) {
            String id = f.id.trim().toUpperCase();
            s = s.filter(t -> t.getCodigo().contains(id) || String.valueOf(t.getId()).equals(id));
        }
        if (f.estado != null) s = s.filter(t -> t.getEstado() == f.estado);
        if (f.nivel != null) s = s.filter(t -> t.getNivelActual() == f.nivel);
        if (f.desde != null) s = s.filter(t -> !t.getFechaCreacion().toLocalDate().isBefore(f.desde));
        if (f.hasta != null) s = s.filter(t -> !t.getFechaCreacion().toLocalDate().isAfter(f.hasta));
        return s.collect(Collectors.toList());
    }

    public void escalar(Ticket t, NivelSoporte nivel) throws ExcepcionBaseDatos, ExcepcionNegocio {
        if (nivel.getNumero() <= t.getNivelActual().getNumero()) {
            throw new ExcepcionNegocio("El ticket solo puede escalarse a un nivel superior al actual.");
        }
        if (t.getEstado() == EstadoTicket.RESUELTO) {
            throw new ExcepcionNegocio("El ticket ya fue resuelto.");
        }
        almacen.verificarConexion();
        t.setNivelActual(nivel);
        t.setEstado(EstadoTicket.PENDIENTE);
    }

    public void resolver(Ticket t, String solucion, EstadoTicket estado) throws ExcepcionBaseDatos, ExcepcionNegocio {
        if (solucion == null || solucion.isBlank()) {
            throw new ExcepcionNegocio("Ingrese la descripción de la solución.");
        }
        if (estado == EstadoTicket.PENDIENTE) {
            throw new ExcepcionNegocio("Seleccione el estado Resuelto o No resuelto.");
        }
        almacen.verificarConexion();
        t.setSolucion(solucion.trim());
        t.setEstado(estado);
        t.setFechaResolucion(LocalDateTime.now());
        if (Sesion.persona() instanceof Empleado e) {
            t.setAtendidoPor(e);
        }
    }

    public List<NivelSoporte> niveles() {
        return almacen.niveles;
    }
}
