package edu.udistrital.ChibchaWeb.modelo.persistencia.entidades;

import jakarta.persistence.*;

import java.time.LocalDateTime;

/**
 * Tabla {@code ticket} del modelo relacional v15 (más {@code fecha_creacion}, K5). El estado se guarda como su código
 * (ConvertidorEstadoTicket del modelo).
 *
 * @trace dominio:Ticket CU-TCK-002 CU-TCK-003 CU-TCK-004 CU-TCK-005
 */
@Entity
@Table(name = "ticket")
public class TicketJpa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(nullable = false, length = 150)
    public String titulo;

    @Column(name = "detalle_acciones", nullable = false, columnDefinition = "text")
    public String detalleAcciones;

    @Column(name = "comportamiento_anomalo", nullable = false, columnDefinition = "text")
    public String comportamientoAnomalo;

    @Column(name = "fecha_incidente", nullable = false)
    public LocalDateTime fechaIncidente;

    @Column(name = "fecha_creacion", nullable = false)
    public LocalDateTime fechaCreacion;

    @Column(columnDefinition = "text")
    public String solucion;

    @Column(name = "fecha_resolucion")
    public LocalDateTime fechaResolucion;

    @Column(nullable = false, length = 20)
    public String estado;

    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    @JoinColumn(name = "reportante_id", foreignKey = @ForeignKey(name = "FK_ticket_cliente"))
    public ClienteJpa reportante;

    /** EAGER: las entidades usan campos públicos y un proxy LAZY dejaría el sitio del cliente sin plan al mapearlo. */
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "sitio_web_id", foreignKey = @ForeignKey(name = "FK_ticket_sitio_web"))
    public SitioWebJpa sitioWeb;

    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    @JoinColumn(name = "nivel_actual_id", foreignKey = @ForeignKey(name = "FK_ticket_nivel_soporte"))
    public NivelSoporteJpa nivelActual;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "atendido_por_id", foreignKey = @ForeignKey(name = "FK_ticket_empleado"))
    public EmpleadoJpa atendidoPor;
}
