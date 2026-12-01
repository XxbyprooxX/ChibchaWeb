package edu.udistrital.ChibchaWeb.controlador;

import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Cliente;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.EstadoSolicitudEliminacion;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.SolicitudEliminacion;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.AlmacenDatos;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.DatosSolicitudEliminacion;

import java.time.LocalDateTime;
import java.util.Optional;

/**
 * Transición (decisión U2 = a): CLI-003 y CLI-004 guardan en PostgreSQL y este espejo deja el mismo cambio en la
 * memoria de la GUI, para que las pantallas aún simuladas (inicio, resumen del módulo, consultas) lo vean. Una
 * solicitud de la GUI se reconoce por su cliente y su fecha, porque los ids de la GUI no son los de PostgreSQL.
 *
 * @trace CU-CLI-003 CU-CLI-004
 */
public final class EspejoSolicitudesGui {
    private final AlmacenDatos almacen;

    public EspejoSolicitudesGui(AlmacenDatos almacen) {
        this.almacen = almacen;
    }

    /** Cliente de la GUI dueño de esa cuenta, si sigue en la GUI. */
    Optional<Cliente> cliente(String nombreUsuario) {
        return almacen.buscarUsuario(nombreUsuario).map(u -> u.getPersona())
                .filter(Cliente.class::isInstance).map(Cliente.class::cast);
    }

    /** La solicitud de la GUI que corresponde a la de PostgreSQL; si no existe, se crea en la GUI. */
    SolicitudEliminacion solicitud(DatosSolicitudEliminacion datos, Cliente cliente) {
        return almacen.solicitudesEliminacion.stream()
                .filter(s -> s.getSolicitante() == cliente && mismoMomento(s.getFechaSolicitud(), datos.fechaSolicitud()))
                .findFirst().orElseGet(() -> {
                    // Id propio de la GUI: los de PostgreSQL pueden coincidir con otros objetos de la memoria.
                    SolicitudEliminacion nueva = new SolicitudEliminacion(almacen.siguienteId(), cliente,
                            datos.fechaSolicitud(), datos.motivo());
                    almacen.solicitudesEliminacion.add(nueva);
                    return nueva;
                });
    }

    /** CLI-003 [Eliminar]: la solicitud queda atendida y el cliente sale de la GUI (no aparece ni puede entrar). */
    void eliminarCliente(SolicitudEliminacion solicitud, LocalDateTime fecha) {
        solicitud.setEstado(EstadoSolicitudEliminacion.ATENDIDA);
        solicitud.setFechaAtencion(fecha);
        Cliente cliente = solicitud.getSolicitante();
        almacen.clientes.remove(cliente);
        almacen.usuarios.remove(cliente.getUsuario());
    }

    private static boolean mismoMomento(LocalDateTime a, LocalDateTime b) {
        return a != null && b != null && a.withNano(0).equals(b.withNano(0));
    }
}
