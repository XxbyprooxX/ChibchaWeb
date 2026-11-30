package edu.udistrital.ChibchaWeb.presentation.simulado.servicio;

import edu.udistrital.ChibchaWeb.presentation.puertos.*;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.*;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.List;
import java.util.logging.Logger;
import java.util.stream.Collectors;

/** DIST-005 Generar cheque, DIST-006 Calcular comisión y DIST-007 Clasificar distribuidor.
 * <p>Fuera de alcance (contrato_casos_de_uso.pdf, cláusula segunda: DIST-005, DIST-006, DIST-007). Se conserva sin cambios con su servicio simulado (ADR-003).
 */
public class ServicioComisiones implements PuertoComisiones {
    public static final class DetalleComision {
        public final Distribuidor distribuidor;
        public final CategoriaDistribuidor categoria;
        public final int ventasActivas;
        public final BigDecimal totalVentas;
        public final BigDecimal porcentaje;
        public final BigDecimal comision;

        DetalleComision(Distribuidor distribuidor, CategoriaDistribuidor categoria, int ventasActivas,
                        BigDecimal totalVentas, BigDecimal porcentaje, BigDecimal comision) {
            this.distribuidor = distribuidor;
            this.categoria = categoria;
            this.ventasActivas = ventasActivas;
            this.totalVentas = totalVentas;
            this.porcentaje = porcentaje;
            this.comision = comision;
        }
    }

    private static final Logger LOG = Logger.getLogger(ServicioComisiones.class.getName());
    private final AlmacenDatos almacen = AlmacenDatos.get();

    public List<Venta> ventasActivas(Distribuidor d) {
        return d.getVentas().stream().filter(v -> v.getEstado() == EstadoVenta.ACTIVA).collect(Collectors.toList());
    }

    /** DIST-007: ventas activas <= 100 → Básico; en otro caso → Premium. */
    public CategoriaDistribuidor clasificar(Distribuidor d) throws ExcepcionBaseDatos {
        almacen.verificarConexion();
        int activas = ventasActivas(d).size();
        CategoriaDistribuidor cat = almacen.categorias.stream().filter(c -> c.aplicaPara(activas)).findFirst()
                .orElse(almacen.categoria("BASICO"));
        d.setCategoria(cat);
        return cat;
    }

    /** DIST-006: suma de ventas activas multiplicada por el porcentaje de la categoría. */
    public DetalleComision calcular(Distribuidor d) throws ExcepcionBaseDatos {
        CategoriaDistribuidor cat = clasificar(d);
        List<Venta> activas = ventasActivas(d);
        BigDecimal total = activas.stream().map(Venta::getValor).reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal comision = total.multiply(cat.getPorcentajeComision())
                .divide(BigDecimal.valueOf(100), 0, RoundingMode.HALF_UP);
        return new DetalleComision(d, cat, activas.size(), total, cat.getPorcentajeComision(), comision);
    }

    public ChequeComision generarCheque(DetalleComision det) throws ExcepcionBaseDatos, ExcepcionNegocio {
        almacen.verificarConexion();
        if (det.comision.signum() <= 0) {
            throw new ExcepcionNegocio("El distribuidor no tiene ventas activas; no hay comisión por pagar.");
        }
        ChequeComision ch = new ChequeComision(almacen.siguienteNumeroCheque(), LocalDate.now(), det.comision,
                det.porcentaje, det.totalVentas, det.ventasActivas, det.distribuidor, det.categoria);
        almacen.cheques.add(ch);
        try {
            NotificadorCorreo.enviar(det.distribuidor.getCorreo(), "Pago de comisión ChibchaWeb",
                    "Se generó el cheque " + ch.getNumero() + " por valor de " + Formatos.moneda(ch.getValor()));
        } catch (ExcepcionRed e) {
            LOG.warning("No se pudo notificar el cheque " + ch.getNumero() + ": " + e.getMessage());
        }
        return ch;
    }

    public List<ChequeComision> cheques(Distribuidor d) {
        return almacen.cheques.stream().filter(c -> c.getBeneficiario() == d).collect(Collectors.toList());
    }
}
