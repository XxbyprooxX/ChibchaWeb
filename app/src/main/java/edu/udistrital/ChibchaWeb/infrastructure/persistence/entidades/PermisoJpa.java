package edu.udistrital.ChibchaWeb.infrastructure.persistence.entidades;

import jakarta.persistence.*;

/**
 * Fila de permiso: Single Table Inheritance (Fowler p. 278) con discriminador tipo_permiso (SIMPLE, GRUPO), como el
 * Modelo Relacional del v15. Los hijos de un grupo van en la tabla grupo_permiso_hijo (agregación compartida).
 *
 * @trace dominio:Permiso dominio:PermisoSimple dominio:GrupoPermisos
 */
@Entity
@Table(name = "permiso")
public class PermisoJpa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(nullable = false, unique = true, length = 40)
    public String codigo;

    @Column(nullable = false, length = 120)
    public String nombre;

    @Column(nullable = false)
    public boolean activo = true;

    /** SIMPLE o GRUPO. */
    @Column(name = "tipo_permiso", nullable = false, length = 10)
    public String tipoPermiso;

    @Column(name = "codigo_operacion", length = 20)
    public String codigoOperacion;

    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    @JoinColumn(name = "modulo_id", foreignKey = @ForeignKey(name = "FK_permiso_modulo"))
    public ModuloSistemaJpa modulo;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "grupo_permiso_hijo",
            joinColumns = @JoinColumn(name = "grupo_id", foreignKey = @ForeignKey(name = "FK_grupo_permiso_hijo_grupo")),
            inverseJoinColumns = @JoinColumn(name = "hijo_id", foreignKey = @ForeignKey(name = "FK_grupo_permiso_hijo_hijo")))
    @OrderColumn(name = "posicion")
    public java.util.List<PermisoJpa> hijos = new java.util.ArrayList<>();
}
