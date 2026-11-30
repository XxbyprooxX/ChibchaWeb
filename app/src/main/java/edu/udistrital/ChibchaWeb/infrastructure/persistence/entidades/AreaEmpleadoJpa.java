package edu.udistrital.ChibchaWeb.infrastructure.persistence.entidades;

import jakarta.persistence.*;

/**
 * Fila de area_empleado con su rol asociado [1].
 *
 * @trace dominio:AreaEmpleado
 */
@Entity
@Table(name = "area_empleado")
public class AreaEmpleadoJpa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(nullable = false, unique = true, length = 40)
    public String codigo;

    @Column(nullable = false, length = 120)
    public String nombre;

    @Column(nullable = false)
    public boolean activo = true;

    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    @JoinColumn(name = "rol_id", foreignKey = @ForeignKey(name = "FK_area_empleado_rol"))
    public RolJpa rolAsociado;
}
