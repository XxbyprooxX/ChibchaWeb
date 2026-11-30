package edu.udistrital.ChibchaWeb.presentation.simulado.servicio;

import edu.udistrital.ChibchaWeb.presentation.puertos.PuertoCatalogos;
import edu.udistrital.ChibchaWeb.presentation.puertos.PuertoResumen;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.*;

import java.util.List;

/** Expone las listas del almacén en memoria a través de los puertos de la interfaz (transición, ADR-003). */
public final class AlmacenSimulado implements PuertoCatalogos, PuertoResumen {
    private final AlmacenDatos almacen = AlmacenDatos.get();

    @Override
    public List<TipoIdentificacion> tiposIdentificacion() {
        return almacen.tiposIdentificacion;
    }

    @Override
    public List<PlanHosting> planes() {
        return almacen.planes;
    }

    @Override
    public List<PeriodoPago> periodos() {
        return almacen.periodos;
    }

    @Override
    public List<FranquiciaTarjeta> franquicias() {
        return almacen.franquicias;
    }

    @Override
    public List<AreaEmpleado> areas() {
        return almacen.areas;
    }

    @Override
    public List<CategoriaDistribuidor> categorias() {
        return almacen.categorias;
    }

    @Override
    public List<NivelSoporte> niveles() {
        return almacen.niveles;
    }

    @Override
    public List<Cliente> clientes() {
        return almacen.clientes;
    }

    @Override
    public List<Empleado> empleados() {
        return almacen.empleados;
    }

    @Override
    public List<Distribuidor> distribuidores() {
        return almacen.distribuidores;
    }

    @Override
    public List<SolicitudEliminacion> solicitudesEliminacion() {
        return almacen.solicitudesEliminacion;
    }

    @Override
    public List<Cargo> cargos() {
        return almacen.cargos;
    }

    @Override
    public List<ChequeComision> cheques() {
        return almacen.cheques;
    }

    @Override
    public List<Ticket> tickets() {
        return almacen.tickets;
    }
}
