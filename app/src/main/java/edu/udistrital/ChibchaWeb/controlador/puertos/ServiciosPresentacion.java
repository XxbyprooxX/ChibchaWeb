package edu.udistrital.ChibchaWeb.controlador.puertos;

/**
 * Fábrica de los puertos que usan las pantallas (ADR-003). La implementa el composition root.
 * Cada llamada entrega una instancia nueva, como cuando cada pantalla creaba su propio servicio.
 */
public interface ServiciosPresentacion {
    PuertoCargarInterfaz cargarInterfaz();
    PuertoIniciarSesion iniciarSesion();
    PuertoRecuperarContrasena recuperarContrasena();
    PuertoVerificacionCorreo verificacionCorreo(String correo);
    PuertoValidarDatos validarDatos();
    PuertoCrearPerfil crearPerfil();
    PuertoModificarPerfilCliente modificarPerfilCliente();
    PuertoEliminarPerfilCliente eliminarPerfilCliente();
    PuertoOrdenarEliminacionPerfilCliente ordenarEliminacionPerfilCliente();
    PuertoCrearPerfilEmpleado crearPerfilEmpleado();
    PuertoModificarPerfilEmpleado modificarPerfilEmpleado();
    PuertoEliminarPerfilEmpleado eliminarPerfilEmpleado();
    PuertoListaDistribuidores listaDistribuidores();
    PuertoCrearPerfilDistribuidor crearPerfilDistribuidor();
    PuertoModificarPerfilDistribuidor modificarPerfilDistribuidor();
    PuertoEliminarPerfilDistribuidor eliminarPerfilDistribuidor();
    PuertoConsultas consultas();
    PuertoHistorialCobros historialCobros();
    PuertoCargarPago cargarPago();
    PuertoSolicitudesDominio solicitudesDominio();
    PuertoSolicitarRegistroDominio solicitarRegistroDominio();
    PuertoTransferirDominio transferirDominio();
    PuertoGenerarTicket generarTicket();
    PuertoConsultarTickets consultarTickets();
    PuertoEscalarTicket escalarTicket();
    PuertoResolverTicket resolverTicket();
    PuertoComisiones comisiones();
    PuertoMigracion migracion();
    PuertoCatalogos catalogos();
    PuertoResumen resumen();
}
