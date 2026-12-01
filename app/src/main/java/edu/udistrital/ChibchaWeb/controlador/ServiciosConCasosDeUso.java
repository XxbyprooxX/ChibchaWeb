package edu.udistrital.ChibchaWeb.controlador;

import edu.udistrital.ChibchaWeb.controlador.puertos.*;

import java.util.Objects;
import java.util.function.Function;
import java.util.function.Supplier;

/**
 * Fábrica de puertos de la migración (ADR-003): los CU ya migrados van a la Capa de Servicios real y el resto sigue
 * en los servicios simulados. Hoy: ACC-005 Validar Datos, también cuando lo incluyen ACC-004 y CLI-002 (EMP-002/003 y
 * DIST-002/003 lo piden directamente con {@link #validarDatos()}), ACC-002 Iniciar Sesión y ACC-006 Realizar
 * Autenticación en Dos Pasos (un controlador por diálogo de verificación), ACC-004 Crear Perfil y ACC-003 Recuperar
 * Contraseña (un controlador por formulario de recuperación), ACC-001 Cargar Interfaz y CLI-003/CLI-004 (solicitudes
 * de eliminación).
 *
 * @trace CU-ACC-005 CU-ACC-002 CU-ACC-006 CU-ACC-004 CU-ACC-003 CU-ACC-001 CU-CLI-003 CU-CLI-004 CU-CLI-002 CU-EMP-002 CU-EMP-003 CU-EMP-004 CU-DIST-002 CU-DIST-003 CU-DIST-004 CU-CONS-002 CU-CONS-003 CU-CONS-004
 */
public class ServiciosConCasosDeUso implements ServiciosPresentacion {
    private final ServiciosPresentacion simulados;
    private final PuertoValidarDatos validarDatos;
    private final PuertoIniciarSesion iniciarSesion;
    private final Function<String, PuertoVerificacionCorreo> verificacionCorreo;
    private final Supplier<PuertoCrearPerfil> crearPerfil;
    private final Supplier<PuertoRecuperarContrasena> recuperarContrasena;
    private final PuertoCargarInterfaz cargarInterfaz;
    private final Supplier<PuertoOrdenarEliminacionPerfilCliente> ordenarEliminacion;
    private final Supplier<PuertoEliminarPerfilCliente> eliminarPerfil;
    private final PuertoModificarPerfilCliente modificarPerfil;
    private final ControladoresEmpleados empleados;
    private final ControladoresDistribuidores distribuidores;
    private final Supplier<PuertoConsultas> consultas;
    private final Supplier<PuertoSolicitarRegistroDominio> solicitarRegistroDominio;
    private final Supplier<PuertoCargarPago> cargarPago;
    private final SoporteControlador soporte;

    /** Puertos de DIST-002, DIST-003 y DIST-004 con los casos de uso reales. */
    public record ControladoresDistribuidores(PuertoCrearPerfilDistribuidor crear,
                                              PuertoModificarPerfilDistribuidor modificar,
                                              PuertoEliminarPerfilDistribuidor eliminar) {
        public ControladoresDistribuidores {
            Objects.requireNonNull(crear, "crear");
            Objects.requireNonNull(modificar, "modificar");
            Objects.requireNonNull(eliminar, "eliminar");
        }
    }

    /** Puertos de EMP-002, EMP-003 y EMP-004 con los casos de uso reales. */
    public record ControladoresEmpleados(PuertoCrearPerfilEmpleado crear, PuertoModificarPerfilEmpleado modificar,
                                         PuertoEliminarPerfilEmpleado eliminar) {
        public ControladoresEmpleados {
            Objects.requireNonNull(crear, "crear");
            Objects.requireNonNull(modificar, "modificar");
            Objects.requireNonNull(eliminar, "eliminar");
        }
    }

    public ServiciosConCasosDeUso(ServiciosPresentacion simulados, PuertoValidarDatos validarDatos,
                                  PuertoIniciarSesion iniciarSesion,
                                  Function<String, PuertoVerificacionCorreo> verificacionCorreo,
                                  Supplier<PuertoCrearPerfil> crearPerfil,
                                  Supplier<PuertoRecuperarContrasena> recuperarContrasena,
                                  PuertoCargarInterfaz cargarInterfaz,
                                  Supplier<PuertoOrdenarEliminacionPerfilCliente> ordenarEliminacion,
                                  Supplier<PuertoEliminarPerfilCliente> eliminarPerfil,
                                  java.util.function.Function<PuertoValidarDatos, PuertoModificarPerfilCliente> modificarPerfil,
                                  ControladoresEmpleados empleados, ControladoresDistribuidores distribuidores,
                                  Supplier<PuertoConsultas> consultas,
                                  Supplier<PuertoSolicitarRegistroDominio> solicitarRegistroDominio,
                                  Supplier<PuertoCargarPago> cargarPago, SoporteControlador soporte) {
        this.simulados = Objects.requireNonNull(simulados, "simulados");
        this.validarDatos = Objects.requireNonNull(validarDatos, "validarDatos");
        this.iniciarSesion = Objects.requireNonNull(iniciarSesion, "iniciarSesion");
        this.verificacionCorreo = Objects.requireNonNull(verificacionCorreo, "verificacionCorreo");
        this.crearPerfil = Objects.requireNonNull(crearPerfil, "crearPerfil");
        this.recuperarContrasena = Objects.requireNonNull(recuperarContrasena, "recuperarContrasena");
        this.cargarInterfaz = Objects.requireNonNull(cargarInterfaz, "cargarInterfaz");
        this.ordenarEliminacion = Objects.requireNonNull(ordenarEliminacion, "ordenarEliminacion");
        this.eliminarPerfil = Objects.requireNonNull(eliminarPerfil, "eliminarPerfil");
        this.modificarPerfil = Objects.requireNonNull(modificarPerfil, "modificarPerfil").apply(validarDatos);
        this.empleados = Objects.requireNonNull(empleados, "empleados");
        this.distribuidores = Objects.requireNonNull(distribuidores, "distribuidores");
        this.consultas = Objects.requireNonNull(consultas, "consultas");
        this.solicitarRegistroDominio = Objects.requireNonNull(solicitarRegistroDominio, "solicitarRegistroDominio");
        this.cargarPago = Objects.requireNonNull(cargarPago, "cargarPago");
        this.soporte = Objects.requireNonNull(soporte, "soporte");
    }

    /** ACC-001 Cargar Interfaz con el caso de uso real (datos iniciales de la empresa en PostgreSQL). */
    @Override
    public PuertoCargarInterfaz cargarInterfaz() {
        return cargarInterfaz;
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

    /** ACC-004 Crear Perfil con los casos de uso reales (incluye ACC-005; ACC-006 por {@link #verificacionCorreo}). */
    @Override
    public PuertoCrearPerfil crearPerfil() {
        return crearPerfil.get();
    }

    /** ACC-003 Recuperar Contraseña con los casos de uso reales; cada formulario recibe su propio controlador. */
    @Override
    public PuertoRecuperarContrasena recuperarContrasena() {
        return recuperarContrasena.get();
    }

    /** CLI-003 Eliminar Perfil Cliente (Administrador) con los casos de uso reales. */
    @Override
    public PuertoEliminarPerfilCliente eliminarPerfilCliente() {
        return eliminarPerfil.get();
    }

    /** CLI-004 Ordenar Eliminación de Perfil con el caso de uso real. */
    @Override
    public PuertoOrdenarEliminacionPerfilCliente ordenarEliminacionPerfilCliente() {
        return ordenarEliminacion.get();
    }

    /** EMP-002 Crear Perfil Empleado con el caso de uso real (incluye ACC-005). */
    @Override
    public PuertoCrearPerfilEmpleado crearPerfilEmpleado() {
        return empleados.crear();
    }

    /** EMP-003 Modificar Perfil Empleado con el caso de uso real (incluye ACC-005). */
    @Override
    public PuertoModificarPerfilEmpleado modificarPerfilEmpleado() {
        return empleados.modificar();
    }

    /** EMP-004 Eliminar Perfil Empleado con el caso de uso real. */
    @Override
    public PuertoEliminarPerfilEmpleado eliminarPerfilEmpleado() {
        return empleados.eliminar();
    }

    /** CONS-002/003/004 con el Proxy de protección y el servicio real de consultas (PostgreSQL). */
    @Override
    public PuertoConsultas consultas() {
        return consultas.get();
    }

    /** DIST-002 Crear Perfil Distribuidor con el caso de uso real (incluye ACC-005). */
    @Override
    public PuertoCrearPerfilDistribuidor crearPerfilDistribuidor() {
        return distribuidores.crear();
    }

    /** DIST-003 Modificar Perfil Distribuidor con el caso de uso real (incluye ACC-005). */
    @Override
    public PuertoModificarPerfilDistribuidor modificarPerfilDistribuidor() {
        return distribuidores.modificar();
    }

    /** DIST-004 Eliminar Perfil Distribuidor con el caso de uso real. */
    @Override
    public PuertoEliminarPerfilDistribuidor eliminarPerfilDistribuidor() {
        return distribuidores.eliminar();
    }

    /** CLI-002 Modificar Perfil Cliente con el caso de uso real (incluye ACC-005). */
    @Override
    public PuertoModificarPerfilCliente modificarPerfilCliente() {
        return modificarPerfil;
    }

    // ---------------------------------------------------------------- todavía simulados
    @Override public PuertoVerificacionCorreo verificacionCorreo(String correo) { return verificacionCorreo.apply(correo); }
    @Override public PuertoListaDistribuidores listaDistribuidores() { return simulados.listaDistribuidores(); }
    @Override public PuertoHistorialCobros historialCobros() { return simulados.historialCobros(); }
    /** PAG-002 con el caso de uso real: cargo en PostgreSQL y franquicia por Adapter (G1–G5). */
    @Override public PuertoCargarPago cargarPago() { return cargarPago.get(); }
    @Override public PuertoSolicitudesDominio solicitudesDominio() { return simulados.solicitudesDominio(); }
    /** DOM-002 con el caso de uso real: solicitud y dominio en PostgreSQL, registrador por Adapter (S1, S4). */
    @Override public PuertoSolicitarRegistroDominio solicitarRegistroDominio() { return solicitarRegistroDominio.get(); }
    @Override public PuertoTransferirDominio transferirDominio() { return simulados.transferirDominio(); }
    /** TCK-002…005 con los casos de uso reales (State del Ticket) y tickets en PostgreSQL (K1–K7). */
    @Override public PuertoGenerarTicket generarTicket() { return soporte; }
    @Override public PuertoConsultarTickets consultarTickets() { return soporte; }
    @Override public PuertoEscalarTicket escalarTicket() { return soporte; }
    @Override public PuertoResolverTicket resolverTicket() { return soporte; }
    @Override public PuertoComisiones comisiones() { return simulados.comisiones(); }
    @Override public PuertoMigracion migracion() { return simulados.migracion(); }
    @Override public PuertoCatalogos catalogos() { return simulados.catalogos(); }
    @Override public PuertoResumen resumen() { return simulados.resumen(); }
}
