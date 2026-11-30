package edu.udistrital.ChibchaWeb.infrastructure.persistence.entidades;

import jakarta.persistence.*;

/**
 * Fila de empleado (JOINED con persona).
 *
 * @trace dominio:Empleado
 */
@Entity
@Table(name = "empleado", uniqueConstraints = @UniqueConstraint(name = "UQ_empleado_codigo_empleado", columnNames = "codigo_empleado"))
@DiscriminatorValue("EMPLEADO")
@PrimaryKeyJoinColumn(name = "id", foreignKey = @ForeignKey(name = "FK_empleado_persona"))
public class EmpleadoJpa extends PersonaJpa {
    @Column(name = "codigo_empleado", nullable = false, length = 20)
    public String codigoEmpleado;

    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    @JoinColumn(name = "area_id", foreignKey = @ForeignKey(name = "FK_empleado_area"))
    public AreaEmpleadoJpa area;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "nivel_soporte_id", foreignKey = @ForeignKey(name = "FK_empleado_nivel_soporte"))
    public NivelSoporteJpa nivelSoporte;
}
