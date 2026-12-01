package edu.udistrital.ChibchaWeb.modelo.persistencia.entidades;

import jakarta.persistence.*;

import java.time.LocalDateTime;

/**
 * Tabla {@code solicitud_eliminacion} del modelo relacional v15 (más {@code motivo}, decisión U4 = a).
 *
 * @trace dominio:SolicitudEliminacion CU-CLI-003 CU-CLI-004
 */
@Entity
@Table(name = "solicitud_eliminacion")
public class SolicitudEliminacionJpa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    @JoinColumn(name = "solicitante_id", foreignKey = @ForeignKey(name = "FK_solicitud_eliminacion_cliente"))
    public ClienteJpa solicitante;

    @Column(name = "fecha_solicitud", nullable = false)
    public LocalDateTime fechaSolicitud;

    @Column(length = 300)
    public String motivo;

    /** EstadoSolicitudEliminacion como texto (@Enumerated(EnumType.STRING) del modelo). */
    @Column(nullable = false, length = 20)
    public String estado;

    @Column(name = "fecha_atencion")
    public LocalDateTime fechaAtencion;
}
