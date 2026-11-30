package edu.udistrital.ChibchaWeb.infrastructure.persistence.entidades;

import jakarta.persistence.*;

/**
 * Fila del catálogo categoria_distribuidor (Modelo de Persistencia v15). Sin lógica: la traduce MapeadorJpa al dominio.
 *
 * @trace dominio:CategoriaDistribuidor
 */
@Entity
@Table(name = "categoria_distribuidor")
public class CategoriaDistribuidorJpa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(nullable = false, unique = true, length = 40)
    public String codigo;

    @Column(nullable = false, length = 120)
    public String nombre;

    @Column(nullable = false)
    public boolean activo = true;

    @Column(name = "porcentaje_comision", nullable = false)
    public java.math.BigDecimal porcentajeComision;

    @Column(name = "ventas_activas_minimas", nullable = false)
    public int ventasActivasMinimas;

    @Column(name = "ventas_activas_maximas")
    public Integer ventasActivasMaximas;
}
