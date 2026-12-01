package edu.udistrital.ChibchaWeb.modelo.persistencia.entidades;

import jakarta.persistence.*;

import java.time.LocalDate;

/**
 * Fila de dominio, parte del cliente (DOM-002 «Guardar dominio registrado en el almacén Cliente»).
 *
 * @trace dominio:Dominio CU-DOM-002
 */
@Entity
@Table(name = "dominio")
public class DominioJpa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id", foreignKey = @ForeignKey(name = "FK_dominio_cliente"))
    public ClienteJpa cliente;

    @Column(nullable = false, length = 120)
    public String url;

    @Column(name = "fecha_registro", nullable = false)
    public LocalDate fechaRegistro;

    @Column(name = "fecha_vencimiento")
    public LocalDate fechaVencimiento;

    /** TipoSolicitudDominio como texto. */
    @Column(nullable = false, length = 20)
    public String origen;
}
