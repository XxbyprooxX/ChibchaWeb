package edu.udistrital.ChibchaWeb.acceptance;

import edu.udistrital.ChibchaWeb.dobles.PasarelaPagoFalsa;
import edu.udistrital.ChibchaWeb.dobles.RelojAjustable;
import edu.udistrital.ChibchaWeb.dobles.RepositoriosEnMemoria;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Cliente;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.EstadoCuenta;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Usuario;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.DatosPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoModificacionPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoModificacionPerfil.Codigo;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ModificarPerfilCliente;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ServicioModificarPerfilCliente;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ServicioValidarDatos;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ValidarDatos;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Pruebas de aceptación de CU-CLI-002 Modificar Perfil Cliente: ramas de DA-CLI-002 (incluye ACC-005) con lo que deja
 * editar la GUI presentada (decisión U1 = a).
 *
 * @trace CU-CLI-002 DA-CLI-002
 */
class CuCli002ModificarPerfilClienteTest {
    private RepositoriosEnMemoria repositorios;
    private ModificarPerfilCliente modificar;

    @BeforeEach
    void preparar() {
        repositorios = RepositoriosEnMemoria.conCatalogos();
        repositorios.registrarCuenta(10L, "anap", "Chibcha2026*", "CLIENTE", EstadoCuenta.ACTIVA);
        repositorios.registrarCliente(10L, "CC", "1012345678", "ana@correo.co", "anap");
        repositorios.registrarCliente(11L, "CC", "1099999999", "otro@correo.co", "otro");
        RelojAjustable reloj = new RelojAjustable(LocalDateTime.of(2026, 11, 30, 10, 0));
        ValidarDatos validar = new ServicioValidarDatos(repositorios.catalogos(), repositorios.personas(), repositorios.usuarios(),
                new PasarelaPagoFalsa(), reloj);
        modificar = new ServicioModificarPerfilCliente(repositorios.usuarios(), repositorios.personas(), repositorios.catalogos(),
                validar, () -> "sal-nueva");
    }

    /** Datos actuales de «anap» en el formulario, sin tarjeta ni contraseña nuevas. */
    private static DatosPerfil datosActuales() {
        DatosPerfil d = new DatosPerfil();
        d.codigoTipoIdentificacion = "CC";
        d.identificacion = "1012345678";
        d.nombreCompleto = "Ana Pérez";
        d.correo = "ana@correo.co";
        d.telefono = "3001112233";
        d.direccionLinea = "Cra 7 # 40-62";
        d.direccionCiudad = "Bogotá";
        d.direccionDepartamento = "Cundinamarca";
        d.direccionPais = "Colombia";
        d.nombreUsuario = "anap";
        d.codigoPlan = "ORO";
        d.codigoPeriodoPago = "ANU";
        return d;
    }

    private Cliente ana() {
        return (Cliente) repositorios.personasGuardadas().stream()
                .filter(p -> p.cuenta().nombreUsuario().equals("anap")).findFirst().orElseThrow();
    }

    @Test
    void cuCli002_fp_losDatosPersonalesValidosQuedanGuardados() {
        DatosPerfil d = datosActuales();
        d.correo = "ana.nueva@correo.co";
        d.telefono = "3109998877";
        d.direccionLinea = "Calle 80 # 15-20";

        ResultadoModificacionPerfil r = modificar.modificarPerfilCliente("anap", d);

        assertEquals(Codigo.CAMBIOS_GUARDADOS, r.codigo());
        assertEquals("ana.nueva@correo.co", ana().correo());
        assertEquals("3109998877", ana().telefono());
        assertEquals("Calle 80 # 15-20", ana().direccion().orElseThrow().linea());
        assertEquals(1, ana().tarjetas().size(), "sin tarjeta nueva conserva la que tenía");
    }

    @Test
    void cuCli002_fa1_unaContrasenaNuevaSeGuardaConSalNueva() {
        DatosPerfil d = datosActuales();
        d.credencial = "Nueva#2026b";
        d.confirmacionCredencial = "Nueva#2026b";
        d.incluyeCredencial = true;

        assertEquals(Codigo.CAMBIOS_GUARDADOS, modificar.modificarPerfilCliente("anap", d).codigo());

        Usuario cuenta = ana().cuenta();
        assertEquals("sal-nueva", cuenta.sal());
        assertEquals(Usuario.calcularHash("sal-nueva", "Nueva#2026b"), cuenta.hashCredencial());
    }

    @Test
    void cuCli002_fa2_unaTarjetaNuevaPasaASerLaPredeterminada() {
        DatosPerfil d = datosActuales();
        d.incluyeTarjeta = true;
        d.codigoFranquicia = "MASTERCARD";
        d.numeroTarjeta = "5555555555554444";
        d.nombreTitular = "ANA PEREZ";
        d.mesVencimiento = 10;
        d.anioVencimiento = 2030;
        d.codigoSeguridad = "123";

        assertEquals(Codigo.CAMBIOS_GUARDADOS, modificar.modificarPerfilCliente("anap", d).codigo());

        assertEquals(2, ana().tarjetas().size());
        assertEquals("5555555555554444", ana().obtenerTarjetaPredeterminada().orElseThrow().numero());
        assertEquals(1, ana().tarjetas().stream().filter(t -> t.esPredeterminada()).count());
    }

    @Test
    void cuCli002_fa3_elNombreDeUsuarioCambia() {
        DatosPerfil d = datosActuales();
        d.nombreUsuario = "ana.perez";

        assertEquals(Codigo.CAMBIOS_GUARDADOS, modificar.modificarPerfilCliente("anap", d).codigo());

        assertEquals("ana.perez", repositorios.usuarios().buscarPorNombreUsuario("ana.perez").orElseThrow().nombreUsuario());
    }

    @Test
    void cuCli002_fe1_datosNoValidosNoSeGuardan() {
        DatosPerfil d = datosActuales();
        d.correo = "correo-sin-arroba";

        ResultadoModificacionPerfil r = modificar.modificarPerfilCliente("anap", d);

        assertEquals(Codigo.DATOS_NO_VALIDOS, r.codigo());
        assertEquals("ana@correo.co", ana().correo(), "nada cambia si los datos no son válidos");
    }

    @Test
    void cuCli002_fe1_unCorreoDeOtroClienteEsDatoYaRegistrado() {
        DatosPerfil d = datosActuales();
        d.correo = "otro@correo.co";

        ResultadoModificacionPerfil r = modificar.modificarPerfilCliente("anap", d);

        assertEquals(Codigo.DATOS_NO_VALIDOS, r.codigo());
        assertTrue(r.mensaje().toLowerCase().contains("correo"), r.mensaje());
    }

    @Test
    void cuCli002_fe2_errorAlConectarALaBaseDeDatos() {
        repositorios.simularFallaDeConexion();

        assertEquals(Codigo.ERROR_CONEXION_BD, modificar.modificarPerfilCliente("anap", datosActuales()).codigo());
    }

    @Test
    void cuCli002_fe3_laSesionDebeSerDeUnCliente() {
        assertEquals(Codigo.PERFIL_NO_ENCONTRADO, modificar.modificarPerfilCliente("nadie", datosActuales()).codigo());
    }
}
