package edu.udistrital.ChibchaWeb.controlador;

import edu.udistrital.ChibchaWeb.controlador.puertos.PuertoCargarPago;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Cargo;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.EstadoCargo;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Pagador;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.TarjetaCredito;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.AlmacenDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ServicioPagos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.Sesion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ListadoPagadores;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoCargo;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.CargarPago;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ListarPagadores;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

/**
 * Controlador de PAG-002 ({@code CargarPagoPanel} y {@code FormularioCobroDialog}). El listado y el cobro van a la
 * Capa de Servicios (PostgreSQL); la pantalla trabaja con la copia de la GUI, que se busca por nombre de usuario (G5) y
 * se actualiza con el mismo resultado (G4). El valor sugerido es un cálculo de la pantalla y sigue en la GUI.
 *
 * @trace CU-PAG-002 DA-PAG-002
 */
public class CargarPagoControlador implements PuertoCargarPago {
    private final ListarPagadores listar;
    private final CargarPago cargar;
    private final AlmacenDatos almacen;
    private final ServicioPagos calculosGui;

    public CargarPagoControlador(ListarPagadores listar, CargarPago cargar, AlmacenDatos almacen,
                                 ServicioPagos calculosGui) {
        this.listar = Objects.requireNonNull(listar, "listar");
        this.cargar = Objects.requireNonNull(cargar, "cargar");
        this.almacen = Objects.requireNonNull(almacen, "almacen");
        this.calculosGui = Objects.requireNonNull(calculosGui, "calculosGui");
    }

    @Override
    public List<Pagador> pagadores() throws ExcepcionBaseDatos {
        ListadoPagadores listado = listar.ejecutar();
        if (listado.errorConexionBd()) {
            throw new ExcepcionBaseDatos(listado.mensaje());
        }
        List<Pagador> enLaGui = new ArrayList<>();
        for (ListadoPagadores.PagadorListado p : listado.pagadores()) {
            copiaEnLaGui(p.nombreUsuario()).ifPresent(copia -> {
                // El cupo de la copia es el de PostgreSQL (G3): la GUI lo reinicia en cada arranque.
                copia.getTarjetas().forEach(t -> {
                    BigDecimal cupo = p.cupoPorTarjeta().get(t.getNumero());
                    if (cupo != null) {
                        t.setCupoDisponible(cupo);
                    }
                });
                enLaGui.add(copia);
            });
        }
        return enLaGui;
    }

    private java.util.Optional<Pagador> copiaEnLaGui(String nombreUsuario) {
        return Stream.concat(almacen.clientes.stream(), almacen.distribuidores.stream())
                .filter(p -> p.getNombreUsuario().equalsIgnoreCase(nombreUsuario)).map(Pagador.class::cast).findFirst();
    }

    @Override
    public BigDecimal valorSugerido(Pagador p) {
        return calculosGui.valorSugerido(p);
    }

    /** @param cobrador nombre que muestra el formulario; quien cobra es la persona en sesión (G2) */
    @Override
    public Cargo cargarPago(Pagador pagador, TarjetaCredito tarjeta, BigDecimal monto, String motivo, String cobrador)
            throws ExcepcionBaseDatos, ExcepcionNegocio {
        String numero = tarjeta == null ? "" : tarjeta.getNumero();
        ResultadoCargo r = cargar.ejecutar(new CargarPago.Solicitud(pagador.getNombreUsuario(),
                Sesion.persona().getNombreUsuario(), numero, motivo, monto));
        return switch (r.codigo()) {
            case PAGO_APROBADO, PAGO_RECHAZADO -> reflejarEnLaGui(pagador, tarjeta, monto, motivo, r);
            case ERROR_CONEXION_BD -> throw new ExcepcionBaseDatos(r.mensaje());
            case DATOS_NO_VALIDOS -> throw new ExcepcionNegocio(r.mensaje());
        };
    }

    private Cargo reflejarEnLaGui(Pagador pagador, TarjetaCredito tarjeta, BigDecimal monto, String motivo,
                                  ResultadoCargo r) {
        boolean aprobado = r.codigo() == ResultadoCargo.Codigo.PAGO_APROBADO;
        TarjetaCredito cobrada = tarjeta != null ? tarjeta : pagador.getTarjetaPredeterminada();
        Cargo cargo = new Cargo(almacen.siguienteId(), LocalDateTime.now(), monto, motivo.trim(),
                aprobado ? EstadoCargo.APROBADO : EstadoCargo.RECHAZADO, r.codigoAutorizacion(), pagador, cobrada,
                Sesion.persona().getNombreCompleto());
        if (aprobado && cobrada != null && cobrada.getCupoDisponible() != null) {
            cobrada.setCupoDisponible(cobrada.getCupoDisponible().subtract(monto));
        }
        almacen.cargos.add(0, cargo);
        return cargo;
    }
}
