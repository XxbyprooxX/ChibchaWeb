package edu.udistrital.ChibchaWeb.acceptance;

import edu.udistrital.ChibchaWeb.dobles.RepositoriosEnMemoria;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.AlcancePermiso;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.EstadoCuenta;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ConsultaRechazada;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CriterioBusqueda;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResumenPersona;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.TipoConsulta;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ConsultarDistribuidor;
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
 * Pruebas de aceptación de CU-CONS-003 Consultar Distribuidor (DA-CONS-003) con el Proxy de protección.
 *
 * @trace CU-CONS-003 DA-CONS-003
 */
class CuCons003ConsultarDistribuidorTest {
    private RepositoriosEnMemoria repositorios;
    private ConsultarDistribuidor consultas;
    private Long idRedes;
    private Long idOtro;

    @BeforeEach
    void preparar() {
        repositorios = RepositoriosEnMemoria.conCatalogos();
        repositorios.registrarCuenta(1L, "rrhh", "Chibcha2026*", "RRHH", EstadoCuenta.ACTIVA);
        repositorios.otorgar("RRHH", TipoConsulta.DISTRIBUIDORES.codigoOperacion(), AlcancePermiso.TODOS);
        repositorios.registrarCuenta(9L, "redes", "Chibcha2026*", "DISTRIBUIDOR", EstadoCuenta.ACTIVA);
        repositorios.otorgar("DISTRIBUIDOR", TipoConsulta.DISTRIBUIDORES.codigoOperacion(), AlcancePermiso.PROPIO);
        idRedes = repositorios.registrarDistribuidor(9L, "900111222-3", "ventas@redes.co", "redes", "DIS-009")
                .id().orElseThrow();
        idOtro = repositorios.registrarDistribuidor(10L, "900333444-5", "otro@redes.co", "otrodist", "DIS-010")
                .id().orElseThrow();
        consultas = new ProxyAutorizacionConsultas(new ServicioConsultas(repositorios.personas()),
                repositorios.usuarios(), repositorios.personas());
    }

    private static List<String> usuarios(List<ResumenPersona> lista) {
        return lista.stream().map(ResumenPersona::nombreUsuario).sorted().toList();
    }

    @Test
    void cuCons003_fp_conAlcanceTodosSeListanYSeDetallan() {
        assertEquals(List.of("otrodist", "redes"), usuarios(consultas.consultarDistribuidores("rrhh", CriterioBusqueda.todos())));
        assertEquals("redes", consultas.consultarDetalleDistribuidor("rrhh", idRedes).nombreUsuario());
    }

    @Test
    void cuCons003_fa1_elDistribuidorSoloSeVeASiMismo() {
        assertEquals(List.of("redes"), usuarios(consultas.consultarDistribuidores("redes", CriterioBusqueda.todos())));
    }

    @Test
    void cuCons003_fa1_elDistribuidorNoPuedeVerElDetalleDeOtro() {
        assertSinPermiso(() -> consultas.consultarDetalleDistribuidor("redes", idOtro));
    }

    @Test
    void cuCons003_fe2_errorAlConectarALaBaseDeDatos() {
        repositorios.simularFallaDeConexion();

        assertErrorBd(() -> consultas.consultarDistribuidores("rrhh", CriterioBusqueda.todos()));
        assertErrorBd(() -> consultas.consultarDetalleDistribuidor("rrhh", idRedes));
    }

    @Test
    void cuCons003_fe1_sinResultados() {
        assertTrue(consultas.consultarDistribuidores("rrhh",
                new CriterioBusqueda(CriterioBusqueda.Campo.IDENTIFICACION, "000")).isEmpty());
    }

    @Test
    void cuCons003_fe3_unRolSinPermisoNoConsulta() {
        repositorios.registrarCuenta(20L, "cliente", "Chibcha2026*", "CLIENTE", EstadoCuenta.ACTIVA);

        assertSinPermiso(() -> consultas.consultarDistribuidores("cliente", CriterioBusqueda.todos()));
    }

    private static void assertSinPermiso(Executable consulta) {
        assertEquals(ConsultaRechazada.Motivo.SIN_PERMISO, assertThrows(ConsultaRechazada.class, consulta).motivo());
    }

    private static void assertErrorBd(Executable consulta) {
        assertEquals(ConsultaRechazada.Motivo.ERROR_CONEXION_BD, assertThrows(ConsultaRechazada.class, consulta).motivo());
    }
}
