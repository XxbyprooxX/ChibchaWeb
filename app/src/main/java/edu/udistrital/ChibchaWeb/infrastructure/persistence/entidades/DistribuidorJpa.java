package edu.udistrital.ChibchaWeb.infrastructure.persistence.entidades;

import jakarta.persistence.*;

/**
 * Fila de distribuidor (JOINED con persona).
 *
 * @trace dominio:Distribuidor
 */
@Entity
@Table(name = "distribuidor", uniqueConstraints = @UniqueConstraint(name = "UQ_distribuidor_codigo_distribuidor", columnNames = "codigo_distribuidor"))
@DiscriminatorValue("DISTRIBUIDOR")
@PrimaryKeyJoinColumn(name = "id", foreignKey = @ForeignKey(name = "FK_distribuidor_persona"))
public class DistribuidorJpa extends PersonaJpa {
    @Column(name = "codigo_distribuidor", nullable = false, length = 20)
    public String codigoDistribuidor;

    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    @JoinColumn(name = "categoria_id", foreignKey = @ForeignKey(name = "FK_distribuidor_categoria"))
    public CategoriaDistribuidorJpa categoria;
}
