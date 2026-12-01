package edu.udistrital.ChibchaWeb.modelo.persistencia.entidades;

import jakarta.persistence.*;

/**
 * Tabla {@code token_seguridad}: parte de la cuenta (composición Usuario → TokenSeguridad del modelo). Guarda solo el
 * hash del código o enlace (ACC-003 decisión R2 = a; ACC-006).
 *
 * @trace dominio:TokenSeguridad CU-ACC-003
 */
@Entity
@Table(name = "token_seguridad")
public class TokenSeguridadJpa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id", foreignKey = @ForeignKey(name = "FK_token_seguridad_usuario"))
    public UsuarioJpa usuario;

    @Column(nullable = false, length = 30)
    public String tipo;

    @Column(name = "codigo_hash", nullable = false, length = 64)
    public String codigoHash;

    @Column(name = "fecha_emision", nullable = false)
    public java.time.LocalDateTime fechaEmision;

    @Column(name = "fecha_expiracion", nullable = false)
    public java.time.LocalDateTime fechaExpiracion;

    @Column(nullable = false)
    public boolean usado;

    @Column(name = "envios_realizados", nullable = false)
    public int enviosRealizados;

    @Column(name = "intentos_fallidos", nullable = false)
    public int intentosFallidos;
}
