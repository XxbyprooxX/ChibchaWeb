package edu.udistrital.ChibchaWeb.infrastructure.persistence.entidades;

import jakarta.persistence.*;

/**
 * Fila del catálogo periodo_pago (Modelo de Persistencia v15). Sin lógica: la traduce MapeadorJpa al dominio.
 *
 * @trace dominio:PeriodoPago
 */
@Entity
@Table(name = "periodo_pago")
public class PeriodoPagoJpa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(nullable = false, unique = true, length = 40)
    public String codigo;

    @Column(nullable = false, length = 120)
    public String nombre;

    @Column(nullable = false)
    public boolean activo = true;

    @Column(name = "numero_meses", nullable = false)
    public int numeroMeses;

    @Column(name = "porcentaje_descuento", nullable = false)
    public java.math.BigDecimal porcentajeDescuento;
}
