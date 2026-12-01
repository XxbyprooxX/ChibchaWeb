package edu.udistrital.ChibchaWeb.controlador;

import edu.udistrital.ChibchaWeb.controlador.puertos.PuertoOrdenarEliminacionPerfilCliente;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Cliente;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.SolicitudEliminacion;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CodigoSolicitudEliminacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoSolicitudEliminacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ListarSolicitudesEliminacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.OrdenarEliminacionPerfil;

import java.util.Objects;

/**
 * Controlador de CLI-004 ({@code OrdenarEliminacionPanel}): pasa el cliente en sesión a la Capa de Servicios y deja el
 * resultado en la GUI ({@link EspejoSolicitudesGui}).
 *
 * @trace CU-CLI-004 DA-CLI-004
 */
public class OrdenarEliminacionControlador implements PuertoOrdenarEliminacionPerfilCliente {
    private final OrdenarEliminacionPerfil ordenar;
    private final ListarSolicitudesEliminacion listar;
    private final EspejoSolicitudesGui espejo;

    public OrdenarEliminacionControlador(OrdenarEliminacionPerfil ordenar, ListarSolicitudesEliminacion listar,
                                         EspejoSolicitudesGui espejo) {
        this.ordenar = Objects.requireNonNull(ordenar, "ordenar");
        this.listar = Objects.requireNonNull(listar, "listar");
        this.espejo = Objects.requireNonNull(espejo, "espejo");
    }

    /**
     * «Mostrar confirmación de solicitud»: si ya hay una pendiente, la pantalla lo indica (U4 = a). El puerto no
     * declara errores; si la base no responde se devuelve {@code null} y el error se informa al confirmar (FE-2).
     */
    @Override
    public SolicitudEliminacion solicitudPendiente(Cliente c) {
        ResultadoSolicitudEliminacion r = listar.ejecutar();
        if (!r.exitoso()) {
            return null;
        }
        return r.solicitudes().stream().filter(s -> s.nombreUsuario().equalsIgnoreCase(c.getNombreUsuario()))
                .findFirst().map(s -> espejo.solicitud(s, c)).orElse(null);
    }

    @Override
    public SolicitudEliminacion ordenarEliminacion(Cliente c, String motivo) throws ExcepcionBaseDatos, ExcepcionNegocio {
        ResultadoSolicitudEliminacion r = ordenar.ejecutar(c.getNombreUsuario(), motivo);
        if (r.codigo() == CodigoSolicitudEliminacion.ERROR_CONEXION_BD) {
            throw new ExcepcionBaseDatos(r.mensaje());
        }
        if (!r.exitoso()) {
            throw new ExcepcionNegocio(r.mensaje());
        }
        return espejo.solicitud(r.solicitudes().getFirst(), c);
    }
}
