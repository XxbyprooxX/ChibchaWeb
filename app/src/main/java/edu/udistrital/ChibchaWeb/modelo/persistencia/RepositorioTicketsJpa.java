package edu.udistrital.ChibchaWeb.modelo.persistencia;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Cliente;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Empleado;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.SitioWeb;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Ticket;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.CriterioTickets;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioTickets;
import edu.udistrital.ChibchaWeb.modelo.persistencia.entidades.ClienteJpa;
import edu.udistrital.ChibchaWeb.modelo.persistencia.entidades.EmpleadoJpa;
import edu.udistrital.ChibchaWeb.modelo.persistencia.entidades.NivelSoporteJpa;
import edu.udistrital.ChibchaWeb.modelo.persistencia.entidades.SitioWebJpa;
import edu.udistrital.ChibchaWeb.modelo.persistencia.entidades.TicketJpa;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.TypedQuery;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Implementación JPA del Repository de Ticket; {@code buscarPorCriterio} arma el JPQL con los filtros presentes.
 *
 * @trace dominio:IRepositorioTickets CU-TCK-002 CU-TCK-003 CU-TCK-004 CU-TCK-005
 */
public class RepositorioTicketsJpa implements IRepositorioTickets {
    private final AccesoJpa acceso;

    public RepositorioTicketsJpa(EntityManagerFactory fabrica) {
        this.acceso = new AccesoJpa(fabrica);
    }

    @Override
    public Long guardar(Ticket ticket) {
        Long[] id = new Long[1];
        acceso.escribir(em -> {
            TicketJpa fila = ticket.id().map(existente -> em.find(TicketJpa.class, existente)).orElseGet(() -> nueva(em, ticket));
            fila.nivelActual = em.getReference(NivelSoporteJpa.class, idDe(ticket.nivelActual().id()));
            fila.estado = ticket.estado().codigo();
            fila.atendidoPor = ticket.atendidoPor().map(e -> em.getReference(EmpleadoJpa.class, idDe(e.id())))
                    .orElse(null);
            fila.solucion = ticket.solucion().orElse(null);
            fila.fechaResolucion = ticket.fechaResolucion().orElse(null);
            if (fila.id == null) {
                em.persist(fila);
                em.flush();
            }
            id[0] = fila.id;
        });
        return id[0];
    }

    private static TicketJpa nueva(EntityManager em, Ticket ticket) {
        TicketJpa fila = new TicketJpa();
        fila.titulo = ticket.titulo();
        fila.detalleAcciones = ticket.detalleAcciones();
        fila.comportamientoAnomalo = ticket.comportamientoAnomalo();
        fila.fechaIncidente = ticket.fechaIncidente();
        fila.fechaCreacion = ticket.fechaCreacion();
        fila.reportante = em.getReference(ClienteJpa.class, idDe(ticket.reportante().id()));
        fila.sitioWeb = ticket.sitioWeb().map(s -> em.getReference(SitioWebJpa.class, idDe(s.id()))).orElse(null);
        return fila;
    }

    @Override
    public Optional<Ticket> buscarPorId(Long id) {
        return acceso.leer(em -> Optional.ofNullable(em.find(TicketJpa.class, id)).map(RepositorioTicketsJpa::ticket));
    }

    @Override
    public List<Ticket> buscarPorCriterio(CriterioTickets c) {
        return acceso.leer(em -> consulta(em, c).getResultStream().map(RepositorioTicketsJpa::ticket).toList());
    }

    private static TypedQuery<TicketJpa> consulta(EntityManager em, CriterioTickets c) {
        List<String> condiciones = new ArrayList<>();
        if (c.id() != null) condiciones.add("t.id = :id");
        if (c.codigoEstado() != null) condiciones.add("t.estado = :estado");
        if (c.numeroNivel() != null) condiciones.add("t.nivelActual.numero = :nivel");
        if (c.desde() != null) condiciones.add("t.fechaCreacion >= :desde");
        if (c.hasta() != null) condiciones.add("t.fechaCreacion < :hasta");
        if (c.idReportante() != null) condiciones.add("t.reportante.id = :reportante");
        String where = condiciones.isEmpty() ? "" : " where " + String.join(" and ", condiciones);
        TypedQuery<TicketJpa> q = em.createQuery("select t from TicketJpa t" + where
                + " order by t.fechaCreacion desc, t.id desc", TicketJpa.class);
        if (c.id() != null) q.setParameter("id", c.id());
        if (c.codigoEstado() != null) q.setParameter("estado", c.codigoEstado());
        if (c.numeroNivel() != null) q.setParameter("nivel", c.numeroNivel());
        if (c.desde() != null) q.setParameter("desde", c.desde().atStartOfDay());
        if (c.hasta() != null) q.setParameter("hasta", c.hasta().plusDays(1).atStartOfDay());
        if (c.idReportante() != null) q.setParameter("reportante", c.idReportante());
        return q;
    }

    private static Ticket ticket(TicketJpa t) {
        Cliente reportante = (Cliente) MapeadorJpa.persona(t.reportante);
        SitioWeb sitio = t.sitioWeb == null ? null : reportante.sitiosWeb().stream()
                .filter(s -> s.id().filter(t.sitioWeb.id::equals).isPresent()).findFirst().orElse(null);
        Empleado tecnico = t.atendidoPor == null ? null : (Empleado) MapeadorJpa.persona(t.atendidoPor);
        return Ticket.reconstituir(t.id, t.titulo, t.detalleAcciones, t.comportamientoAnomalo, t.fechaIncidente,
                t.fechaCreacion, reportante, sitio, MapeadorJpa.nivel(t.nivelActual), t.estado, tecnico, t.solucion,
                t.fechaResolucion);
    }

    private static Long idDe(Optional<Long> id) {
        return id.orElseThrow(() -> new IllegalArgumentException("El ticket refiere a algo no guardado."));
    }
}
