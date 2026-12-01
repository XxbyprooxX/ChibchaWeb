package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Ticket;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.ErrorAccesoDatos;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.TransicionNoPermitida;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioTickets;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoTicket;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoTicket.Codigo;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.Reloj;

import java.util.Objects;
import java.util.Optional;

/**
 * CU-TCK-005 Resolver Ticket ({@code ServicioSoporte.resolverTicket} del modelo v15): «Capturar descripción de la
 * solución y estado» → «Actualizar estado y solución del ticket». Resuelto → {@code registrarSolucion}; No resuelto →
 * {@code registrarNoResuelto} (State: solo En atención).
 *
 * @trace CU-TCK-005 DA-TCK-005
 */
public class ResolverTicket {
    static final String MENSAJE_SOLUCION = "Ingrese la descripción de la solución.";
    static final String MENSAJE_GUARDADO = "Ticket actualizado.";

    private final IRepositorioTickets tickets;
    private final Reloj reloj;

    public ResolverTicket(IRepositorioTickets tickets, Reloj reloj) {
        this.tickets = Objects.requireNonNull(tickets, "tickets");
        this.reloj = Objects.requireNonNull(reloj, "reloj");
    }

    public ResultadoTicket ejecutar(Long idTicket, String solucion, boolean resuelto) {
        if (solucion == null || solucion.isBlank()) {
            // @trace CU-TCK-005 (K4): la solución es obligatoria.
            return ResultadoTicket.de(Codigo.DATOS_NO_VALIDOS, MENSAJE_SOLUCION);
        }
        try {
            Optional<Ticket> ticket = tickets.buscarPorId(idTicket);
            if (ticket.isEmpty()) {
                return ResultadoTicket.de(Codigo.DATOS_NO_VALIDOS, EscalarTicket.MENSAJE_SIN_TICKET);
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
