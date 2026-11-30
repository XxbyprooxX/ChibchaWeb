package edu.udistrital.ChibchaWeb.presentation.controllers;

import edu.udistrital.ChibchaWeb.presentation.puertos.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Cliente;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.DatosPerfil;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Persona;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.ResultadoValidacion;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Rol;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionBaseDatos;

import java.util.Objects;
import java.util.function.Function;

/**
 * Fábrica de puertos de la migración (ADR-003): los CU ya migrados van a la Capa de Servicios real y el resto sigue
 * en los servicios simulados. Hoy: ACC-005 Validar Datos, también cuando lo incluyen ACC-004 y CLI-002 (EMP-002/003 y
 * DIST-002/003 lo piden directamente con {@link #validarDatos()}), ACC-002 Iniciar Sesión y ACC-006 Realizar
 * Autenticación en Dos Pasos (un controlador por diálogo de verificación).
 *
 * @trace CU-ACC-005 CU-ACC-002 CU-ACC-006
 */
public class ServiciosConCasosDeUso implements ServiciosPresentacion {
    private final ServiciosPresentacion simulados;
    private final PuertoValidarDatos validarDatos;
    private final PuertoIniciarSesion iniciarSesion;
    private final Function<String, PuertoVerificacionCorreo> verificacionCorreo;

    public ServiciosConCasosDeUso(ServiciosPresentacion simulados, PuertoValidarDatos validarDatos,
                                  PuertoIniciarSesion iniciarSesion,
                                  Function<String, PuertoVerificacionCorreo> verificacionCorreo) {
        this.simulados = Objects.requireNonNull(simulados, "simulados");
        this.validarDatos = Objects.requireNonNull(validarDatos, "validarDatos");
        this.iniciarSesion = Objects.requireNonNull(iniciarSesion, "iniciarSesion");
        this.verificacionCorreo = Objects.requireNonNull(verificacionCorreo, "verificacionCorreo");
    }

    /** ACC-002 Iniciar Sesión con el caso de uso real (autenticación y módulos según el Rol). */
    @Override
    public PuertoIniciarSesion iniciarSesion() {
        return iniciarSesion;
    }

    @Override
    public PuertoValidarDatos validarDatos() {
        return validarDatos;
    }

    /** ACC-004 incluye ACC-005: valida con el caso de uso real; crear el cliente sigue simulado hasta migrar ACC-004. */
    @Override
    public PuertoCrearPerfil crearPerfil() {
        PuertoCrearPerfil simulado = simulados.crearPerfil();
        return new PuertoCrearPerfil() {
            @Override
            public ResultadoValidacion validar(DatosPerfil datos, Rol rol, Persona excluir) {
                return validarDatos.validar(datos, rol, excluir);
            }

            @Override
            public Cliente crearCliente(DatosPerfil d) throws ExcepcionBaseDatos {
                return simulado.crearCliente(d);
            }
        };
    }

    /** CLI-002 incluye ACC-005: igual que {@link #crearPerfil()}. */
    @Override
    public PuertoModificarPerfilCliente modificarPerfilCliente() {
        PuertoModificarPerfilCliente simulado = simulados.modificarPerfilCliente();
        return new PuertoModificarPerfilCliente() {
            @Override
            public ResultadoValidacion validar(DatosPerfil datos, Rol rol, Persona excluir) {
                return validarDatos.validar(datos, rol, excluir);
            }

            @Override
            public void actualizarCliente(Cliente c, DatosPerfil d) throws ExcepcionBaseDatos {
                simulado.actualizarCliente(c, d);
            }
        };
    }

    // ---------------------------------------------------------------- todavía simulados
    @Override public PuertoRecuperarContrasena recuperarContrasena() { return simulados.recuperarContrasena(); }
    @Override public PuertoVerificacionCorreo verificacionCorreo(String correo) { return verificacionCorreo.apply(correo); }
    @Override public PuertoEliminarPerfilCliente eliminarPerfilCliente() { return simulados.eliminarPerfilCliente(); }
    @Override public PuertoOrdenarEliminacionPerfilCliente ordenarEliminacionPerfilCliente() { return simulados.ordenarEliminacionPerfilCliente(); }
    @Override public PuertoCrearPerfilEmpleado crearPerfilEmpleado() { return simulados.crearPerfilEmpleado(); }
    @Override public PuertoModificarPerfilEmpleado modificarPerfilEmpleado() { return simulados.modificarPerfilEmpleado(); }
    @Override public PuertoEliminarPerfilEmpleado eliminarPerfilEmpleado() { return simulados.eliminarPerfilEmpleado(); }
    @Override public PuertoListaDistribuidores listaDistribuidores() { return simulados.listaDistribuidores(); }
    @Override public PuertoCrearPerfilDistribuidor crearPerfilDistribuidor() { return simulados.crearPerfilDistribuidor(); }
    @Override public PuertoModificarPerfilDistribuidor modificarPerfilDistribuidor() { return simulados.modificarPerfilDistribuidor(); }
    @Override public PuertoEliminarPerfilDistribuidor eliminarPerfilDistribuidor() { return simulados.eliminarPerfilDistribuidor(); }
    @Override public PuertoConsultas consultas() { return simulados.consultas(); }
    @Override public PuertoHistorialCobros historialCobros() { return simulados.historialCobros(); }
    @Override public PuertoCargarPago cargarPago() { return simulados.cargarPago(); }
    @Override public PuertoSolicitudesDominio solicitudesDominio() { return simulados.solicitudesDominio(); }
    @Override public PuertoSolicitarRegistroDominio solicitarRegistroDominio() { return simulados.solicitarRegistroDominio(); }
    @Override public PuertoTransferirDominio transferirDominio() { return simulados.transferirDominio(); }
    @Override public PuertoGenerarTicket generarTicket() { return simulados.generarTicket(); }
    @Override public PuertoConsultarTickets consultarTickets() { return simulados.consultarTickets(); }
    @Override public PuertoEscalarTicket escalarTicket() { return simulados.escalarTicket(); }
    @Override public PuertoResolverTicket resolverTicket() { return simulados.resolverTicket(); }
    @Override public PuertoComisiones comisiones() { return simulados.comisiones(); }
    @Override public PuertoMigracion migracion() { return simulados.migracion(); }
    @Override public PuertoCatalogos catalogos() { return simulados.catalogos(); }
    @Override public PuertoResumen resumen() { return simulados.resumen(); }
}
