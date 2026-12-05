package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Empleado;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Ticket;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.ErrorAccesoDatos;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.TransicionNoPermitida;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioPersonas;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioTickets;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioUsuarios;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoTicket.Codigo;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoTicket;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.Reloj;

import java.util.Objects;
import java.util.Optional;

/**
 * CU-TCK-005 Resolver Ticket ({@code ServicioSoporte.atenderTicket} y {@code resolverTicket} del modelo v15).
 * Implementa {@link ResolverTicket}:
 * <ol>
 *   <li>{@link #tomarTicket}, paso 3 «Asignar el ticket al técnico (pasa a En atención)». Si el mismo técnico ya lo
 *   tiene en atención no hace nada (K1).</li>
 *   <li>{@link #resolverTicket}: «Capturar descripción de la solución y estado» → «Actualizar estado y solución del
 *   ticket». Resuelto → {@code registrarSolucion}; No resuelto → {@code registrarNoResuelto} (State: solo En
 *   atención).</li>
 * </ol>
 *
 * @trace CU-TCK-005 DA-TCK-005
 */
public class ServicioResolverTicket implements ResolverTicket {
    static final String MENSAJE_SIN_TECNICO = "Solo un empleado de soporte técnico puede atender tickets.";
    static final String MENSAJE_SOLUCION = "Ingrese la descripción de la solución.";
    static final String MENSAJE_GUARDADO = "Ticket actualizado.";

    private final IRepositorioUsuarios usuarios;
    private final IRepositorioPersonas personas;
    private final IRepositorioTickets tickets;
    private final Reloj reloj;

    public ServicioResolverTicket(IRepositorioUsuarios usuarios, IRepositorioPersonas personas, IRepositorioTickets tickets,
                                  Reloj reloj) {
        this.usuarios = Objects.requireNonNull(usuarios, "usuarios");
        this.personas = Objects.requireNonNull(personas, "personas");
        this.tickets = Objects.requireNonNull(tickets, "tickets");
        this.reloj = Objects.requireNonNull(reloj, "reloj");
    }

    @Override
    public ResultadoTicket tomarTicket(String nombreUsuario, Long idTicket) {
        try {
            Optional<Empleado> tecnico = usuarios.buscarPorNombreUsuario(Objects.requireNonNullElse(nombreUsuario, ""))
                    .flatMap(personas::buscarPorCuenta).filter(Empleado.class::isInstance).map(Empleado.class::cast);
            Optional<Ticket> ticket = tickets.buscarPorId(idTicket);
            if (tecnico.isEmpty() || ticket.isEmpty()) {
                return ResultadoTicket.de(Codigo.DATOS_NO_VALIDOS,
                        tecnico.isEmpty() ? MENSAJE_SIN_TECNICO : ServicioEscalarTicket.MENSAJE_SIN_TICKET);
            }
            if (!ticket.get().estaEnAtencionPor(tecnico.get())) {
                ticket.get().tomar(tecnico.get());
                tickets.guardar(ticket.get());
            }
            return new ResultadoTicket(Codigo.TICKET_GUARDADO, "", ResumenesTicket.de(ticket.get()));
        } catch (TransicionNoPermitida e) {
            // @trace CU-TCK-005 (State, K2): el estado o el nivel del técnico no lo permiten.
            return ResultadoTicket.de(Codigo.OPERACION_NO_PERMITIDA, e.getMessage());
        } catch (ErrorAccesoDatos e) {
            // @trace CU-TCK-005/FE-1: «Error al conectar a la base de datos».
            return ResultadoTicket.de(Codigo.ERROR_CONEXION_BD, e.getMessage());
        }
    }

    @Override
    public ResultadoTicket resolverTicket(Long idTicket, String solucion, boolean resuelto) {
        if (solucion == null || solucion.isBlank()) {
            // @trace CU-TCK-005 (K4): la solución es obligatoria.
            return ResultadoTicket.de(Codigo.DATOS_NO_VALIDOS, MENSAJE_SOLUCION);
        }
        try {
            Optional<Ticket> ticket = tickets.buscarPorId(idTicket);
            if (ticket.isEmpty()) {
                return ResultadoTicket.de(Codigo.DATOS_NO_VALIDOS, ServicioEscalarTicket.MENSAJE_SIN_TICKET);
            }
            if (resuelto) {
                ticket.get().registrarSolucion(solucion, reloj.ahora());
            } else {
                // @trace CU-TCK-005/FA-1: «No resuelto».
                ticket.get().registrarNoResuelto(solucion, reloj.ahora());
            }
            tickets.guardar(ticket.get());
            return new ResultadoTicket(Codigo.TICKET_GUARDADO, MENSAJE_GUARDADO, ResumenesTicket.de(ticket.get()));
        } catch (TransicionNoPermitida e) {
            return ResultadoTicket.de(Codigo.OPERACION_NO_PERMITIDA, e.getMessage());
        } catch (ErrorAccesoDatos e) {
            // @trace CU-TCK-005/FE-1: «Error al conectar a la base de datos».
            return ResultadoTicket.de(Codigo.ERROR_CONEXION_BD, e.getMessage());
        }
    }
}
