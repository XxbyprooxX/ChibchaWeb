package edu.udistrital.ChibchaWeb.acceptance;

import edu.udistrital.ChibchaWeb.dobles.NotificadorFalso;
import edu.udistrital.ChibchaWeb.dobles.RelojAjustable;
import edu.udistrital.ChibchaWeb.dobles.RepositoriosEnMemoria;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.EstadoCuenta;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.EstadoSolicitudEliminacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CodigoSolicitudEliminacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoSolicitudEliminacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.EliminarPerfilCliente;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ServicioEliminarPerfilCliente;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.OrdenarEliminacionPerfilCliente;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ServicioOrdenarEliminacionPerfilCliente;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Pruebas de aceptación de CU-CLI-003 Eliminar Perfil Cliente: ramas de DA-CLI-003 con la eliminación lógica de la
 * decisión U3 = a. La rama [Cancelar] solo muestra «operación cancelada» (U5 = a): la solicitud sigue pendiente.
 *
 * @trace CU-CLI-003 DA-CLI-003
 */
class CuCli003EliminarPerfilClienteTest {
    private static final LocalDateTime AHORA = LocalDateTime.of(2026, 11, 30, 10, 0);

    private RepositoriosEnMemoria repositorios;
    private RelojAjustable reloj;
    private EliminarPerfilCliente eliminar;

    @BeforeEach
    void preparar() {
        repositorios = RepositoriosEnMemoria.conCatalogos();
        repositorios.registrarCuenta(10L, "ana", "Chibcha2026*", "CLIENTE", EstadoCuenta.ACTIVA);
        repositorios.registrarCliente(10L, "CC", "1012345678", "ana@correo.co", "ana");
        reloj = new RelojAjustable(AHORA);
        new ServicioOrdenarEliminacionPerfilCliente(repositorios.usuarios(), repositorios.personas(), repositorios.solicitudes(),
                reloj, new NotificadorFalso()).ordenarEliminacion("ana", "Ya no necesito el hosting.");
        eliminar = new ServicioEliminarPerfilCliente(repositorios.solicitudes(), reloj);
    }

    @Test
    void cuCli003_fp_laListaMuestraLasSolicitudesPendientes() {
        ResultadoSolicitudEliminacion r = eliminar.listarSolicitudes();

        assertEquals(CodigoSolicitudEliminacion.SOLICITUDES_LISTADAS, r.codigo());
        assertEquals(1, r.solicitudes().size());
        var s = r.solicitudes().getFirst();
        assertEquals("ana", s.nombreUsuario());
        assertEquals("Ana Pérez", s.nombreCliente());
        assertEquals("Ya no necesito el hosting.", s.motivo());
        assertEquals("PENDIENTE", s.estado());
    }

    @Test
    void cuCli003_fp_eliminarAtiendeLaSolicitudYLaCuentaQuedaInactiva() {
        Long id = eliminar.listarSolicitudes().solicitudes().getFirst().id();

        ResultadoSolicitudEliminacion r = eliminar.eliminarPerfilCliente(id);

        assertEquals(CodigoSolicitudEliminacion.PERFIL_ELIMINADO, r.codigo());
        var solicitud = repositorios.solicitudesGuardadas().getFirst();
        assertEquals(EstadoSolicitudEliminacion.ATENDIDA, solicitud.estado());
        assertEquals(AHORA, solicitud.fechaAtencion().orElseThrow());
        assertEquals(EstadoCuenta.INACTIVA, solicitud.solicitante().cuenta().estadoCuenta());
        assertFalse(solicitud.solicitante().cuenta().estaHabilitado(), "la cuenta eliminada no puede iniciar sesión");
        assertTrue(eliminar.listarSolicitudes().solicitudes().isEmpty(), "una solicitud atendida sale de la lista");
    }

    @Test
    void cuCli003_fe1_unaSolicitudYaAtendidaNoSeVuelveAAtender() {
        Long id = eliminar.listarSolicitudes().solicitudes().getFirst().id();
        eliminar.eliminarPerfilCliente(id);

        ResultadoSolicitudEliminacion r = eliminar.eliminarPerfilCliente(id);

        assertEquals(CodigoSolicitudEliminacion.SOLICITUD_NO_PENDIENTE, r.codigo());
    }

    @Test
    void cuCli003_fe2_errorAlConectarALaBaseDeDatos() {
        repositorios.simularFallaDeConexion();

        assertEquals(CodigoSolicitudEliminacion.ERROR_CONEXION_BD, eliminar.listarSolicitudes().codigo());
        assertEquals(CodigoSolicitudEliminacion.ERROR_CONEXION_BD, eliminar.eliminarPerfilCliente(1L).codigo());
    }
}
