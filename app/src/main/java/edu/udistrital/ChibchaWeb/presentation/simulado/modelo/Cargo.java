package edu.udistrital.ChibchaWeb.presentation.simulado.modelo;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Cargo {
    private final long id;
    private final LocalDateTime fecha;
    private final BigDecimal monto;
    private final String motivo;
    private final EstadoCargo estado;
    private final String codigoAutorizacion;
    private final Pagador pagador;
    private final TarjetaCredito tarjeta;
    private final String cobrador;

    public Cargo(long id, LocalDateTime fecha, BigDecimal monto, String motivo, EstadoCargo estado,
                 String codigoAutorizacion, Pagador pagador, TarjetaCredito tarjeta, String cobrador) {
        this.id = id;
        this.fecha = fecha;
        this.monto = monto;
        this.motivo = motivo;
        this.estado = estado;
        this.codigoAutorizacion = codigoAutorizacion;
        this.pagador = pagador;
        this.tarjeta = tarjeta;
        this.cobrador = cobrador;
    }

    public long getId() { return id; }
    public LocalDateTime getFecha() { return fecha; }
    public BigDecimal getMonto() { return monto; }
    public String getMotivo() { return motivo; }
    public EstadoCargo getEstado() { return estado; }
    public String getCodigoAutorizacion() { return codigoAutorizacion; }
    public Pagador getPagador() { return pagador; }
    public TarjetaCredito getTarjeta() { return tarjeta; }
    public String getCobrador() { return cobrador; }
}
