package edu.udistrital.ChibchaWeb.acceptance;

import edu.udistrital.ChibchaWeb.dobles.RepositoriosEnMemoria;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.ParametroSistema;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CodigoCargaInterfaz;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoCargaInterfaz;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.CargarInterfaz;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ServicioCargarInterfaz;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Pruebas de aceptación de CU-ACC-001 Cargar Interfaz: el camino de DA-ACC-001 y las ramas de error de la decisión
 * S2 = a. ACC-001 no tiene DS: trazabilidad CU → DA → dominio (ADR-006).
 *
 * @trace CU-ACC-001 DA-ACC-001
 */
class CuAcc001CargarInterfazTest {
    private final RepositoriosEnMemoria repositorios = RepositoriosEnMemoria.conCatalogos();

    // ---------------------------------------------------------------- FP
    @Test
    void cuAcc001_fp_conLosDatosDeLaEmpresaSeMuestranLasOpcionesDeAcceso() {
        ResultadoCargaInterfaz r = new ServicioCargarInterfaz(repositorios.parametros(), repositorios.roles()).cargarInterfaz();

        assertEquals(CodigoCargaInterfaz.INTERFAZ_CARGADA, r.codigo());
        assertTrue(r.exitoso());
    }

    // ---------------------------------------------------------------- FE-1 (S2 = a)
    @Test
    void cuAcc001_fe1_faltanDatosInicialesDeLaEmpresa() {
        repositorios.quitarParametros();

        ResultadoCargaInterfaz r = new ServicioCargarInterfaz(repositorios.parametros(), repositorios.roles()).cargarInterfaz();

        assertEquals(CodigoCargaInterfaz.DATOS_INICIALES_INCOMPLETOS, r.codigo());
        assertFalse(r.exitoso());
        assertTrue(r.mensaje().contains(ParametroSistema.MAX_INTENTOS_SESION), r.mensaje());
    }

    @Test
    void cuAcc001_fe1_unParametroNoNumericoTambienEsDatoIncompleto() {
        ResultadoCargaInterfaz r = new ServicioCargarInterfaz(codigo -> Optional.of(
                new ParametroSistema(1L, codigo, codigo, codigo.equals(ParametroSistema.ROL_CLIENTE) ? "CLIENTE" : "diez")),
                repositorios.roles()).cargarInterfaz();

        assertEquals(CodigoCargaInterfaz.DATOS_INICIALES_INCOMPLETOS, r.codigo());
        assertTrue(r.mensaje().contains("no es numérico"), r.mensaje());
    }

    @Test
    void cuAcc001_fe1_faltaElRolDeLosClientesNuevos() {
        ResultadoCargaInterfaz r = new ServicioCargarInterfaz(codigo -> codigo.equals(ParametroSistema.ROL_CLIENTE)
                ? Optional.empty() : repositorios.parametros().buscarPorCodigo(codigo), repositorios.roles()).cargarInterfaz();

        assertEquals(CodigoCargaInterfaz.DATOS_INICIALES_INCOMPLETOS, r.codigo());
        assertTrue(r.mensaje().contains(ParametroSistema.ROL_CLIENTE), r.mensaje());
    }

    @Test
    void cuAcc001_fe1_unUmbralEnCeroNoEsValido() {
        ResultadoCargaInterfaz r = new ServicioCargarInterfaz(codigo -> codigo.equals(ParametroSistema.VIGENCIA_TOKEN_MINUTOS)
                ? Optional.of(new ParametroSistema(1L, codigo, codigo, "0")) : repositorios.parametros().buscarPorCodigo(codigo),
                repositorios.roles()).cargarInterfaz();

        assertEquals(CodigoCargaInterfaz.DATOS_INICIALES_INCOMPLETOS, r.codigo());
        assertTrue(r.mensaje().contains(ParametroSistema.VIGENCIA_TOKEN_MINUTOS), r.mensaje());
    }

    @Test
    void cuAcc001_fe1_elRolDeLosClientesNuevosDebeExistir() {
        ResultadoCargaInterfaz r = new ServicioCargarInterfaz(repositorios.parametros(), codigo -> Optional.empty()).cargarInterfaz();

        assertEquals(CodigoCargaInterfaz.DATOS_INICIALES_INCOMPLETOS, r.codigo());
        assertTrue(r.mensaje().contains("no existe"), r.mensaje());
    }

    // ---------------------------------------------------------------- FE-2 (S2 = a)
    @Test
    void cuAcc001_fe2_errorAlConectarALaBaseDeDatos() {
        repositorios.simularFallaDeConexion();

        ResultadoCargaInterfaz r = new ServicioCargarInterfaz(repositorios.parametros(), repositorios.roles()).cargarInterfaz();

        assertEquals(CodigoCargaInterfaz.ERROR_CONEXION_BD, r.codigo());
        assertEquals("No fue posible establecer conexión con la base de datos.", r.mensaje());
    }
}
