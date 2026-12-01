package edu.udistrital.ChibchaWeb.modelo.persistencia.entidades;

import jakarta.persistence.*;

/**
 * Fila de opcion_dominio, parte de la solicitud.
 *
 * @trace dominio:OpcionDominio CU-DOM-002
 */
@Entity
@Table(name = "opcion_dominio")
public class OpcionDominioJpa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "solicitud_id", foreignKey = @ForeignKey(name = "FK_opcion_dominio_solicitud"))
    public SolicitudDominioJpa solicitud;

    @Column(nullable = false, length = 120)
    public String url;

    @Column(nullable = false)
    public int prioridad;

    /** Validez que respondió el registrador; null si no se consultó. */
    public Boolean valida;
}
