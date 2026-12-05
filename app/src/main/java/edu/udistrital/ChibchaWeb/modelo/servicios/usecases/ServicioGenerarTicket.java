package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Cliente;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.NivelSoporte;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.SitioWeb;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Ticket;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.CatalogoIncompleto;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.ErrorAccesoDatos;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioNivelesSoporte;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioPersonas;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioTickets;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioUsuarios;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.DatosTicket;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoTicket;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoTicket.Codigo;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.Reloj;

import java.util.Objects;
import java.util.Optional;

/**
 * CU-TCK-002 Generar Ticket ({@code ServicioSoporte.generarTicket} del modelo v15): el cliente en sesión reporta la
 * novedad; el ticket nace Pendiente en el nivel 1. DA-TCK-002: «Capturar datos» → «Registrar ticket con la información
 * complementaria».
 *
 * @trace CU-TCK-002 DA-TCK-002
 */
public class ServicioGenerarTicket implements GenerarTicket {
    static final int NIVEL_INICIAL = 1;
    static final String MENSAJE_SIN_CLIENTE = "Solo un cliente puede generar un ticket.";
    static final String MENSAJE_DATOS = "Complete el título, el detalle de acciones y el comportamiento anómalo.";
    static final String MENSAJE_FECHA = "La fecha y hora del incidente no puede ser futura.";
    static final String MENSAJE_SITIO = "Seleccione el sitio web afectado.";
    static final String MENSAJE_GUARDADO = "Ticket registrado.";

    private final IRepositorioUsuarios usuarios;
    private final IRepositorioPersonas personas;
    private final IRepositorioNivelesSoporte niveles;
    private final IRepositorioTickets tickets;
    private final Reloj reloj;

    public ServicioGenerarTicket(IRepositorioUsuarios usuarios, IRepositorioPersonas personas,
                         IRepositorioNivelesSoporte niveles, IRepositorioTickets tickets, Reloj reloj) {
        this.usuarios = Objects.requireNonNull(usuarios, "usuarios");
        this.personas = Objects.requireNonNull(personas, "personas");
        this.niveles = Objects.requireNonNull(niveles, "niveles");
        this.tickets = Objects.requireNonNull(tickets, "tickets");
        this.reloj = Objects.requireNonNull(reloj, "reloj");
    }

    @Override
    public ResultadoTicket generarTicket(String nombreUsuario, DatosTicket datos) {
        try {
            return generar(Objects.requireNonNullElse(nombreUsuario, ""), Objects.requireNonNull(datos, "datos"));
        } catch (ErrorAccesoDatos | CatalogoIncompleto e) {
            // @trace CU-TCK-002/FE-2: «Error al conectar a la base de datos» (también si falta el nivel 1 en el catálogo).
            return ResultadoTicket.de(Codigo.ERROR_CONEXION_BD, e.getMessage());
        }
    }

    private ResultadoTicket generar(String nombreUsuario, DatosTicket datos) {
        Optional<Cliente> reportante = usuarios.buscarPorNombreUsuario(nombreUsuario).flatMap(personas::buscarPorCuenta)
                .filter(Cliente.class::isInstance).map(Cliente.class::cast);
        if (reportante.isEmpty()) {
            return ResultadoTicket.de(Codigo.DATOS_NO_VALIDOS, MENSAJE_SIN_CLIENTE);
        }
        Optional<SitioWeb> sitio = reportante.get().sitiosWeb().stream()
                .filter(s -> s.nombre().equals(datos.nombreSitio())).findFirst();
        NivelSoporte nivel1 = niveles.buscarPorNumero(NIVEL_INICIAL)
                .orElseThrow(() -> new CatalogoIncompleto("Falta el nivel de soporte 1 en el catálogo."));
        Ticket ticket = new Ticket(null, datos.titulo(), datos.detalleAcciones(), datos.comportamientoAnomalo(),
                datos.fechaIncidente(), reloj.ahora(), reportante.get(), sitio.orElse(null), nivel1);
        Optional<String> error = errorDeDatos(ticket);
        if (error.isPresent()) {
            // @trace CU-TCK-002/FE-1: datos del ticket incompletos o no válidos (K4).
            return ResultadoTicket.de(Codigo.DATOS_NO_VALIDOS, error.get());
        }
        Long id = tickets.guardar(ticket);
        Ticket guardado = Ticket.reconstituir(id, ticket.titulo(), ticket.detalleAcciones(),
                ticket.comportamientoAnomalo(), ticket.fechaIncidente(), ticket.fechaCreacion(), ticket.reportante(),
                ticket.sitioWeb().orElse(null), ticket.nivelActual(), ticket.estado().codigo(), null, null, null);
        return new ResultadoTicket(Codigo.TICKET_GUARDADO, MENSAJE_GUARDADO, ResumenesTicket.de(guardado));
    }

    private Optional<String> errorDeDatos(Ticket ticket) {
        if (!ticket.validarDatosObligatorios()) {
            return Optional.of(MENSAJE_DATOS);
        }
        if (!ticket.fechaIncidenteValida(reloj.ahora())) {
            return Optional.of(MENSAJE_FECHA);
        }
        return ticket.sitioWeb().isEmpty() ? Optional.of(MENSAJE_SITIO) : Optional.empty();
    }
}
