package edu.udistrital.ChibchaWeb.integration;

import edu.udistrital.ChibchaWeb.controlador.puertos.ServiciosPresentacion;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Cliente;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.EstadoSolicitudEliminacion;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.SolicitudEliminacion;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.AlmacenDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.Sesion;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.EstadoCuenta;
import edu.udistrital.ChibchaWeb.modelo.persistencia.RepositorioSolicitudesEliminacionJpa;
import edu.udistrital.ChibchaWeb.modelo.persistencia.RepositorioUsuariosJpa;
import jakarta.persistence.EntityManagerFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * CLI-004 y CLI-003 por el camino de la aplicación: OrdenarEliminacionPanel / SolicitudesEliminacionPanel → puertos
 * (controladores) → casos de uso → dominio → PostgreSQL, con el espejo en la GUI (U2 = a).
 *
 * @trace CU-CLI-003 CU-CLI-004 DA-CLI-003 DA-CLI-004
 */
class EliminacionPerfilClienteDesdeLaGuiTest {
    private static final String CLAVE = "Clave#2026a";
    private static EntityManagerFactory fabrica;
    private static ServiciosPresentacion servicios;
    private final AlmacenDatos almacen = AlmacenDatos.get();

    @BeforeAll
    static void preparar() {
        fabrica = BaseDePruebas.fabrica("pruebas_gui_cli003");
        servicios = BaseDePruebas.servicios(fabrica);
    }

    @AfterAll
    static void cerrar() {
        if (fabrica != null) {
            fabrica.close();
        }
    }

    @AfterEach
    void cerrarSesion() {
        Sesion.cerrar();
    }

    private Cliente clienteGui(String usuario) {
        return (Cliente) almacen.buscarUsuario(usuario).orElseThrow().getPersona();
    }

    private void registrarCliente(String usuario, String correo, String identificacion) throws Exception {
        BaseDePruebas.registrarCliente(servicios, usuario, correo, identificacion, CLAVE);
    }

    @Test
    void cuCli003_laSolicitudDeLaDemostracionEstaEnPostgreSQLYEnLaListaSinDuplicarse() throws Exception {
        List<SolicitudEliminacion> lista = servicios.eliminarPerfilCliente().solicitudesEliminacion();

        assertTrue(lista.stream().anyMatch(s -> s.getEstado() == EstadoSolicitudEliminacion.PENDIENTE));
        long enLaGui = almacen.solicitudesEliminacion.stream().filter(s -> lista.contains(s)).count();
        assertEquals(lista.size(), enLaGui, "las solicitudes listadas son las mismas de la GUI");
        assertEquals(lista.size(), new RepositorioSolicitudesEliminacionJpa(fabrica).buscarPendientes().size());
    }

    @Test
    void cuCli004_yCli003_elClientePideLaEliminacionYElAdministradorLaAtiende() throws Exception {
        registrarCliente("slara1", "sofia.lara1@correo.co", "1077200001");
        Cliente cliente = clienteGui("slara1");
        var ordenar = servicios.ordenarEliminacionPerfilCliente();
        assertNull(ordenar.solicitudPendiente(cliente));

        SolicitudEliminacion pedida = ordenar.ordenarEliminacion(cliente, "Cierro mi empresa.");

        assertTrue(almacen.solicitudesEliminacion.contains(pedida), "la solicitud se ve en la GUI");
        assertNotNull(servicios.ordenarEliminacionPerfilCliente().solicitudPendiente(cliente));
        assertThrows(ExcepcionNegocio.class, () -> ordenar.ordenarEliminacion(cliente, "otra vez"));

        var eliminar = servicios.eliminarPerfilCliente();
        SolicitudEliminacion enLaLista = eliminar.solicitudesEliminacion().stream()
                .filter(s -> s.getSolicitante() == cliente).findFirst().orElseThrow();
        eliminar.atenderEliminacion(enLaLista);

        assertEquals(EstadoCuenta.INACTIVA,
                new RepositorioUsuariosJpa(fabrica).buscarPorNombreUsuario("slara1").orElseThrow().estadoCuenta());
        assertTrue(almacen.buscarUsuario("slara1").isEmpty(), "el cliente sale de la GUI");
        assertThrows(ExcepcionNegocio.class,
                () -> servicios.iniciarSesion().iniciarSesion("slara1", CLAVE.toCharArray()));
        assertTrue(eliminar.solicitudesEliminacion().stream().noneMatch(s -> s.getSolicitante() == cliente));
    }
}
