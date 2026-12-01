package edu.udistrital.ChibchaWeb.acceptance;

import edu.udistrital.ChibchaWeb.dobles.RepositoriosEnMemoria;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.AlcancePermiso;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.EstadoCuenta;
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
 * Pruebas de aceptación de CU-CONS-004 Consultar Empleado (DA-CONS-004) con el Proxy de protección.
 *
 * @trace CU-CONS-004 DA-CONS-004
 */
class CuCons004ConsultarEmpleadoTest {
    private RepositoriosEnMemoria repositorios;
    private IServicioConsultas consultas;
    private Long idPedro;
    private Long idOtro;

    @BeforeEach
    void preparar() {
        repositorios = RepositoriosEnMemoria.conCatalogos();
        repositorios.registrarCuenta(1L, "admin", "Chibcha2026*", "ADMINISTRADOR", EstadoCuenta.ACTIVA);
        repositorios.otorgar("ADMINISTRADOR", TipoConsulta.EMPLEADOS.codigoOperacion(), AlcancePermiso.TODOS);
        repositorios.registrarCuenta(7L, "pruiz", "Chibcha2026*", "EMPLEADO", EstadoCuenta.ACTIVA);
        repositorios.otorgar("EMPLEADO", TipoConsulta.EMPLEADOS.codigoOperacion(), AlcancePermiso.PROPIO);
        idPedro = repositorios.registrarEmpleado(7L, "79000007", "pedro@chibchaweb.co", "pruiz", "EMP-007").id().orElseThrow();
        idOtro = repositorios.registrarEmpleado(8L, "79000008", "otro@chibchaweb.co", "otroemp", "EMP-008").id().orElseThrow();
        consultas = new ProxyAutorizacionConsultas(new ServicioConsultas(repositorios.personas()),
                repositorios.usuarios(), repositorios.personas());
    }

    private static List<String> usuarios(List<ResumenPersona> lista) {
        return lista.stream().map(ResumenPersona::nombreUsuario).sorted().toList();
    }

    @Test
    void cuCons004_fp_conAlcanceTodosSeListanYSeDetallan() {
        assertEquals(List.of("otroemp", "pruiz"), usuarios(consultas.consultarEmpleados("admin", CriterioBusqueda.todos())));
        assertEquals("pruiz", consultas.consultarDetalleEmpleado("admin", idPedro).nombreUsuario());
    }

    @Test
    void cuCons004_fa1_elEmpleadoSoloSeVeASiMismo() {
        assertEquals(List.of("pruiz"), usuarios(consultas.consultarEmpleados("pruiz", CriterioBusqueda.todos())));
        assertSinPermiso(() -> consultas.consultarDetalleEmpleado("pruiz", idOtro));
    }

    @Test
    void cuCons004_fe2_errorAlConectarALaBaseDeDatos() {
        repositorios.simularFallaDeConexion();

        assertErrorBd(() -> consultas.consultarEmpleados("admin", CriterioBusqueda.todos()));
        assertErrorBd(() -> consultas.consultarDetalleEmpleado("admin", idPedro));
    }

    @Test
    void cuCons004_fe1_sinResultados() {
        assertTrue(consultas.consultarEmpleados("admin",
                new CriterioBusqueda(CriterioBusqueda.Campo.TELEFONO, "999")).isEmpty());
    }

    @Test
    void cuCons004_fe3_unaSesionInexistenteNoConsulta() {
        assertSinPermiso(() -> consultas.consultarEmpleados("nadie", CriterioBusqueda.todos()));
    }

    private static void assertSinPermiso(Executable consulta) {
        assertEquals(ConsultaRechazada.Motivo.SIN_PERMISO, assertThrows(ConsultaRechazada.class, consulta).motivo());
    }

    private static void assertErrorBd(Executable consulta) {
        assertEquals(ConsultaRechazada.Motivo.ERROR_CONEXION_BD, assertThrows(ConsultaRechazada.class, consulta).motivo());
    }
}
