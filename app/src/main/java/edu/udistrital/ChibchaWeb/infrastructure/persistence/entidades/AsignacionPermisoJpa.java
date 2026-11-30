package edu.udistrital.ChibchaWeb.infrastructure.persistence.entidades;

import jakarta.persistence.*;

/**
 * Fila de asignacion_permiso: clase asociación Rol–Permiso con su alcance.
 *
 * @trace dominio:AsignacionPermiso
 */
@Entity
@Table(name = "asignacion_permiso", uniqueConstraints = @UniqueConstraint(name = "UQ_asignacion_permiso_rol_permiso", columnNames = {"rol_id", "permiso_id"}))
public class AsignacionPermisoJpa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "rol_id", foreignKey = @ForeignKey(name = "FK_asignacion_permiso_rol"))
    public RolJpa rol;

    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    @JoinColumn(name = "permiso_id", foreignKey = @ForeignKey(name = "FK_asignacion_permiso_permiso"))
    public PermisoJpa permiso;

    /** PROPIO o TODOS (enumeración como texto). */
    @Column(nullable = false, length = 10)
    public String alcance;
}
