package edu.udistrital.ChibchaWeb.acceptance;

import edu.udistrital.ChibchaWeb.dobles.PasarelaPagoFalsa;
import edu.udistrital.ChibchaWeb.dobles.RelojAjustable;
import edu.udistrital.ChibchaWeb.dobles.RepositoriosEnMemoria;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Empleado;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.EstadoCuenta;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Usuario;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.DatosPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoModificacionPerfil.Codigo;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ModificarPerfilEmpleado;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ServicioModificarPerfilEmpleado;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ServicioValidarDatos;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ValidarDatos;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Pruebas de aceptación de CU-EMP-003 Modificar Perfil Empleado: ramas de DA-EMP-003 (incluye ACC-005) con lo que deja
 * editar la GUI presentada (decisión V1 = a).
 *
 * @trace CU-EMP-003 DA-EMP-003
 */
class CuEmp003ModificarPerfilEmpleadoTest {
    private RepositoriosEnMemoria repositorios;
    private ModificarPerfilEmpleado modificar;

    @BeforeEach
    void preparar() {
        repositorios = RepositoriosEnMemoria.conCatalogos();
        repositorios.registrarCuenta(7L, "pruiz", "Chibcha2026*", "EMPLEADO", EstadoCuenta.ACTIVA);
        repositorios.registrarEmpleado(7L, "79000007", "pedro@chibchaweb.co", "pruiz", "EMP-007");
        repositorios.registrarEmpleado(8L, "79000008", "otro@chibchaweb.co", "otroemp", "EMP-008");
        ValidarDatos validar = new ServicioValidarDatos(repositorios.catalogos(), repositorios.personas(), repositorios.usuarios(),
                new PasarelaPagoFalsa(), new RelojAjustable(LocalDateTime.of(2026, 11, 30, 10, 0)));
        modificar = new ServicioModificarPerfilEmpleado(repositorios.usuarios(), repositorios.personas(), repositorios.catalogos(),
                validar, () -> "sal-nueva");
    }

    /** Datos actuales de «pruiz» en el formulario. */
    private static DatosPerfil datosActuales() {
        DatosPerfil d = new DatosPerfil();
        d.codigoTipoIdentificacion = "CC";
        d.identificacion = "79000007";
        d.nombreCompleto = "Pedro Ruiz";
        d.correo = "pedro@chibchaweb.co";
        d.telefono = "3001112233";
        d.nombreUsuario = "pruiz";
        d.codigoEmpleado = "EMP-007";
        d.codigoArea = "FAC";
        return d;
    }

    private Empleado pruiz() {
        return (Empleado) repositorios.personasGuardadas().stream()
                .filter(p -> p.cuenta().nombreUsuario().equals("pruiz")).findFirst().orElseThrow();
    }

    @Test
    void cuEmp003_fp_losDatosValidosQuedanActualizados() {
        DatosPerfil d = datosActuales();
        d.correo = "pedro.ruiz@chibchaweb.co";
        d.telefono = "3109998877";

        assertEquals(Codigo.CAMBIOS_GUARDADOS, modificar.modificarPerfilEmpleado("pruiz", d).codigo());

        assertEquals("pedro.ruiz@chibchaweb.co", pruiz().correo());
        assertEquals("3109998877", pruiz().telefono());
    }

    @Test
    void cuEmp003_fa1_unaContrasenaNuevaSeGuardaConSalNueva() {
        DatosPerfil d = datosActuales();
        d.credencial = "Nueva#2026b";
        d.confirmacionCredencial = "Nueva#2026b";
        d.incluyeCredencial = true;

        assertEquals(Codigo.CAMBIOS_GUARDADOS, modificar.modificarPerfilEmpleado("pruiz", d).codigo());

        assertEquals(Usuario.calcularHash("sal-nueva", "Nueva#2026b"), pruiz().cuenta().hashCredencial());
    }

    @Test
    void cuEmp003_fa2_alPasarASoporteRecibeNivelYElRolDelArea() {
        DatosPerfil d = datosActuales();
        d.codigoArea = "SOP";
        d.numeroNivelSoporte = 2;

        assertEquals(Codigo.CAMBIOS_GUARDADOS, modificar.modificarPerfilEmpleado("pruiz", d).codigo());

        assertEquals("SOP", pruiz().area().codigo());
        assertEquals(2, pruiz().nivelSoporte().orElseThrow().numero());
        assertEquals("SOPORTE", pruiz().cuenta().rol().orElseThrow().codigo());
    }

    @Test
    void cuEmp003_fe1_unCodigoDeOtroEmpleadoNoSeGuarda() {
        DatosPerfil d = datosActuales();
        d.codigoEmpleado = "EMP-008";

        var r = modificar.modificarPerfilEmpleado("pruiz", d);

        assertEquals(Codigo.DATOS_NO_VALIDOS, r.codigo());
        assertEquals("EMP-007", pruiz().codigoEmpleado());
    }

    @Test
    void cuEmp003_fe1_elNivelSoloEsParaSoporte() {
        DatosPerfil d = datosActuales();
        d.numeroNivelSoporte = 1;

        var r = modificar.modificarPerfilEmpleado("pruiz", d);

        assertEquals(Codigo.DATOS_NO_VALIDOS, r.codigo());
        assertTrue(pruiz().nivelSoporte().isEmpty());
    }

    @Test
    void cuEmp003_fe2_errorAlConectarALaBaseDeDatos() {
        repositorios.simularFallaDeConexion();

        assertEquals(Codigo.ERROR_CONEXION_BD, modificar.modificarPerfilEmpleado("pruiz", datosActuales()).codigo());
    }

    @Test
    void cuEmp003_fe3_elEmpleadoDebeExistir() {
        assertEquals(Codigo.PERFIL_NO_ENCONTRADO, modificar.modificarPerfilEmpleado("nadie", datosActuales()).codigo());
    }
}
