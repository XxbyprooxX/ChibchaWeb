package edu.udistrital.ChibchaWeb.modelo.persistencia.entidades;

import jakarta.persistence.*;

/**
 * Fila de usuario: hash y sal de la credencial (RNF-07; la sal en Base64), estado como texto, control de intentos,
 * último acceso y rol [1].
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

    @Column(name = "hash_credencial", nullable = false, length = 64)
    public String hashCredencial;

    @Column(nullable = false, length = 64)
    public String sal;

    @Column(name = "estado_cuenta", nullable = false, length = 30)
    public String estadoCuenta;

    @Column(name = "intentos_fallidos", nullable = false)
    public int intentosFallidos;

    @Column(name = "fecha_ultimo_acceso")
    public java.time.LocalDateTime fechaUltimoAcceso;

    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    @JoinColumn(name = "rol_id", foreignKey = @ForeignKey(name = "FK_usuario_rol"))
    public RolJpa rol;

    /** Tokens de seguridad de la cuenta (composición: se guardan y se borran con ella). */
    @OneToMany(mappedBy = "usuario", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @OrderBy("id")
    public java.util.List<TokenSeguridadJpa> tokens = new java.util.ArrayList<>();
}
