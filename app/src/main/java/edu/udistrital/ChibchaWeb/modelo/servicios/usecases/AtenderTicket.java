package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Empleado;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Ticket;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.ErrorAccesoDatos;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.TransicionNoPermitida;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioPersonas;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioTickets;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioUsuarios;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoTicket;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoTicket.Codigo;

import java.util.Objects;
import java.util.Optional;

/**
 * CU-TCK-005 paso 3 «Asignar el ticket al técnico (pasa a En atención)» ({@code ServicioSoporte.atenderTicket} del
 * modelo v15). Si el mismo técnico ya lo tiene en atención no hace nada (K1).
 *
 * @trace CU-TCK-005 DA-TCK-005
 */
public class AtenderTicket {
    static final String MENSAJE_SIN_TECNICO = "Solo un empleado de soporte técnico puede atender tickets.";

    private final IRepositorioUsuarios usuarios;
    private final IRepositorioPersonas personas;
    private final IRepositorioTickets tickets;

    public AtenderTicket(IRepositorioUsuarios usuarios, IRepositorioPersonas personas, IRepositorioTickets tickets) {
        this.usuarios = Objects.requireNonNull(usuarios, "usuarios");
        this.personas = Objects.requireNonNull(personas, "personas");
        this.tickets = Objects.requireNonNull(tickets, "tickets");
    }

    public ResultadoTicket ejecutar(String nombreUsuario, Long idTicket) {
        try {
            Optional<Empleado> tecnico = usuarios.buscarPorNombreUsuario(Objects.requireNonNullElse(nombreUsuario, ""))
                    .flatMap(personas::buscarPorCuenta).filter(Empleado.class::isInstance).map(Empleado.class::cast);
            Optional<Ticket> ticket = tickets.buscarPorId(idTicket);
            if (tecnico.isEmpty() || ticket.isEmpty()) {
                return ResultadoTicket.de(Codigo.DATOS_NO_VALIDOS,
                        tecnico.isEmpty() ? MENSAJE_SIN_TECNICO : EscalarTicket.MENSAJE_SIN_TICKET);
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
}
