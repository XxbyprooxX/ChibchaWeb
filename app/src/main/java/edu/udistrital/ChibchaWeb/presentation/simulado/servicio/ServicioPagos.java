package edu.udistrital.ChibchaWeb.presentation.simulado.servicio;

import edu.udistrital.ChibchaWeb.presentation.puertos.*;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/** PAG-002 Cargar pago a tarjeta de crédito (franquicia simulada) y registro de cobros (RF-16, RF-17). */
public class ServicioPagos implements PuertoHistorialCobros, PuertoCargarPago {
    private final AlmacenDatos almacen = AlmacenDatos.get();

    public List<Pagador> pagadores() throws ExcepcionBaseDatos {
        almacen.verificarConexion();
        List<Pagador> lista = new ArrayList<>(almacen.clientes);
        lista.addAll(almacen.distribuidores);
        return lista;
    }

    /** Simula el envío del cargo al SimuladorFranquicia: rechaza si no hay cupo o aleatoriamente (8 %). */
    public Cargo cargarPago(Pagador pagador, TarjetaCredito tarjeta, BigDecimal monto, String motivo, String cobrador)
            throws ExcepcionBaseDatos, ExcepcionNegocio {
        if (tarjeta == null) {
            throw new ExcepcionNegocio("La persona seleccionada no tiene una tarjeta de crédito registrada.");
        }
        if (monto == null || monto.signum() <= 0) {
            throw new ExcepcionNegocio("El monto debe ser mayor que cero.");
        }
        if (motivo == null || motivo.isBlank()) {
            throw new ExcepcionNegocio("Indique la razón o motivo del cobro.");
        }
        almacen.verificarConexion();
        boolean aprobado = tarjeta.getCupoDisponible().compareTo(monto) >= 0 && Seguridad.aleatorio() > 0.08;
        Cargo cargo = new Cargo(almacen.siguienteId(), LocalDateTime.now(), monto, motivo.trim(),
                aprobado ? EstadoCargo.APROBADO : EstadoCargo.RECHAZADO,
                aprobado ? "AUT-" + Seguridad.codigoNumerico(6) : "", pagador, tarjeta, cobrador);
        if (aprobado) {
            tarjeta.setCupoDisponible(tarjeta.getCupoDisponible().subtract(monto));
        }
        almacen.cargos.add(0, cargo);
        return cargo;
    }

    public List<Cargo> cargos() throws ExcepcionBaseDatos {
        almacen.verificarConexion();
        if (Sesion.rol() == Rol.DISTRIBUIDOR) {
            return almacen.cargos.stream().filter(c -> c.getPagador() == Sesion.persona()
                    || c.getCobrador().equals(Sesion.persona().getNombreCompleto())).collect(Collectors.toList());
        }
        return List.copyOf(almacen.cargos);
    }

    public BigDecimal valorSugerido(Pagador p) {
        if (p instanceof Cliente c && c.getPlan() != null && c.getPeriodoPago() != null) {
            BigDecimal bruto = c.getPlan().getPrecioMensual().multiply(BigDecimal.valueOf(c.getPeriodoPago().getNumeroMeses()));
            BigDecimal descuento = bruto.multiply(c.getPeriodoPago().getPorcentajeDescuento()).divide(BigDecimal.valueOf(100));
            return bruto.subtract(descuento).setScale(0, java.math.RoundingMode.HALF_UP);
        }
        return new BigDecimal("150000");
    }
}
