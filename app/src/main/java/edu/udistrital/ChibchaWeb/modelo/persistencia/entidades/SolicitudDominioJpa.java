package edu.udistrital.ChibchaWeb.modelo.persistencia.entidades;

import jakarta.persistence.*;

import java.time.LocalDateTime;

/**
 * Tabla {@code solicitud_dominio} con sus opciones y el XML enviado al registrador (RF-19).
 *
 * @trace dominio:SolicitudDominio CU-DOM-002
 */
@Entity
@Table(name = "solicitud_dominio")
public class SolicitudDominioJpa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "solicitante_id", foreignKey = @ForeignKey(name = "FK_solicitud_dominio_cliente"))
    public ClienteJpa solicitante;

    /** TipoSolicitudDominio como texto. */
    @Column(nullable = false, length = 20)
    public String tipo;

    @Column(name = "fecha_solicitud", nullable = false)
    public LocalDateTime fechaSolicitud;

    @Column(name = "identificacion_propietario", nullable = false, length = 20)
    public String identificacionPropietario;

    /** EstadoSolicitudDominio como texto. */
    @Column(nullable = false, length = 20)
    public String estado;

    @Column(name = "contenido_xml", columnDefinition = "text")
    public String contenidoXml;

    @OneToMany(mappedBy = "solicitud", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @OrderBy("prioridad")
    public java.util.List<OpcionDominioJpa> opciones = new java.util.ArrayList<>();
}
