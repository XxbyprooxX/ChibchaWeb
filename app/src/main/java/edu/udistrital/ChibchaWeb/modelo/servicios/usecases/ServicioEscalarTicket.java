package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.NivelSoporte;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Ticket;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.ErrorAccesoDatos;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.TransicionNoPermitida;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioNivelesSoporte;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioTickets;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoTicket;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoTicket.Codigo;

import java.util.Objects;
import java.util.Optional;

/**
 * CU-TCK-004 Escalar Ticket ({@code ServicioSoporte.escalarTicket} del modelo v15): «Actualizar nivel de servicio del
 * ticket» con {@code Ticket.cambiarNivel} (State); el estado decide si se permite (K3).
 *
 * @trace CU-TCK-004 DA-TCK-004
 */
public class ServicioEscalarTicket implements EscalarTicket {
    static final String MENSAJE_SIN_TICKET = "El ticket no existe.";
    static final String MENSAJE_SIN_NIVEL = "El nivel de soporte no existe.";
    static final String MENSAJE_ESCALADO = "Ticket escalado al nivel %d.";

    private final IRepositorioTickets tickets;
    private final IRepositorioNivelesSoporte niveles;

    public ServicioEscalarTicket(IRepositorioTickets tickets, IRepositorioNivelesSoporte niveles) {
        this.tickets = Objects.requireNonNull(tickets, "tickets");
        this.niveles = Objects.requireNonNull(niveles, "niveles");
    }

    @Override
    public ResultadoTicket escalarTicket(Long idTicket, int numeroNivel) {
        try {
            Optional<Ticket> ticket = tickets.buscarPorId(idTicket);
            if (ticket.isEmpty()) {
                return ResultadoTicket.de(Codigo.DATOS_NO_VALIDOS, MENSAJE_SIN_TICKET);
            }
            Optional<NivelSoporte> destino = niveles.buscarPorNumero(numeroNivel);
            if (destino.isEmpty()) {
                return ResultadoTicket.de(Codigo.DATOS_NO_VALIDOS, MENSAJE_SIN_NIVEL);
            }
            ticket.get().cambiarNivel(destino.get());
            tickets.guardar(ticket.get());
            return new ResultadoTicket(Codigo.TICKET_GUARDADO, MENSAJE_ESCALADO.formatted(numeroNivel),
                    ResumenesTicket.de(ticket.get()));
        } catch (TransicionNoPermitida e) {
            // @trace CU-TCK-004 (State): el estado o el nivel destino no lo permiten.
            return ResultadoTicket.de(Codigo.OPERACION_NO_PERMITIDA, e.getMessage());
        } catch (ErrorAccesoDatos e) {
            // @trace CU-TCK-004/FE-1: «Error al conectar a la base de datos».
            return ResultadoTicket.de(Codigo.ERROR_CONEXION_BD, e.getMessage());
        }
    }
}
