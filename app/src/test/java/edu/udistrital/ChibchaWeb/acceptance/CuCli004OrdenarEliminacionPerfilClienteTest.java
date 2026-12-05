package edu.udistrital.ChibchaWeb.acceptance;

import edu.udistrital.ChibchaWeb.dobles.NotificadorFalso;
import edu.udistrital.ChibchaWeb.dobles.RelojAjustable;
import edu.udistrital.ChibchaWeb.dobles.RepositoriosEnMemoria;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.EstadoCuenta;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.EstadoSolicitudEliminacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CodigoSolicitudEliminacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoSolicitudEliminacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.OrdenarEliminacionPerfilCliente;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ServicioOrdenarEliminacionPerfilCliente;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Pruebas de aceptación de CU-CLI-004 Ordenar Eliminación de Perfil: ramas de DA-CLI-004 y la regla U4 = a.
 * La rama [Cancelar] del DA solo muestra un mensaje en la pantalla: no llega a la Capa de Servicios.
 *
 * @trace CU-CLI-004 DA-CLI-004
 */
class CuCli004OrdenarEliminacionPerfilClienteTest {
    private static final LocalDateTime AHORA = LocalDateTime.of(2026, 11, 30, 10, 0);

    private RepositoriosEnMemoria repositorios;
    private NotificadorFalso notificador;
    private OrdenarEliminacionPerfilCliente ordenar;

    @BeforeEach
    void preparar() {
        repositorios = RepositoriosEnMemoria.conCatalogos();
        repositorios.registrarCuenta(10L, "ana", "Chibcha2026*", "CLIENTE", EstadoCuenta.ACTIVA);
        repositorios.registrarCliente(10L, "CC", "1012345678", "ana@correo.co", "ana");
        notificador = new NotificadorFalso();
        ordenar = new ServicioOrdenarEliminacionPerfilCliente(repositorios.usuarios(), repositorios.personas(),
                repositorios.solicitudes(), new RelojAjustable(AHORA), notificador);
    }

    @Test
    void cuCli004_fp_confirmarRegistraLaSolicitudPendienteYAvisaAlAdministrador() {
        ResultadoSolicitudEliminacion r = ordenar.ordenarEliminacion("ana", "Ya no necesito el hosting.");

        assertEquals(CodigoSolicitudEliminacion.SOLICITUD_REGISTRADA, r.codigo());
        var guardada = repositorios.solicitudesGuardadas().getFirst();
        assertEquals(EstadoSolicitudEliminacion.PENDIENTE, guardada.estado());
        assertEquals(AHORA, guardada.fechaSolicitud());
        assertEquals("Ya no necesito el hosting.", guardada.motivo());
        assertEquals("ana", r.solicitudes().getFirst().nombreUsuario());
        assertEquals(List.of("Ana Pérez"), notificador.avisosAdministrador());
    }

    @Test
    void cuCli004_fa1_siFallaElAvisoAlAdministradorLaSolicitudQuedaRegistrada() {
        notificador.simularErrorDeRed();

        ResultadoSolicitudEliminacion r = ordenar.ordenarEliminacion("ana", "");

        assertEquals(CodigoSolicitudEliminacion.SOLICITUD_REGISTRADA, r.codigo());
        assertEquals(1, repositorios.solicitudesGuardadas().size());
    }

    @Test
    void cuCli004_fe1_unaSegundaSolicitudPendienteSeRechaza() {
        ordenar.ordenarEliminacion("ana", "primera");

        ResultadoSolicitudEliminacion r = ordenar.ordenarEliminacion("ana", "segunda");

        assertEquals(CodigoSolicitudEliminacion.SOLICITUD_YA_PENDIENTE, r.codigo());
        assertEquals("Ya existe una solicitud de eliminación pendiente para su perfil.", r.mensaje());
        assertEquals(1, repositorios.solicitudesGuardadas().size());
    }

    @Test
    void cuCli004_fe2_errorAlConectarALaBaseDeDatos() {
        repositorios.simularFallaDeConexion();

        ResultadoSolicitudEliminacion r = ordenar.ordenarEliminacion("ana", "motivo");

        assertEquals(CodigoSolicitudEliminacion.ERROR_CONEXION_BD, r.codigo());
        assertTrue(notificador.avisosAdministrador().isEmpty());
    }

    @Test
    void cuCli004_fe3_soloUnClientePuedeOrdenarLaEliminacion() {
        ResultadoSolicitudEliminacion r = ordenar.ordenarEliminacion("nadie", "motivo");

        assertEquals(CodigoSolicitudEliminacion.CLIENTE_NO_ENCONTRADO, r.codigo());
    }
}
