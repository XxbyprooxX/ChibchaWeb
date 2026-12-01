package edu.udistrital.ChibchaWeb.modelo.dominio.entities;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Optional;

/**
 * Ticket de soporte por una novedad en un sitio web. Context del patrón State: delega en su {@link EstadoTicket} las
 * operaciones que dependen del estado. Al crearse queda Pendiente en el nivel 1 (TCK-002). El nivel y el estado son
 * datos distintos: cambiar de nivel no es cambiar de estado.
 *
 * @trace dominio:Ticket CU-TCK-002 CU-TCK-003 CU-TCK-004 CU-TCK-005
 */
public class Ticket extends EntidadBase {
    private final String titulo;
    private final String detalleAcciones;
    private final String comportamientoAnomalo;
    private final LocalDateTime fechaIncidente;
    /** No está en el modelo v15: la GUI la muestra y filtra por ella (K5). */
    private final LocalDateTime fechaCreacion;
    private final Cliente reportante;
    private final SitioWeb sitioWeb;
    private NivelSoporte nivelActual;
    private Empleado atendidoPor;
    private String solucion;
    private LocalDateTime fechaResolucion;
    private EstadoTicket estado;

    public Ticket(Long id, String titulo, String detalleAcciones, String comportamientoAnomalo,
                  LocalDateTime fechaIncidente, LocalDateTime fechaCreacion, Cliente reportante, SitioWeb sitioWeb,
                  NivelSoporte nivelInicial) {
        super(id);
        this.titulo = Objects.requireNonNullElse(titulo, "").trim();
        this.detalleAcciones = Objects.requireNonNullElse(detalleAcciones, "").trim();
        this.comportamientoAnomalo = Objects.requireNonNullElse(comportamientoAnomalo, "").trim();
        this.fechaIncidente = fechaIncidente;
        this.fechaCreacion = Objects.requireNonNull(fechaCreacion, "fechaCreacion");
        this.reportante = Objects.requireNonNull(reportante, "reportante");
        this.sitioWeb = sitioWeb;
        this.nivelActual = Objects.requireNonNull(nivelInicial, "nivelActual");
        this.estado = EstadoTicket.estadoInicial(this);
    }

    /** Reconstitución desde la base de datos con el estado guardado. */
    public static Ticket reconstituir(Long id, String titulo, String detalleAcciones, String comportamientoAnomalo,
                                      LocalDateTime fechaIncidente, LocalDateTime fechaCreacion, Cliente reportante,
                                      SitioWeb sitioWeb, NivelSoporte nivelActual, String codigoEstado,
                                      Empleado atendidoPor, String solucion, LocalDateTime fechaResolucion) {
        Ticket t = new Ticket(id, titulo, detalleAcciones, comportamientoAnomalo, fechaIncidente, fechaCreacion,
                reportante, sitioWeb, nivelActual);
        t.estado = EstadoTicket.desdeCodigo(codigoEstado, t);
        t.atendidoPor = atendidoPor;
        t.solucion = solucion;
        t.fechaResolucion = fechaResolucion;
        return t;
    }

    // ---------------------------------------------------------------- operaciones delegadas en el estado (State)
    public void cambiarNivel(NivelSoporte nivelDestino) {
        estado.cambiarNivel(Objects.requireNonNull(nivelDestino, "nivelDestino"));
    }

    public void registrarSolucion(String solucion, LocalDateTime momento) {
        estado.registrarSolucion(solucion, momento);
    }

    public void tomar(Empleado empleado) {
        estado.tomar(Objects.requireNonNull(empleado, "empleado"));
    }

    public void registrarNoResuelto(String descripcion, LocalDateTime momento) {
        estado.registrarNoResuelto(descripcion, momento);
    }

    public boolean permiteModificacion() {
        return estado.permiteModificacion();
    }

    /** Verifica título, detalle, comportamiento y fecha. */
    public boolean validarDatosObligatorios() {
        return !titulo.isEmpty() && !detalleAcciones.isEmpty() && !comportamientoAnomalo.isEmpty()
                && fechaIncidente != null;
    }

    /** Regla de la GUI presentada (K4): la fecha del incidente no puede ser futura. */
    public boolean fechaIncidenteValida(LocalDateTime ahora) {
        return fechaIncidente != null && !fechaIncidente.isAfter(ahora);
    }

    /** ¿Lo atiende ahora este empleado? (TCK-005: volver a abrir Resolver no lo toma otra vez). */
    public boolean estaEnAtencionPor(Empleado empleado) {
        return EstadoTicket.EN_ATENCION.equals(estado.codigo())
                && atendidoPor != null && atendidoPor.esLaMismaQue(empleado);
    }

    // ---------------------------------------------------------------- cambios que hacen los estados
    void cambiarEstado(EstadoTicket nuevo) {
        this.estado = nuevo;
    }

    void fijarNivel(NivelSoporte nivel) {
        this.nivelActual = nivel;
    }

    void asignar(Empleado empleado) {
        this.atendidoPor = empleado;
    }

    void liberar() {
        this.atendidoPor = null;
    }

    void fijarResultado(String texto, LocalDateTime momento) {
        this.solucion = Objects.requireNonNull(texto, "solucion").trim();
        this.fechaResolucion = Objects.requireNonNull(momento, "fechaResolucion");
    }

    // ---------------------------------------------------------------- consulta
    public String titulo() {
        return titulo;
    }

    public String detalleAcciones() {
        return detalleAcciones;
    }

    public String comportamientoAnomalo() {
        return comportamientoAnomalo;
    }

    public LocalDateTime fechaIncidente() {
        return fechaIncidente;
    }

    public LocalDateTime fechaCreacion() {
        return fechaCreacion;
    }

    public Cliente reportante() {
        return reportante;
    }

    public Optional<SitioWeb> sitioWeb() {
        return Optional.ofNullable(sitioWeb);
    }

    public NivelSoporte nivelActual() {
        return nivelActual;
    }

    public Optional<Empleado> atendidoPor() {
        return Optional.ofNullable(atendidoPor);
    }

    public Optional<String> solucion() {
        return Optional.ofNullable(solucion);
    }

    public Optional<LocalDateTime> fechaResolucion() {
        return Optional.ofNullable(fechaResolucion);
    }

    public EstadoTicket estado() {
        return estado;
    }
}
