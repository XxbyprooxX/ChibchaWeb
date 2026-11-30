package edu.udistrital.ChibchaWeb.presentation.simulado.modelo;

import java.time.LocalDateTime;

public class Ticket {
    private final long id;
    private final String titulo;
    private final String detalleAcciones;
    private final String comportamientoAnomalo;
    private final LocalDateTime fechaIncidente;
    private final LocalDateTime fechaCreacion;
    private final Cliente reportante;
    private final SitioWeb sitioWeb;
    private final String usuarioSesion;
    private final String correoSesion;
    private NivelSoporte nivelActual;
    private EstadoTicket estado = EstadoTicket.PENDIENTE;
    private String solucion = "";
    private LocalDateTime fechaResolucion;
    private Empleado atendidoPor;

    public Ticket(long id, String titulo, String detalleAcciones, String comportamientoAnomalo,
                  LocalDateTime fechaIncidente, LocalDateTime fechaCreacion, Cliente reportante, SitioWeb sitioWeb,
                  NivelSoporte nivelInicial) {
        this.id = id;
        this.titulo = titulo;
        this.detalleAcciones = detalleAcciones;
        this.comportamientoAnomalo = comportamientoAnomalo;
        this.fechaIncidente = fechaIncidente;
        this.fechaCreacion = fechaCreacion;
        this.reportante = reportante;
        this.sitioWeb = sitioWeb;
        this.nivelActual = nivelInicial;
        this.usuarioSesion = reportante.getNombreUsuario();
        this.correoSesion = reportante.getCorreo();
    }

    public long getId() { return id; }
    public String getCodigo() { return String.format("TCK-%05d", id); }
    public String getTitulo() { return titulo; }
    public String getDetalleAcciones() { return detalleAcciones; }
    public String getComportamientoAnomalo() { return comportamientoAnomalo; }
    public LocalDateTime getFechaIncidente() { return fechaIncidente; }
    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public Cliente getReportante() { return reportante; }
    public SitioWeb getSitioWeb() { return sitioWeb; }
    public String getUsuarioSesion() { return usuarioSesion; }
    public String getCorreoSesion() { return correoSesion; }
    public NivelSoporte getNivelActual() { return nivelActual; }
    public void setNivelActual(NivelSoporte nivelActual) { this.nivelActual = nivelActual; }
    public EstadoTicket getEstado() { return estado; }
    public void setEstado(EstadoTicket estado) { this.estado = estado; }
    public String getSolucion() { return solucion; }
    public void setSolucion(String solucion) { this.solucion = solucion; }
    public LocalDateTime getFechaResolucion() { return fechaResolucion; }
    public void setFechaResolucion(LocalDateTime fechaResolucion) { this.fechaResolucion = fechaResolucion; }
    public Empleado getAtendidoPor() { return atendidoPor; }
    public void setAtendidoPor(Empleado atendidoPor) { this.atendidoPor = atendidoPor; }
}
