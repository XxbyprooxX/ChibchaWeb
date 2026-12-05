package edu.udistrital.ChibchaWeb.acceptance;

import edu.udistrital.ChibchaWeb.dobles.RepositoriosEnMemoria;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.EstadoCuenta;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoEliminacionDistribuidor.Codigo;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.EliminarPerfilDistribuidor;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ServicioEliminarPerfilDistribuidor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Pruebas de aceptación de CU-DIST-004 Eliminar Perfil Distribuidor: ramas de DA-DIST-004 (almacenes Distribuidor y
 * Usuario; decisión T4 = a, borrado del distribuidor y su cuenta).
 *
 * @trace CU-DIST-004 DA-DIST-004
 */
class CuDist004EliminarPerfilDistribuidorTest {
    private RepositoriosEnMemoria repositorios;
    private EliminarPerfilDistribuidor eliminar;

    @BeforeEach
    void preparar() {
        repositorios = RepositoriosEnMemoria.conCatalogos();
        repositorios.registrarCuenta(9L, "redes", "Chibcha2026*", "DISTRIBUIDOR", EstadoCuenta.ACTIVA);
        repositorios.registrarDistribuidor(9L, "900111222-3", "ventas@redes.co", "redes", "DIS-009");
        eliminar = new ServicioEliminarPerfilDistribuidor(repositorios.usuarios(), repositorios.personas());
    }

    @Test
    void cuDist004_fp_seBorranElDistribuidorYSuCuenta() {
        assertEquals(Codigo.PERFIL_ELIMINADO, eliminar.eliminarPerfilDistribuidor("redes").codigo());

        assertTrue(repositorios.personasGuardadas().isEmpty());
        assertTrue(repositorios.usuarios().buscarPorNombreUsuario("redes").isEmpty(), "la cuenta también se borra");
    }

    @Test
    void cuDist004_fe1_errorAlConectarALaBaseDeDatos() {
        repositorios.simularFallaDeConexion();

        assertEquals(Codigo.ERROR_CONEXION_BD, eliminar.eliminarPerfilDistribuidor("redes").codigo());
    }

    @Test
    void cuDist004_fe2_elDistribuidorDebeExistir() {
        assertEquals(Codigo.PERFIL_NO_ENCONTRADO, eliminar.eliminarPerfilDistribuidor("nadie").codigo());
    }
}
