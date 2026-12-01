package edu.udistrital.ChibchaWeb.controlador.simulado;

import edu.udistrital.ChibchaWeb.controlador.puertos.*;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.*;

/** Implementa los puertos con los servicios simulados en memoria de chibchaweb-gui (transición, ADR-003). */
public final class ServiciosSimulados implements ServiciosPresentacion {
    @Override
    public PuertoCargarInterfaz cargarInterfaz() {
        return () -> AlmacenDatos.get().verificarConexion();
    }

    @Override
    public PuertoIniciarSesion iniciarSesion() {
        return new ServicioAutenticacion();
    }

    @Override
    public PuertoRecuperarContrasena recuperarContrasena() {
        return new ServicioAutenticacion();
    }

    @Override
    public PuertoVerificacionCorreo verificacionCorreo(String correo) {
        return new ServicioVerificacionCorreo(correo);
    }

    @Override
    public PuertoValidarDatos validarDatos() {
        return new ValidadorDatos();
    }

    @Override
    public PuertoCrearPerfil crearPerfil() {
        return new ServicioPerfiles();
    }

    @Override
    public PuertoModificarPerfilCliente modificarPerfilCliente() {
        return new ServicioPerfiles();
    }

    @Override
    public PuertoEliminarPerfilCliente eliminarPerfilCliente() {
        return new ServicioPerfiles();
    }

    @Override
    public PuertoOrdenarEliminacionPerfilCliente ordenarEliminacionPerfilCliente() {
        return new ServicioPerfiles();
    }

    @Override
    public PuertoCrearPerfilEmpleado crearPerfilEmpleado() {
        return new ServicioPerfiles();
    }

    @Override
    public PuertoModificarPerfilEmpleado modificarPerfilEmpleado() {
        return new ServicioPerfiles();
    }

    @Override
    public PuertoEliminarPerfilEmpleado eliminarPerfilEmpleado() {
        return new ServicioPerfiles();
    }

    @Override
    public PuertoListaDistribuidores listaDistribuidores() {
        return new ServicioPerfiles();
    }

    @Override
    public PuertoCrearPerfilDistribuidor crearPerfilDistribuidor() {
        return new ServicioPerfiles();
    }

    @Override
    public PuertoModificarPerfilDistribuidor modificarPerfilDistribuidor() {
        return new ServicioPerfiles();
    }

    @Override
    public PuertoEliminarPerfilDistribuidor eliminarPerfilDistribuidor() {
        return new ServicioPerfiles();
    }

    @Override
    public PuertoConsultas consultas() {
        return new ServicioConsultas();
    }

    @Override
    public PuertoHistorialCobros historialCobros() {
        return new ServicioPagos();
    }

    @Override
    public PuertoCargarPago cargarPago() {
        return new ServicioPagos();
    }

    @Override
    public PuertoSolicitudesDominio solicitudesDominio() {
        return new ServicioDominios();
    }

    @Override
    public PuertoSolicitarRegistroDominio solicitarRegistroDominio() {
        return new ServicioDominios();
    }

    @Override
    public PuertoTransferirDominio transferirDominio() {
        return new ServicioDominios();
    }

    @Override
    public PuertoGenerarTicket generarTicket() {
        return new ServicioSoporte();
    }

    @Override
    public PuertoConsultarTickets consultarTickets() {
        return new ServicioSoporte();
    }

    @Override
    public PuertoEscalarTicket escalarTicket() {
        return new ServicioSoporte();
    }

    @Override
    public PuertoResolverTicket resolverTicket() {
        return new ServicioSoporte();
    }

    @Override
    public PuertoComisiones comisiones() {
        return new ServicioComisiones();
    }

    @Override
    public PuertoMigracion migracion() {
        return new ServicioMigracion();
    }

    @Override
    public PuertoCatalogos catalogos() {
        return new AlmacenSimulado();
    }

    @Override
    public PuertoResumen resumen() {
        return new AlmacenSimulado();
    }
}
