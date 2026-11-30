package edu.udistrital.ChibchaWeb.infrastructure.persistence.entidades;

import jakarta.persistence.*;

/**
 * Fila del catálogo plan_hosting (Modelo de Persistencia v15). Sin lógica: la traduce MapeadorJpa al dominio.
 *
 * @trace dominio:PlanHosting
 */
@Entity
@Table(name = "plan_hosting")
public class PlanHostingJpa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(nullable = false, unique = true, length = 40)
    public String codigo;

    @Column(nullable = false, length = 120)
    public String nombre;

    @Column(nullable = false)
    public boolean activo = true;

    @Column(name = "precio_mensual", nullable = false)
    public java.math.BigDecimal precioMensual;
}
