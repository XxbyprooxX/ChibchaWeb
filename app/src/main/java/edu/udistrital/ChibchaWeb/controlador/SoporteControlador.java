package edu.udistrital.ChibchaWeb.controlador;

import edu.udistrital.ChibchaWeb.controlador.puertos.PuertoConsultarTickets;
import edu.udistrital.ChibchaWeb.controlador.puertos.PuertoEscalarTicket;
import edu.udistrital.ChibchaWeb.controlador.puertos.PuertoGenerarTicket;
import edu.udistrital.ChibchaWeb.controlador.puertos.PuertoResolverTicket;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Cliente;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.EstadoTicket;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.NivelSoporte;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.SitioWeb;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Ticket;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.AlmacenDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ServicioSoporte.FiltroTickets;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.Sesion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CriterioConsultaTickets;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.DatosTicket;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ListadoTickets;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoTicket;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResumenTicket;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.AtenderTicket;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ConsultarTickets;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.EscalarTicket;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.GenerarTicket;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ResolverTicket;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.logging.Logger;
import java.util.stream.Collectors;

/**
 * Controlador de TCK-002…005 (GenerarTicketPanel, ConsultarTicketsPanel, MisTicketsPanel, EscalarTicketDialog y
 * ResolverTicketDialog). Las operaciones van a la Capa de Servicios (PostgreSQL); la lista de tickets de la GUI se
 * reconstruye desde PostgreSQL, con su id, al arrancar y después de cada operación (K6). «Resolver» toma el ticket
 * (AtenderTicket) y luego registra el resultado (ResolverTicket) (K1).
 *
 * @trace CU-TCK-002 CU-TCK-003 CU-TCK-004 CU-TCK-005
 */
public class SoporteControlador implements PuertoGenerarTicket, PuertoConsultarTickets, PuertoEscalarTicket,
        PuertoResolverTicket {
    private static final Logger LOG = Logger.getLogger(SoporteControlador.class.getName());
    static final String MENSAJE_ESTADO = "Seleccione el estado Resuelto o No resuelto.";

    /** Casos de uso de soporte técnico (uno por CU, más AtenderTicket del paso 3 de TCK-005). */
    public record CasosSoporte(GenerarTicket generar, ConsultarTickets consultar, EscalarTicket escalar,
                               AtenderTicket atender, ResolverTicket resolver) {
        public CasosSoporte {
            Objects.requireNonNull(generar, "generar");
            Objects.requireNonNull(consultar, "consultar");
            Objects.requireNonNull(escalar, "escalar");
            Objects.requireNonNull(atender, "atender");
            Objects.requireNonNull(resolver, "resolver");
        }
    }

    private final CasosSoporte casos;
    private final AlmacenDatos almacen;

    public SoporteControlador(CasosSoporte casos, AlmacenDatos almacen) {
        this.casos = Objects.requireNonNull(casos, "casos");
        this.almacen = Objects.requireNonNull(almacen, "almacen");
    }

    // ---------------------------------------------------------------- TCK-002
    @Override
    public Ticket generarTicket(Cliente cliente, SitioWeb sitio, String titulo, String acciones, String anomalia,
                                LocalDateTime fechaIncidente) throws ExcepcionBaseDatos, ExcepcionNegocio {
        ResultadoTicket r = casos.generar().ejecutar(cliente.getNombreUsuario(), new DatosTicket(
                sitio == null ? "" : sitio.getUrlDominio(), titulo, acciones, anomalia, fechaIncidente));
        ResumenTicket nuevo = exigir(r);
        sincronizarGui();
        return enLaGui(nuevo.id()).orElseGet(() -> aLaGui(nuevo).orElseThrow());
    }

    // ---------------------------------------------------------------- TCK-003
    @Override
    public List<Ticket> buscar(FiltroTickets f) throws ExcepcionBaseDatos {
        CriterioConsultaTickets criterio = new CriterioConsultaTickets(f.id,
                f.estado == null ? null : f.estado.name(), f.nivel == null ? null : f.nivel.getNumero(), f.desde,
                f.hasta);
        ListadoTickets listado = casos.consultar().ejecutar(usuarioEnSesion(), criterio);
        if (listado.errorConexionBd()) {
            throw new ExcepcionBaseDatos(listado.mensaje());
        }
        sincronizarGui();
        Set<Long> ids = listado.tickets().stream().map(ResumenTicket::id).collect(Collectors.toSet());
        return almacen.tickets.stream().filter(t -> ids.contains(t.getId())).toList();
    }

    // ---------------------------------------------------------------- TCK-004
    @Override
    public void escalar(Ticket t, NivelSoporte nivel) throws ExcepcionBaseDatos, ExcepcionNegocio {
        actualizar(t, exigir(casos.escalar().ejecutar(t.getId(), nivel.getNumero())));
    }

    // ---------------------------------------------------------------- TCK-005
    @Override
    public void resolver(Ticket t, String solucion, EstadoTicket estado) throws ExcepcionBaseDatos, ExcepcionNegocio {
        if (estado != EstadoTicket.RESUELTO && estado != EstadoTicket.NO_RESUELTO) {
            throw new ExcepcionNegocio(MENSAJE_ESTADO);
        }
        exigir(casos.atender().ejecutar(usuarioEnSesion(), t.getId()));
        actualizar(t, exigir(casos.resolver().ejecutar(t.getId(), solucion, estado == EstadoTicket.RESUELTO)));
    }

    // ---------------------------------------------------------------- transición (K6)
    /** Reconstruye la lista de tickets de la GUI desde PostgreSQL (todos, con el id de PostgreSQL). */
    public void sincronizarGui() {
        ListadoTickets todos = casos.consultar().ejecutar("", CriterioConsultaTickets.todos());
        if (todos.errorConexionBd()) {
            LOG.warning("No se pudo leer los tickets de PostgreSQL: " + todos.mensaje());
            return;
        }
        List<Ticket> copia = todos.tickets().stream().map(this::aLaGui).flatMap(Optional::stream).toList();
        almacen.tickets.clear();
        almacen.tickets.addAll(copia);
    }

    private Optional<Ticket> enLaGui(Long id) {
        return almacen.tickets.stream().filter(t -> t.getId() == id).findFirst();
    }

    private Optional<Ticket> aLaGui(ResumenTicket r) {
        Optional<Cliente> reportante = almacen.clientes.stream()
                .filter(c -> c.getNombreUsuario().equalsIgnoreCase(r.usuarioReportante())).findFirst();
        if (reportante.isEmpty()) {
            return Optional.empty();
        }
        SitioWeb sitio = reportante.get().getSitiosWeb().stream().filter(s -> s.getUrlDominio().equals(r.nombreSitio()))
                .findFirst().orElse(null);
        Ticket t = new Ticket(r.id(), r.titulo(), r.detalleAcciones(), r.comportamientoAnomalo(), r.fechaIncidente(),
                r.fechaCreacion(), reportante.get(), sitio, almacen.nivel(r.numeroNivel()));
        actualizarCampos(t, r);
        return Optional.of(t);
    }

    private void actualizar(Ticket t, ResumenTicket r) {
        actualizarCampos(t, r);
        sincronizarGui();
    }

    /** En atención no existe en la GUI presentada: se ve como Pendiente con técnico asignado (K1). */
    private void actualizarCampos(Ticket t, ResumenTicket r) {
        t.setNivelActual(almacen.nivel(r.numeroNivel()));
        t.setEstado(switch (r.codigoEstado()) {
            case "RESUELTO" -> EstadoTicket.RESUELTO;
            case "NO_RESUELTO" -> EstadoTicket.NO_RESUELTO;
            default -> EstadoTicket.PENDIENTE;
        });
        t.setSolucion(r.solucion()); // "" sin solución: DetalleTicket la consulta con isBlank()
        t.setFechaResolucion(r.fechaResolucion());
        t.setAtendidoPor(almacen.empleados.stream()
                .filter(e -> e.getNombreUsuario().equalsIgnoreCase(r.usuarioAtendidoPor())).findFirst().orElse(null));
    }

    private static ResumenTicket exigir(ResultadoTicket r) throws ExcepcionBaseDatos, ExcepcionNegocio {
        return switch (r.codigo()) {
            case TICKET_GUARDADO -> r.ticketGuardado().orElseThrow();
            case ERROR_CONEXION_BD -> throw new ExcepcionBaseDatos(r.mensaje());
            case DATOS_NO_VALIDOS, OPERACION_NO_PERMITIDA -> throw new ExcepcionNegocio(r.mensaje());
        };
    }

    private static String usuarioEnSesion() {
        return Sesion.usuario() == null ? "" : Sesion.usuario().getNombreUsuario();
    }
}
