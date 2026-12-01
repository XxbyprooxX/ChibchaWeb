package edu.udistrital.ChibchaWeb.acceptance;

import edu.udistrital.ChibchaWeb.dobles.RepositoriosEnMemoria;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.AlcancePermiso;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.EstadoCuenta;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.AlcanceConsulta;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ConsultaRechazada;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CriterioBusqueda;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResumenPersona;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.TipoConsulta;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.IServicioConsultas;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ProxyAutorizacionConsultas;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ServicioConsultas;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Pruebas de aceptación de CU-CONS-002 Consultar Cliente: ramas de DA-CONS-002 y el Proxy de protección del modelo
 * (alcance TODOS o PROPIO según el rol, decisión R1).
 *
 * @trace CU-CONS-002 DA-CONS-002
 */
class CuCons002ConsultarClienteTest {
    private RepositoriosEnMemoria repositorios;
    private IServicioConsultas consultas;
    private Long idAna;

    @BeforeEach
    void preparar() {
        repositorios = RepositoriosEnMemoria.conCatalogos();
        repositorios.registrarCuenta(1L, "admin", "Chibcha2026*", "ADMINISTRADOR", EstadoCuenta.ACTIVA);
        repositorios.otorgar("ADMINISTRADOR", TipoConsulta.CLIENTES.codigoOperacion(), AlcancePermiso.TODOS);
        repositorios.registrarCuenta(10L, "ana", "Chibcha2026*", "CLIENTE", EstadoCuenta.ACTIVA);
        repositorios.otorgar("CLIENTE", TipoConsulta.CLIENTES.codigoOperacion(), AlcancePermiso.PROPIO);
        idAna = repositorios.registrarCliente(10L, "CC", "1012345678", "ana@correo.co", "ana").id().orElseThrow();
        repositorios.registrarCliente(11L, "CC", "1012345679", "beto@correo.co", "beto");
        repositorios.registrarCuenta(12L, "dist", "Chibcha2026*", "DISTRIBUIDOR", EstadoCuenta.ACTIVA);
        consultas = new ProxyAutorizacionConsultas(new ServicioConsultas(repositorios.personas()),
                repositorios.usuarios(), repositorios.personas());
    }

    private static List<String> usuarios(List<ResumenPersona> lista) {
        return lista.stream().map(ResumenPersona::nombreUsuario).sorted().toList();
    }

    @Test
    void cuCons002_fp_conAlcanceTodosSeListanLosClientesQueCumplenElCriterio() {
        assertEquals(List.of("ana", "beto"), usuarios(consultas.consultarClientes("admin", CriterioBusqueda.todos())));
        assertEquals(List.of("beto"), usuarios(consultas.consultarClientes("admin",
                new CriterioBusqueda(CriterioBusqueda.Campo.CORREO, "BETO@"))));
    }

    @Test
    void cuCons002_fp_masDetallesDevuelveLaVistaDetallada() {
        ResumenPersona detalle = consultas.consultarDetalleCliente("admin", idAna);

        assertEquals("ana", detalle.nombreUsuario());
        assertEquals("ana@correo.co", detalle.correo());
    }

    @Test
    void cuCons002_fa1_conAlcancePropioElClienteSoloSeVeASiMismo() {
        assertEquals(AlcanceConsulta.PROPIO, consultas.alcance("ana", TipoConsulta.CLIENTES));
        assertEquals(List.of("ana"), usuarios(consultas.consultarClientes("ana", CriterioBusqueda.todos())));
        assertEquals("ana", consultas.consultarDetalleCliente("ana", idAna).nombreUsuario());
    }

    @Test
    void cuCons002_fa1_conAlcancePropioNoSePuedeVerElDetalleDeOtro() {
        Long idBeto = repositorios.personasGuardadas().stream()
                .filter(p -> p.cuenta().nombreUsuario().equals("beto")).findFirst().orElseThrow().id().orElseThrow();

        assertSinPermiso(() -> consultas.consultarDetalleCliente("ana", idBeto));
    }

    @Test
    void cuCons002_fe1_busquedaSinResultadosDevuelveListaVacia() {
        assertTrue(consultas.consultarClientes("admin",
                new CriterioBusqueda(CriterioBusqueda.Campo.NOMBRE, "nadie con este nombre")).isEmpty());
    }

    @Test
    void cuCons002_fe2_errorAlConectarALaBaseDeDatos() {
        repositorios.simularFallaDeConexion();

        assertErrorBd(() -> consultas.consultarClientes("admin", CriterioBusqueda.todos()));
    }

    @Test
    void cuCons002_fe3_unRolSinPermisoNoConsulta() {
        assertEquals(AlcanceConsulta.NINGUNO, consultas.alcance("dist", TipoConsulta.CLIENTES));
        assertSinPermiso(() -> consultas.consultarClientes("dist", CriterioBusqueda.todos()));
    }

    private static void assertSinPermiso(Executable consulta) {
        assertEquals(ConsultaRechazada.Motivo.SIN_PERMISO, assertThrows(ConsultaRechazada.class, consulta).motivo());
    }

    private static void assertErrorBd(Executable consulta) {
        assertEquals(ConsultaRechazada.Motivo.ERROR_CONEXION_BD, assertThrows(ConsultaRechazada.class, consulta).motivo());
    }
}
