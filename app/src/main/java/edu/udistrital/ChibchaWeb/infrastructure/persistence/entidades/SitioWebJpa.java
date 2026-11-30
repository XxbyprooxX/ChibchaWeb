package edu.udistrital.ChibchaWeb.infrastructure.persistence.entidades;

import jakarta.persistence.*;

/**
 * Fila de sitio_web con su plan [1] y periodo de pago [1].
 *
 * @trace dominio:SitioWeb
 */
@Entity
@Table(name = "sitio_web")
public class SitioWebJpa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id", foreignKey = @ForeignKey(name = "FK_sitio_web_cliente"))
    public ClienteJpa cliente;

    @Column(nullable = false, length = 120)
    public String nombre;

    @Column(nullable = false)
    public boolean activo = true;

    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    @JoinColumn(name = "plan_id", foreignKey = @ForeignKey(name = "FK_sitio_web_plan"))
    public PlanHostingJpa plan;

    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    @JoinColumn(name = "periodo_pago_id", foreignKey = @ForeignKey(name = "FK_sitio_web_periodo_pago"))
    public PeriodoPagoJpa periodoPago;
}
