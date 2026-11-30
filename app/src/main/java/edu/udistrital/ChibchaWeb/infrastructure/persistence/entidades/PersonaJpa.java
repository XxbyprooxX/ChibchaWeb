package edu.udistrital.ChibchaWeb.infrastructure.persistence.entidades;

import jakarta.persistence.*;

/**
 * Fila de persona: raíz de la jerarquía con Class Table Inheritance (Fowler p. 285; JOINED) y discriminador
 * tipo_persona, como el Modelo Relacional del v15. Pagador no tiene tabla propia: sus tarjetas cuelgan de persona.
 *
 * @trace dominio:Persona
 */
@Entity
@Table(name = "persona", uniqueConstraints = {
        @UniqueConstraint(name = "UQ_persona_tipo_identificacion_id_identificacion", columnNames = {"tipo_identificacion_id", "identificacion"}),
        @UniqueConstraint(name = "UQ_persona_correo", columnNames = "correo"),
        @UniqueConstraint(name = "UQ_persona_usuario_id", columnNames = "usuario_id")})
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "tipo_persona", length = 30)
public abstract class PersonaJpa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    @JoinColumn(name = "tipo_identificacion_id", foreignKey = @ForeignKey(name = "FK_persona_tipo_identificacion"))
    public TipoIdentificacionJpa tipoIdentificacion;

    @Column(nullable = false, length = 20)
    public String identificacion;

    @Column(name = "nombre_completo", nullable = false, length = 80)
    public String nombreCompleto;

    @Column(nullable = false, length = 120)
    public String correo;

    @Column(nullable = false, length = 20)
    public String telefono;

    @Embedded
    public DireccionJpa direccion;

    @OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    @JoinColumn(name = "usuario_id", foreignKey = @ForeignKey(name = "FK_persona_usuario"))
    public UsuarioJpa cuenta;

    /** Tarjetas del Pagador (Cliente o Distribuidor); composición con ON DELETE CASCADE. */
    @OneToMany(mappedBy = "pagador", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @OrderBy("id")
    public java.util.List<TarjetaCreditoJpa> tarjetas = new java.util.ArrayList<>();
}
