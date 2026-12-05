package edu.udistrital.ChibchaWeb.acceptance;

import edu.udistrital.ChibchaWeb.dobles.RepositoriosEnMemoria;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.EstadoCuenta;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoEliminacionEmpleado.Codigo;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.EliminarPerfilEmpleado;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ServicioEliminarPerfilEmpleado;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Pruebas de aceptación de CU-EMP-004 Eliminar Perfil Empleado: ramas de DA-EMP-004 con el borrado del modelo
 * (V3 = a) y la regla del propio perfil (V4 = a). «Cancelar» es de la pantalla.
 *
 * @trace CU-EMP-004 DA-EMP-004
 */
class CuEmp004EliminarPerfilEmpleadoTest {
    private RepositoriosEnMemoria repositorios;
    private EliminarPerfilEmpleado eliminar;

    @BeforeEach
    void preparar() {
        repositorios = RepositoriosEnMemoria.conCatalogos();
        repositorios.registrarCuenta(7L, "pruiz", "Chibcha2026*", "EMPLEADO", EstadoCuenta.ACTIVA);
        repositorios.registrarEmpleado(7L, "79000007", "pedro@chibchaweb.co", "pruiz", "EMP-007");
        eliminar = new ServicioEliminarPerfilEmpleado(repositorios.usuarios(), repositorios.personas());
    }

    @Test
    void cuEmp004_fp_seBorranElEmpleadoYSuCuenta() {
        assertEquals(Codigo.PERFIL_ELIMINADO, eliminar.eliminarPerfilEmpleado("pruiz", "rrhh").codigo());

        assertTrue(repositorios.personasGuardadas().isEmpty());
        assertTrue(repositorios.usuarios().buscarPorNombreUsuario("pruiz").isEmpty(), "la cuenta también se borra");
    }

    @Test
    void cuEmp004_fe1_noSePuedeEliminarElPropioPerfil() {
        assertEquals(Codigo.PROPIO_PERFIL, eliminar.eliminarPerfilEmpleado("pruiz", "PRUIZ").codigo());

        assertEquals(1, repositorios.personasGuardadas().size());
    }

    @Test
    void cuEmp004_fe2_errorAlConectarALaBaseDeDatos() {
        repositorios.simularFallaDeConexion();

        assertEquals(Codigo.ERROR_CONEXION_BD, eliminar.eliminarPerfilEmpleado("pruiz", "rrhh").codigo());
    }

    @Test
    void cuEmp004_fe3_elEmpleadoDebeExistir() {
        assertEquals(Codigo.PERFIL_NO_ENCONTRADO, eliminar.eliminarPerfilEmpleado("nadie", "rrhh").codigo());
    }
}
