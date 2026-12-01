package edu.udistrital.ChibchaWeb.modelo.persistencia.entidades;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Tabla {@code cargo} del modelo relacional v15.
 *
 * @trace dominio:Cargo CU-PAG-002
 */
@Entity
@Table(name = "cargo")
public class CargoJpa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @Column(nullable = false)
    public LocalDateTime fecha;

    @Column(nullable = false, precision = 15, scale = 2)
    public BigDecimal monto;

    @Column(nullable = false, length = 300)
    public String motivo;

    /** EstadoCargo como texto. */
    @Column(nullable = false, length = 20)
    public String estado;

    @Column(name = "codigo_autorizacion", length = 30)
    public String codigoAutorizacion;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "pagador_id", foreignKey = @ForeignKey(name = "FK_cargo_pagador"))
    public PersonaJpa pagador;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "tarjeta_id", foreignKey = @ForeignKey(name = "FK_cargo_tarjeta"))
    public TarjetaCreditoJpa tarjeta;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "cobrador_id", foreignKey = @ForeignKey(name = "FK_cargo_cobrador"))
    public PersonaJpa cobrador;
}
