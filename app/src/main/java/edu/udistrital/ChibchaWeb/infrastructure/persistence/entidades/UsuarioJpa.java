package edu.udistrital.ChibchaWeb.infrastructure.persistence.entidades;

import jakarta.persistence.*;

/**
 * Fila de usuario. Por ahora las columnas que usa ACC-005; hash, sal (RNF-07), estado, intentos y rol [1] llegan con
 * ACC-002/ACC-004 (el rol queda opcional hasta entonces).
 *
 * @trace dominio:Usuario
 */
@Entity
@Table(name = "usuario", uniqueConstraints = @UniqueConstraint(name = "UQ_usuario_nombre_usuario", columnNames = "nombre_usuario"))
public class UsuarioJpa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(name = "nombre_usuario", nullable = false, length = 20)
    public String nombreUsuario;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "rol_id", foreignKey = @ForeignKey(name = "FK_usuario_rol"))
    public RolJpa rol;
}
