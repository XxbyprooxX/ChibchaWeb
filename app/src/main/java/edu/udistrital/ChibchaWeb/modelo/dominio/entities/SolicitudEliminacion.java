package edu.udistrital.ChibchaWeb.modelo.dominio.entities;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Optional;

/**
 * Solicitud que registra el cliente para que el administrador elimine su perfil (CLI-004) y que el administrador atiende
 * (CLI-003). Nace PENDIENTE. El motivo viene de la GUI presentada (decisión U4 = a; atributo nuevo para la v16).
 *
 * @trace dominio:SolicitudEliminacion CU-CLI-003 CU-CLI-004
 */
public class SolicitudEliminacion extends EntidadBase {
    private final Cliente solicitante;
    private final LocalDateTime fechaSolicitud;
    private final String motivo;
    private EstadoSolicitudEliminacion estado;
    private LocalDateTime fechaAtencion;

    /** Solicitud nueva (CLI-004): queda PENDIENTE. */
    public SolicitudEliminacion(Cliente solicitante, LocalDateTime fechaSolicitud, String motivo) {
        this(null, solicitante, fechaSolicitud, motivo, EstadoSolicitudEliminacion.PENDIENTE, null);
    }

    /** Reconstitución desde la base de datos. */
    public SolicitudEliminacion(Long id, Cliente solicitante, LocalDateTime fechaSolicitud, String motivo,
                                EstadoSolicitudEliminacion estado, LocalDateTime fechaAtencion) {
        super(id);
        this.solicitante = Objects.requireNonNull(solicitante, "solicitante");
        this.fechaSolicitud = Objects.requireNonNull(fechaSolicitud, "fechaSolicitud");
        this.motivo = motivo == null ? "" : motivo.trim();
        this.estado = Objects.requireNonNull(estado, "estado");
        this.fechaAtencion = fechaAtencion;
    }

    public boolean estaPendiente() {
        return estado == EstadoSolicitudEliminacion.PENDIENTE;
    }

    /** Cambia el estado a ATENDIDA (CLI-003 «Eliminar Registro del Cliente»). */
    public void marcarAtendida(LocalDateTime fecha) {
        exigirPendiente();
        estado = EstadoSolicitudEliminacion.ATENDIDA;
        fechaAtencion = Objects.requireNonNull(fecha, "fecha");
    }

    /** Cambia el estado a CANCELADA. */
    public void cancelar(LocalDateTime fecha) {
        exigirPendiente();
        estado = EstadoSolicitudEliminacion.CANCELADA;
        fechaAtencion = Objects.requireNonNull(fecha, "fecha");
    }

    private void exigirPendiente() {
        if (!estaPendiente()) {
            throw new IllegalStateException("La solicitud ya fue " + estado.name().toLowerCase() + ".");
        }
    }

    public Cliente solicitante() {
        return solicitante;
    }

    public LocalDateTime fechaSolicitud() {
        return fechaSolicitud;
    }

    public String motivo() {
        return motivo;
    }

    public EstadoSolicitudEliminacion estado() {
        return estado;
    }

    public Optional<LocalDateTime> fechaAtencion() {
        return Optional.ofNullable(fechaAtencion);
    }
}
