package edu.udistrital.ChibchaWeb.acceptance;

import edu.udistrital.ChibchaWeb.dobles.NotificadorFalso;
import edu.udistrital.ChibchaWeb.dobles.RelojAjustable;
import edu.udistrital.ChibchaWeb.dobles.RepositoriosEnMemoria;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.EstadoCuenta;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.EstadoSolicitudEliminacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CodigoSolicitudEliminacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoSolicitudEliminacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.EliminarPerfilCliente;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ListarSolicitudesEliminacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.OrdenarEliminacionPerfil;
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
    private ListarSolicitudesEliminacion listar;
    private EliminarPerfilCliente eliminar;

    @BeforeEach
    void preparar() {
        repositorios = RepositoriosEnMemoria.conCatalogos();
        repositorios.registrarCuenta(10L, "ana", "Chibcha2026*", "CLIENTE", EstadoCuenta.ACTIVA);
        repositorios.registrarCliente(10L, "CC", "1012345678", "ana@correo.co", "ana");
        reloj = new RelojAjustable(AHORA);
        new OrdenarEliminacionPerfil(repositorios.usuarios(), repositorios.personas(), repositorios.solicitudes(),
                reloj, new NotificadorFalso()).ejecutar("ana", "Ya no necesito el hosting.");
        listar = new ListarSolicitudesEliminacion(repositorios.solicitudes());
        eliminar = new EliminarPerfilCliente(repositorios.solicitudes(), repositorios.usuarios(), reloj);
    }

    @Test
    void cuCli003_fp_laListaMuestraLasSolicitudesPendientes() {
        ResultadoSolicitudEliminacion r = listar.ejecutar();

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
        Long id = listar.ejecutar().solicitudes().getFirst().id();

        ResultadoSolicitudEliminacion r = eliminar.ejecutar(id);

        assertEquals(CodigoSolicitudEliminacion.PERFIL_ELIMINADO, r.codigo());
        var solicitud = repositorios.solicitudesGuardadas().getFirst();
        assertEquals(EstadoSolicitudEliminacion.ATENDIDA, solicitud.estado());
        assertEquals(AHORA, solicitud.fechaAtencion().orElseThrow());
        assertEquals(EstadoCuenta.INACTIVA, repositorios.cuenta("ana").estadoCuenta());
        assertFalse(repositorios.cuenta("ana").estaHabilitado(), "la cuenta eliminada no puede iniciar sesión");
        assertTrue(listar.ejecutar().solicitudes().isEmpty(), "una solicitud atendida sale de la lista");
    }

    @Test
    void cuCli003_fe1_unaSolicitudYaAtendidaNoSeVuelveAAtender() {
        Long id = listar.ejecutar().solicitudes().getFirst().id();
        eliminar.ejecutar(id);

        ResultadoSolicitudEliminacion r = eliminar.ejecutar(id);

        assertEquals(CodigoSolicitudEliminacion.SOLICITUD_NO_PENDIENTE, r.codigo());
    }

    @Test
    void cuCli003_fe2_errorAlConectarALaBaseDeDatos() {
        repositorios.simularFallaDeConexion();

        assertEquals(CodigoSolicitudEliminacion.ERROR_CONEXION_BD, listar.ejecutar().codigo());
        assertEquals(CodigoSolicitudEliminacion.ERROR_CONEXION_BD, eliminar.ejecutar(1L).codigo());
    }
}
