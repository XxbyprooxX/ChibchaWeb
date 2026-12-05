package edu.udistrital.ChibchaWeb.controlador;

import edu.udistrital.ChibchaWeb.controlador.puertos.PuertoOrdenarEliminacionPerfilCliente;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Cliente;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.SolicitudEliminacion;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CodigoSolicitudEliminacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoSolicitudEliminacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.EliminarPerfilCliente;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.OrdenarEliminacionPerfilCliente;

import java.util.Objects;

/**
 * Controlador de CLI-004 ({@code OrdenarEliminacionPanel}): pasa el cliente en sesión a la Capa de Servicios y deja el
 * resultado en la GUI ({@link EspejoSolicitudesGui}). La solicitud pendiente se consulta con la lista de CLI-003
 * ({@link EliminarPerfilCliente#listarSolicitudes()}, U4 = a).
 *
 * @trace CU-CLI-004 DA-CLI-004
 */
public class OrdenarEliminacionControlador implements PuertoOrdenarEliminacionPerfilCliente {
    private final OrdenarEliminacionPerfilCliente ordenar;
    private final EliminarPerfilCliente solicitudes;
    private final EspejoSolicitudesGui espejo;

    public OrdenarEliminacionControlador(OrdenarEliminacionPerfilCliente ordenar, EliminarPerfilCliente solicitudes,
                                         EspejoSolicitudesGui espejo) {
        this.ordenar = Objects.requireNonNull(ordenar, "ordenar");
        this.solicitudes = Objects.requireNonNull(solicitudes, "solicitudes");
        this.espejo = Objects.requireNonNull(espejo, "espejo");
    }

    /**
     * «Mostrar confirmación de solicitud»: si ya hay una pendiente, la pantalla lo indica (U4 = a). El puerto no
     * declara errores; si la base no responde se devuelve {@code null} y el error se informa al confirmar (FE-2).
     */
    @Override
    public SolicitudEliminacion solicitudPendiente(Cliente c) {
        ResultadoSolicitudEliminacion r = solicitudes.listarSolicitudes();
        if (!r.exitoso()) {
            return null;
        }
        return r.solicitudes().stream().filter(s -> s.nombreUsuario().equalsIgnoreCase(c.getNombreUsuario()))
                .findFirst().map(s -> espejo.solicitud(s, c)).orElse(null);
    }

    @Override
    public SolicitudEliminacion ordenarEliminacion(Cliente c, String motivo) throws ExcepcionBaseDatos, ExcepcionNegocio {
        ResultadoSolicitudEliminacion r = ordenar.ordenarEliminacion(c.getNombreUsuario(), motivo);
        if (r.codigo() == CodigoSolicitudEliminacion.ERROR_CONEXION_BD) {
            throw new ExcepcionBaseDatos(r.mensaje());
        }
        if (!r.exitoso()) {
            throw new ExcepcionNegocio(r.mensaje());
        }
        return espejo.solicitud(r.solicitudes().getFirst(), c);
    }
}
