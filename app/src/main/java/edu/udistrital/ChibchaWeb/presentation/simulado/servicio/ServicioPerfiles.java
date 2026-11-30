package edu.udistrital.ChibchaWeb.presentation.simulado.servicio;

import edu.udistrital.ChibchaWeb.presentation.puertos.*;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.logging.Logger;
import java.util.stream.Collectors;

/** Casos de uso de perfiles: ACC-004, CLI-002/003/004, EMP-002/003/004, DIST-002/003/004. */
public class ServicioPerfiles implements PuertoCrearPerfil, PuertoModificarPerfilCliente, PuertoEliminarPerfilCliente, PuertoOrdenarEliminacionPerfilCliente, PuertoCrearPerfilEmpleado, PuertoModificarPerfilEmpleado, PuertoEliminarPerfilEmpleado, PuertoCrearPerfilDistribuidor, PuertoModificarPerfilDistribuidor, PuertoEliminarPerfilDistribuidor {
    private static final Logger LOG = Logger.getLogger(ServicioPerfiles.class.getName());
    private final AlmacenDatos almacen = AlmacenDatos.get();
    private final ValidadorDatos validador = new ValidadorDatos();

    public ResultadoValidacion validar(DatosPerfil datos, Rol rol, Persona excluir) {
        return validador.validar(datos, rol, excluir);
    }

    private void aplicarDatosPersona(Persona p, DatosPerfil d) {
        p.setTipoIdentificacion(d.tipoIdentificacion);
        p.setIdentificacion(d.identificacion.trim());
        p.setNombreCompleto(d.nombreCompleto.trim());
        p.setCorreo(d.correo.trim());
        p.setTelefono(d.telefono.trim());
        p.setDireccion(d.direccion.copia());
    }

    private TarjetaCredito construirTarjeta(DatosPerfil d) {
        return new TarjetaCredito(almacen.siguienteId(), d.numeroTarjeta.replaceAll("[\\s-]", ""),
                d.nombreTitular.trim().toUpperCase(), d.mesVencimiento, d.anioVencimiento, d.codigoSeguridad,
                d.franquicia, new BigDecimal("5000000"));
    }

    // ---------------------------------------------------------------- Clientes
    /** La GUI presentada (v15) no contaba los rechazos de datos: el registro simulado nunca se cierra. */
    @Override
    public void nuevoRegistro() {
        // Sin estado: la versión simulada no cuenta rechazos.
    }

    @Override
    public boolean registroCerrado() {
        return false;
    }

    public Cliente crearCliente(DatosPerfil d) throws ExcepcionBaseDatos {
        almacen.verificarConexion();
        Cliente c = new Cliente(almacen.siguienteId());
        aplicarDatosPersona(c, d);
        c.setPlan(d.plan);
        c.setPeriodoPago(d.periodoPago);
        c.getTarjetas().add(construirTarjeta(d));
        Usuario u = almacen.registrarUsuario(d.nombreUsuario.trim(), d.credencial, Rol.CLIENTE, c);
        u.setEstadoCuenta(EstadoCuenta.ACTIVA);
        almacen.clientes.add(c);
        return c;
    }

    public void actualizarCliente(Cliente c, DatosPerfil d) throws ExcepcionBaseDatos {
        almacen.verificarConexion();
        aplicarDatosPersona(c, d);
        c.getUsuario().setNombreUsuario(d.nombreUsuario.trim());
        c.setPlan(d.plan);
        c.setPeriodoPago(d.periodoPago);
        c.getSitiosWeb().forEach(s -> {
            s.setPlan(d.plan);
            s.setPeriodoPago(d.periodoPago);
        });
        if (d.incluyeTarjeta) {
            c.getTarjetas().forEach(t -> t.setPredeterminada(false));
            c.getTarjetas().add(0, construirTarjeta(d));
        }
        if (d.incluyeCredencial && !d.credencial.isBlank()) {
            c.getUsuario().setHashCredencial(Seguridad.hash(d.credencial));
        }
    }

    public SolicitudEliminacion ordenarEliminacion(Cliente c, String motivo) throws ExcepcionBaseDatos, ExcepcionNegocio {
        almacen.verificarConexion();
        boolean pendiente = almacen.solicitudesEliminacion.stream()
                .anyMatch(s -> s.getSolicitante() == c && s.getEstado() == EstadoSolicitudEliminacion.PENDIENTE);
        if (pendiente) {
            throw new ExcepcionNegocio("Ya existe una solicitud de eliminación pendiente para su perfil.");
        }
        SolicitudEliminacion s = new SolicitudEliminacion(almacen.siguienteId(), c, LocalDateTime.now(), motivo);
        almacen.solicitudesEliminacion.add(s);
        try {
            NotificadorCorreo.enviar("admin@chibchaweb.co", "Nueva solicitud de eliminación de perfil",
                    "El cliente " + c.getNombreCompleto() + " solicitó la eliminación de su perfil.");
        } catch (ExcepcionRed e) {
            LOG.warning("No se pudo notificar al administrador: " + e.getMessage());
        }
        return s;
    }

    public SolicitudEliminacion solicitudPendiente(Cliente c) {
        return almacen.solicitudesEliminacion.stream()
                .filter(s -> s.getSolicitante() == c && s.getEstado() == EstadoSolicitudEliminacion.PENDIENTE)
                .findFirst().orElse(null);
    }

    public List<SolicitudEliminacion> solicitudesEliminacion() throws ExcepcionBaseDatos {
        almacen.verificarConexion();
        return almacen.solicitudesEliminacion.stream()
                .sorted((a, b) -> b.getFechaSolicitud().compareTo(a.getFechaSolicitud()))
                .collect(Collectors.toList());
    }

    public void atenderEliminacion(SolicitudEliminacion s) throws ExcepcionBaseDatos {
        almacen.verificarConexion();
        Cliente c = s.getSolicitante();
        almacen.clientes.remove(c);
        almacen.usuarios.remove(c.getUsuario());
        s.setEstado(EstadoSolicitudEliminacion.ATENDIDA);
        s.setFechaAtencion(LocalDateTime.now());
    }

    public void cancelarEliminacion(SolicitudEliminacion s) throws ExcepcionBaseDatos {
        almacen.verificarConexion();
        s.setEstado(EstadoSolicitudEliminacion.CANCELADA);
        s.setFechaAtencion(LocalDateTime.now());
    }

    // ---------------------------------------------------------------- Empleados
    public Empleado crearEmpleado(DatosPerfil d) throws ExcepcionBaseDatos {
        almacen.verificarConexion();
        Empleado e = new Empleado(almacen.siguienteId());
        aplicarDatosPersona(e, d);
        e.setCodigoEmpleado(d.codigoEmpleado.trim().toUpperCase());
        e.setArea(d.area);
        e.setNivelSoporte(d.area.getRolAsociado() == Rol.SOPORTE
                ? (d.nivelSoporte == null ? almacen.nivel(1) : d.nivelSoporte) : null);
        almacen.registrarUsuario(d.nombreUsuario.trim(), d.credencial, d.area.getRolAsociado(), e);
        almacen.empleados.add(e);
        return e;
    }

    public void actualizarEmpleado(Empleado e, DatosPerfil d) throws ExcepcionBaseDatos {
        almacen.verificarConexion();
        aplicarDatosPersona(e, d);
        e.setCodigoEmpleado(d.codigoEmpleado.trim().toUpperCase());
        e.setArea(d.area);
        e.setNivelSoporte(d.area.getRolAsociado() == Rol.SOPORTE
                ? (d.nivelSoporte == null ? almacen.nivel(1) : d.nivelSoporte) : null);
        e.getUsuario().setNombreUsuario(d.nombreUsuario.trim());
        e.getUsuario().setRol(d.area.getRolAsociado());
        if (d.incluyeCredencial && !d.credencial.isBlank()) {
            e.getUsuario().setHashCredencial(Seguridad.hash(d.credencial));
        }
    }

    public void eliminarEmpleado(Empleado e) throws ExcepcionBaseDatos, ExcepcionNegocio {
        almacen.verificarConexion();
        if (Sesion.persona() == e) {
            throw new ExcepcionNegocio("No puede eliminar su propio perfil mientras tiene la sesión activa.");
        }
        almacen.empleados.remove(e);
        almacen.usuarios.remove(e.getUsuario());
    }

    // ---------------------------------------------------------------- Distribuidores
    public Distribuidor crearDistribuidor(DatosPerfil d) throws ExcepcionBaseDatos {
        almacen.verificarConexion();
        Distribuidor ds = new Distribuidor(almacen.siguienteId());
        aplicarDatosPersona(ds, d);
        ds.setCodigoDistribuidor(d.codigoDistribuidor.trim().toUpperCase());
        ds.setCategoria(almacen.categoria("BASICO"));
        almacen.registrarUsuario(d.nombreUsuario.trim(), d.credencial, Rol.DISTRIBUIDOR, ds);
        almacen.distribuidores.add(ds);
        return ds;
    }

    public void actualizarDistribuidor(Distribuidor ds, DatosPerfil d) throws ExcepcionBaseDatos {
        almacen.verificarConexion();
        aplicarDatosPersona(ds, d);
        ds.setCodigoDistribuidor(d.codigoDistribuidor.trim().toUpperCase());
        ds.getUsuario().setNombreUsuario(d.nombreUsuario.trim());
        if (d.incluyeCredencial && !d.credencial.isBlank()) {
            ds.getUsuario().setHashCredencial(Seguridad.hash(d.credencial));
        }
    }

    public void eliminarDistribuidor(Distribuidor ds) throws ExcepcionBaseDatos {
        almacen.verificarConexion();
        almacen.distribuidores.remove(ds);
        almacen.usuarios.remove(ds.getUsuario());
    }

    public List<Empleado> empleados() throws ExcepcionBaseDatos {
        almacen.verificarConexion();
        return List.copyOf(almacen.empleados);
    }

    public List<Distribuidor> distribuidores() throws ExcepcionBaseDatos {
        almacen.verificarConexion();
        return List.copyOf(almacen.distribuidores);
    }

    public static String antiguedad(LocalDate desde) {
        long meses = java.time.temporal.ChronoUnit.MONTHS.between(desde, LocalDate.now());
        return meses + " mes(es)";
    }
}
