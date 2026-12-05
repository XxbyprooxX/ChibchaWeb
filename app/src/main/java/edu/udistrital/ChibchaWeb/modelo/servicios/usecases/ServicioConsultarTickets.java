package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Cliente;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Persona;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.ErrorAccesoDatos;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.CriterioTickets;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioPersonas;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioTickets;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioUsuarios;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CriterioConsultaTickets;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ListadoTickets;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * CU-TCK-003 Consultar Tickets ({@code ServicioSoporte.consultarTickets} del modelo v15): «Ejecutar consulta de
 * tickets» → «Recuperar lista de resultados» → «¿Hay algún elemento?». Un cliente solo ve los suyos (K4).
 *
 * @trace CU-TCK-003 DA-TCK-003
 */
public class ServicioConsultarTickets implements ConsultarTickets {
    private final IRepositorioUsuarios usuarios;
    private final IRepositorioPersonas personas;
    private final IRepositorioTickets tickets;

    public ServicioConsultarTickets(IRepositorioUsuarios usuarios, IRepositorioPersonas personas, IRepositorioTickets tickets) {
        this.usuarios = Objects.requireNonNull(usuarios, "usuarios");
        this.personas = Objects.requireNonNull(personas, "personas");
        this.tickets = Objects.requireNonNull(tickets, "tickets");
    }

    /** «TCK-00012» o «12»: lo que muestra la pantalla. */
    private static final java.util.regex.Pattern ID = java.util.regex.Pattern.compile("(?i)(TCK-)?(\\d{1,18})");

    /** @param nombreUsuario cuenta en sesión; vacío = sin restricción de reportante (uso interno de la transición) */
    @Override
    public ListadoTickets consultarTickets(String nombreUsuario, CriterioConsultaTickets filtros) {
        String id = Objects.requireNonNullElse(filtros.id(), "").trim();
        if (!id.isEmpty() && !ID.matcher(id).matches()) {
            // @trace CU-TCK-003/FA-1: un ID que no puede existir no tiene resultados.
            return ListadoTickets.de(List.of());
        }
        try {
            CriterioTickets criterio = criterio(filtros);
            Optional<Persona> enSesion = usuarios.buscarPorNombreUsuario(Objects.requireNonNullElse(nombreUsuario, ""))
                    .flatMap(personas::buscarPorCuenta);
            if (enSesion.isPresent() && enSesion.get() instanceof Cliente cliente) {
                criterio = criterio.delReportante(cliente.id().orElse(-1L));
            }
            return ListadoTickets.de(tickets.buscarPorCriterio(criterio).stream().map(ResumenesTicket::de).toList());
        } catch (ErrorAccesoDatos e) {
            // @trace CU-TCK-003/FE-2: «Error al conectar a la base de datos».
            return ListadoTickets.sinConexion(e.getMessage());
        }
    }

    private static CriterioTickets criterio(CriterioConsultaTickets f) {
        java.util.regex.Matcher m = ID.matcher(Objects.requireNonNullElse(f.id(), "").trim());
        Long id = m.matches() ? Long.valueOf(m.group(2)) : null;
        return new CriterioTickets(id, f.codigoEstado(), f.numeroNivel(), f.desde(), f.hasta(), null);
    }
}
