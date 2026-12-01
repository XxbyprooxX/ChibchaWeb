package edu.udistrital.ChibchaWeb.controlador;

import edu.udistrital.ChibchaWeb.controlador.puertos.PuertoEliminarPerfilCliente;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.SolicitudEliminacion;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.AlmacenDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoSolicitudEliminacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.EliminarPerfilCliente;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ListarSolicitudesEliminacion;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

/**
 * Controlador de CLI-003 ({@code SolicitudesEliminacionPanel}, Administrador): lista las solicitudes pendientes y
 * elimina el perfil con la Capa de Servicios; deja el resultado en la GUI ({@link EspejoSolicitudesGui}).
 * [Cancelar] solo muestra «operación cancelada» en la pantalla (U5 = a).
 *
 * @trace CU-CLI-003 DA-CLI-003
 */
public class EliminarPerfilClienteControlador implements PuertoEliminarPerfilCliente {
    private final ListarSolicitudesEliminacion listar;
    private final EliminarPerfilCliente eliminar;
    private final EspejoSolicitudesGui espejo;

    public EliminarPerfilClienteControlador(ListarSolicitudesEliminacion listar, EliminarPerfilCliente eliminar,
                                            AlmacenDatos almacen) {
        this.listar = Objects.requireNonNull(listar, "listar");
        this.eliminar = Objects.requireNonNull(eliminar, "eliminar");
        this.espejo = new EspejoSolicitudesGui(Objects.requireNonNull(almacen, "almacen"));
    }

    @Override
    public List<SolicitudEliminacion> solicitudesEliminacion() throws ExcepcionBaseDatos {
        ResultadoSolicitudEliminacion r = listar.ejecutar();
        if (!r.exitoso()) {
            throw new ExcepcionBaseDatos(r.mensaje());
        }
        return r.solicitudes().stream()
                .flatMap(s -> espejo.cliente(s.nombreUsuario()).map(c -> espejo.solicitud(s, c)).stream())
                .toList();
    }

    @Override
    public void atenderEliminacion(SolicitudEliminacion s) throws ExcepcionBaseDatos {
        ResultadoSolicitudEliminacion r = eliminar.ejecutar(idEnLaBase(s));
        if (!r.exitoso()) {
            throw new ExcepcionBaseDatos(r.mensaje());
        }
        espejo.eliminarCliente(s, LocalDateTime.now());
    }

    /** La solicitud de PostgreSQL que corresponde a la de la GUI (mismo cliente y fecha). */
    private Long idEnLaBase(SolicitudEliminacion s) throws ExcepcionBaseDatos {
        ResultadoSolicitudEliminacion r = listar.ejecutar();
        if (!r.exitoso()) {
            throw new ExcepcionBaseDatos(r.mensaje());
        }
        return r.solicitudes().stream()
                .filter(d -> d.nombreUsuario().equalsIgnoreCase(s.getSolicitante().getNombreUsuario()))
                .filter(d -> d.fechaSolicitud().withNano(0).equals(s.getFechaSolicitud().withNano(0)))
                .map(d -> d.id()).findFirst().orElse(null);
    }
}
