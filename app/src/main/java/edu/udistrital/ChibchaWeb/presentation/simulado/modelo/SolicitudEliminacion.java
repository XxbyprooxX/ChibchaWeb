package edu.udistrital.ChibchaWeb.presentation.simulado.modelo;

import java.time.LocalDateTime;

public class SolicitudEliminacion {
    private final long id;
    private final Cliente solicitante;
    private final LocalDateTime fechaSolicitud;
    private final String motivo;
    private EstadoSolicitudEliminacion estado = EstadoSolicitudEliminacion.PENDIENTE;
    private LocalDateTime fechaAtencion;

    public SolicitudEliminacion(long id, Cliente solicitante, LocalDateTime fechaSolicitud, String motivo) {
        this.id = id;
        this.solicitante = solicitante;
        this.fechaSolicitud = fechaSolicitud;
        this.motivo = motivo;
    }

    public long getId() { return id; }
    public Cliente getSolicitante() { return solicitante; }
    public LocalDateTime getFechaSolicitud() { return fechaSolicitud; }
    public String getMotivo() { return motivo; }
    public EstadoSolicitudEliminacion getEstado() { return estado; }
    public void setEstado(EstadoSolicitudEliminacion estado) { this.estado = estado; }
    public LocalDateTime getFechaAtencion() { return fechaAtencion; }
    public void setFechaAtencion(LocalDateTime fechaAtencion) { this.fechaAtencion = fechaAtencion; }
}
