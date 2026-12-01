package edu.udistrital.ChibchaWeb.modelo.dominio.entities;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Optional;

/**
 * Cargo de pago aplicado a la tarjeta de un Pagador (cliente: hosting, RF-16; distribuidor: cobro, RF-17) y enviado a
 * la franquicia (simulada). Registra quién hizo el cobro.
 *
 * @trace dominio:Cargo CU-PAG-002
 */
public class Cargo extends EntidadBase {
    private final LocalDateTime fecha;
    private final BigDecimal monto;
    private final String motivo;
    private final Pagador pagador;
    private final TarjetaCredito tarjeta;
    private final Persona cobrador;
    private EstadoCargo estado;
    private String codigoAutorizacion;

    public Cargo(Long id, LocalDateTime fecha, BigDecimal monto, String motivo, Pagador pagador,
                 TarjetaCredito tarjeta, Persona cobrador) {
        this(id, fecha, monto, motivo, pagador, tarjeta, cobrador, EstadoCargo.PENDIENTE, null);
    }

    /** Reconstitución desde la base de datos. */
    public Cargo(Long id, LocalDateTime fecha, BigDecimal monto, String motivo, Pagador pagador,
                 TarjetaCredito tarjeta, Persona cobrador, EstadoCargo estado, String codigoAutorizacion) {
        super(id);
        this.fecha = Objects.requireNonNull(fecha, "fecha");
        this.monto = Objects.requireNonNull(monto, "monto");
        this.motivo = Objects.requireNonNullElse(motivo, "").trim();
        this.pagador = Objects.requireNonNull(pagador, "pagador");
        this.tarjeta = Objects.requireNonNull(tarjeta, "tarjeta");
        this.cobrador = Objects.requireNonNull(cobrador, "cobrador");
        this.estado = Objects.requireNonNull(estado, "estado");
        this.codigoAutorizacion = codigoAutorizacion;
    }

    /** Verifica que el monto sea mayor que cero. */
    public boolean validarMonto() {
        return monto.signum() > 0;
    }

    /** Cambia el estado a APROBADO con el código que devolvió la franquicia. */
    public void aprobar(String codigoAutorizacion) {
        this.codigoAutorizacion = Objects.requireNonNull(codigoAutorizacion, "codigoAutorizacion");
        this.estado = EstadoCargo.APROBADO;
    }

    /** Cambia el estado a RECHAZADO. */
    public void rechazar() {
        this.codigoAutorizacion = null;
        this.estado = EstadoCargo.RECHAZADO;
    }

    public boolean estaAprobado() {
        return estado == EstadoCargo.APROBADO;
    }

    public LocalDateTime fecha() {
        return fecha;
    }

    public BigDecimal monto() {
        return monto;
    }

    public String motivo() {
        return motivo;
    }

    public Pagador pagador() {
        return pagador;
    }

    public TarjetaCredito tarjeta() {
        return tarjeta;
    }

    public Persona cobrador() {
        return cobrador;
    }

    public EstadoCargo estado() {
        return estado;
    }

    public Optional<String> codigoAutorizacion() {
        return Optional.ofNullable(codigoAutorizacion);
    }
}
