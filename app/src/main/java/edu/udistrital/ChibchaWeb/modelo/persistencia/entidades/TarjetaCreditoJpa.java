package edu.udistrital.ChibchaWeb.modelo.persistencia.entidades;

import jakarta.persistence.*;

/**
 * Fila de tarjeta_credito, a partir de ACC-004, el primer CU que guarda tarjetas; ACC-005 solo las lee. El número se
 * guarda en claro en la columna {@code numero}: el cifrado en reposo no está en el contrato ni en el modelo de dominio
 * (plan v16, punto 3). RNF-07 se cumple porque la tarjeta nunca se muestra completa en pantalla
 * ({@code TarjetaCredito.obtenerNumeroEnmascarado()}). Solo los datos que caen en el archivo de contingencia de ACC-004
 * quedan cifrados ({@code AlmacenContingenciaArchivo}).
 *
 * @trace dominio:TarjetaCredito
 */
@Entity
@Table(name = "tarjeta_credito")
public class TarjetaCreditoJpa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "pagador_id", foreignKey = @ForeignKey(name = "FK_tarjeta_credito_pagador"))
    public PersonaJpa pagador;

    @Column(nullable = false, length = 120)
    public String numero;

    @Column(name = "nombre_titular", nullable = false, length = 80)
    public String nombreTitular;

    @Column(name = "mes_vencimiento", nullable = false)
    public int mesVencimiento;

    @Column(name = "anio_vencimiento", nullable = false)
    public int anioVencimiento;

    @Column(name = "es_predeterminada", nullable = false)
    public boolean esPredeterminada;

    /** Cupo simulado de la franquicia (PAG-002, G3); null en filas anteriores = el cupo inicial. */
    @Column(name = "cupo_disponible", precision = 15, scale = 2)
    public java.math.BigDecimal cupoDisponible;

    @ManyToOne(optional = false, fetch = FetchType.EAGER)
    @JoinColumn(name = "franquicia_id", foreignKey = @ForeignKey(name = "FK_tarjeta_credito_franquicia"))
    public FranquiciaTarjetaJpa franquicia;
}
