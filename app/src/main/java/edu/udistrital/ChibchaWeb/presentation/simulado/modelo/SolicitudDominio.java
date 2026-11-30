package edu.udistrital.ChibchaWeb.presentation.simulado.modelo;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class SolicitudDominio {
    private final long id;
    private final TipoSolicitudDominio tipo;
    private final LocalDateTime fechaSolicitud;
    private EstadoSolicitudDominio estado = EstadoSolicitudDominio.PENDIENTE;
    private final String identificacionPropietario;
    private String contenidoXml = "";
    private final Cliente solicitante;
    private final List<OpcionDominio> opciones = new ArrayList<>();
    private String observacion = "";

    public SolicitudDominio(long id, TipoSolicitudDominio tipo, LocalDateTime fechaSolicitud,
                            String identificacionPropietario, Cliente solicitante) {
        this.id = id;
        this.tipo = tipo;
        this.fechaSolicitud = fechaSolicitud;
        this.identificacionPropietario = identificacionPropietario;
        this.solicitante = solicitante;
    }

    public long getId() { return id; }
    public TipoSolicitudDominio getTipo() { return tipo; }
    public LocalDateTime getFechaSolicitud() { return fechaSolicitud; }
    public EstadoSolicitudDominio getEstado() { return estado; }
    public void setEstado(EstadoSolicitudDominio estado) { this.estado = estado; }
    public String getIdentificacionPropietario() { return identificacionPropietario; }
    public String getContenidoXml() { return contenidoXml; }
    public void setContenidoXml(String contenidoXml) { this.contenidoXml = contenidoXml; }
    public Cliente getSolicitante() { return solicitante; }
    public List<OpcionDominio> getOpciones() { return opciones; }
    public String getObservacion() { return observacion; }
    public void setObservacion(String observacion) { this.observacion = observacion; }

    public String getResumenUrls() {
        return opciones.stream().map(OpcionDominio::getUrl).collect(Collectors.joining(", "));
    }
}
