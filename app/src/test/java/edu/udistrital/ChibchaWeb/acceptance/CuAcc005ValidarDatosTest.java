package edu.udistrital.ChibchaWeb.acceptance;

import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CodigoResultadoValidacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.DatosPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoValidacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.SolicitudValidacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.TipoPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ValidarDatos;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.VerificarTarjeta;
import edu.udistrital.ChibchaWeb.dobles.PasarelaPagoFalsa;
import edu.udistrital.ChibchaWeb.dobles.RelojFijo;
import edu.udistrital.ChibchaWeb.dobles.RepositoriosEnMemoria;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Pruebas de aceptación de CU-ACC-005 Validar Datos. Un test por flujo derivado de DA-ACC-005 (ADR-004).
 * Postcondición de todos los flujos: el resultado trae el código exacto del DA y es válido solo con DATOS_VALIDOS.
 *
 * @trace CU-ACC-005 DS-ACC-005 DA-ACC-005
 */
class CuAcc005ValidarDatosTest {
    private RepositoriosEnMemoria repositorios;
    private PasarelaPagoFalsa pasarela;
    private ValidarDatos validarDatos;

    @BeforeEach
    void preparar() {
        repositorios = RepositoriosEnMemoria.conCatalogos();
        pasarela = new PasarelaPagoFalsa();
        VerificarTarjeta verificarTarjeta = new VerificarTarjeta(pasarela, new RelojFijo(LocalDate.of(2026, 11, 30)));
        validarDatos = new ValidarDatos(repositorios.catalogos(), repositorios.personas(), repositorios.usuarios(),
                verificarTarjeta);
    }

    // ---------------------------------------------------------------- FP
    @Test
    void cuAcc005_fp_clienteConDatosYTarjetaValidos() {
        ResultadoValidacion r = validarDatos.ejecutar(SolicitudValidacion.alCrear(TipoPerfil.CLIENTE, clienteValido()));

        assertEquals(CodigoResultadoValidacion.DATOS_VALIDOS, r.codigo());
        assertTrue(r.valido());
        assertEquals("", r.mensaje());
        assertTrue(pasarela.consultada(), "la tarjeta del cliente se valida ante la franquicia");
    }

    // ---------------------------------------------------------------- FA-1
    @Test
    void cuAcc005_fa1_empleadoValidoNoVerificaTarjeta() {
        ResultadoValidacion r = validarDatos.ejecutar(SolicitudValidacion.alCrear(TipoPerfil.EMPLEADO, empleadoValido()));

        assertEquals(CodigoResultadoValidacion.DATOS_VALIDOS, r.codigo());
        assertFalse(pasarela.consultada(), "¿Es Cliente? = No: no se verifica tarjeta");
    }

    @Test
    void cuAcc005_fa1_distribuidorValidoNoVerificaTarjeta() {
        ResultadoValidacion r = validarDatos.ejecutar(SolicitudValidacion.alCrear(TipoPerfil.DISTRIBUIDOR, distribuidorValido()));

        assertEquals(CodigoResultadoValidacion.DATOS_VALIDOS, r.codigo());
        assertFalse(pasarela.consultada());
    }

    // ---------------------------------------------------------------- FE-1
    @Test
    void cuAcc005_fe1_estructuraNoValida() {
        DatosPerfil d = clienteValido();
        d.correo = "correo-sin-arroba";
        d.codigoPlan = null;

        ResultadoValidacion r = validarDatos.ejecutar(SolicitudValidacion.alCrear(TipoPerfil.CLIENTE, d));

        assertEquals(CodigoResultadoValidacion.ESTRUCTURA_NO_VALIDA, r.codigo());
        assertFalse(r.valido());
        assertTrue(r.mensaje().contains("El correo electrónico no tiene un formato válido."), r.mensaje());
        assertTrue(r.mensaje().contains("Seleccione el paquete de hosting y el plan de pago."), r.mensaje());
        assertFalse(pasarela.consultada(), "con estructura inválida no se sigue a la tarjeta");
    }

    @Test
    void cuAcc005_fe1_estructuraSegunElRol() {
        DatosPerfil d = empleadoValido();
        d.codigoEmpleado = "E-1";

        ResultadoValidacion r = validarDatos.ejecutar(SolicitudValidacion.alCrear(TipoPerfil.EMPLEADO, d));

        assertEquals(CodigoResultadoValidacion.ESTRUCTURA_NO_VALIDA, r.codigo());
        assertTrue(r.mensaje().contains("El ID de empleado debe tener el formato EMP-000."), r.mensaje());
    }

    @Test
    void cuAcc005_fe1_contrasenaDebilOSinConfirmar() {
        DatosPerfil d = clienteValido();
        d.confirmacionCredencial = "Otra#2026x";

        ResultadoValidacion r = validarDatos.ejecutar(SolicitudValidacion.alCrear(TipoPerfil.CLIENTE, d));

        assertEquals(CodigoResultadoValidacion.ESTRUCTURA_NO_VALIDA, r.codigo());
        assertTrue(r.mensaje().contains("La confirmación de la contraseña no coincide."), r.mensaje());
    }

    // ---------------------------------------------------------------- FE-2
    @Test
    void cuAcc005_fe2_datosYaRegistrados() {
        repositorios.registrarCliente(42L, "CC", "1012345678", "ana@chibchaweb.co", "anaperez");
        DatosPerfil d = clienteValido();
        d.identificacion = "1012345678";
        d.correo = "ANA@chibchaweb.co";

        ResultadoValidacion r = validarDatos.ejecutar(SolicitudValidacion.alCrear(TipoPerfil.CLIENTE, d));

        assertEquals(CodigoResultadoValidacion.DATOS_YA_REGISTRADOS, r.codigo());
        assertEquals("Ya existe un perfil registrado con: identificación, correo electrónico.", r.mensaje());
    }

    @Test
    void cuAcc005_fe2_alModificarNoSeCuentaASiMisma() {
        repositorios.registrarCliente(42L, "CC", "1012345678", "ana@chibchaweb.co", "anaperez");
        DatosPerfil d = clienteValido();
        d.identificacion = "1012345678";
        d.correo = "ana@chibchaweb.co";
        d.nombreUsuario = "anaperez";
        d.incluyeCredencial = false;
        d.incluyeTarjeta = false;

        ResultadoValidacion r = validarDatos.ejecutar(SolicitudValidacion.alModificar(TipoPerfil.CLIENTE, d, 42L));

        assertEquals(CodigoResultadoValidacion.DATOS_VALIDOS, r.codigo(), r.mensaje());
    }

    @Test
    void cuAcc005_fe2_usuarioYCodigosDeEmpleadoYDistribuidorRepetidos() {
        repositorios.registrarEmpleado(7L, "1022334455", "pedro@chibchaweb.co", "pruiz", "EMP-001");
        repositorios.registrarDistribuidor(8L, "900111222-3", "redes@correo.co", "redes", "DIS-001");
        DatosPerfil empleado = empleadoValido();
        empleado.nombreUsuario = "PRuiz";
        empleado.codigoEmpleado = "EMP-001";
        DatosPerfil distribuidor = distribuidorValido();
        distribuidor.codigoDistribuidor = "DIS-001";

        assertEquals("Ya existe un perfil registrado con: usuario, ID de empleado.",
                validarDatos.ejecutar(SolicitudValidacion.alCrear(TipoPerfil.EMPLEADO, empleado)).mensaje());
        assertEquals("Ya existe un perfil registrado con: ID de distribuidor.",
                validarDatos.ejecutar(SolicitudValidacion.alCrear(TipoPerfil.DISTRIBUIDOR, distribuidor)).mensaje());
    }

    @Test
    void cuAcc005_fe2_alModificarUnDistribuidorConservaSuPropioCodigo() {
        repositorios.registrarDistribuidor(8L, "900123456-7", "laura@correo.co", "lgomez", "DIS-099");
        DatosPerfil d = distribuidorValido();
        d.incluyeCredencial = false;

        ResultadoValidacion r = validarDatos.ejecutar(SolicitudValidacion.alModificar(TipoPerfil.DISTRIBUIDOR, d, 8L));

        assertEquals(CodigoResultadoValidacion.DATOS_VALIDOS, r.codigo(), r.mensaje());
    }

    // ---------------------------------------------------------------- FE-3
    @Test
    void cuAcc005_fe3_tarjetaNoValida() {
        DatosPerfil d = clienteValido();
        d.numeroTarjeta = "4111111111111112";

        ResultadoValidacion r = validarDatos.ejecutar(SolicitudValidacion.alCrear(TipoPerfil.CLIENTE, d));

        assertEquals(CodigoResultadoValidacion.TARJETA_NO_VALIDA, r.codigo());
        assertEquals("El número de tarjeta no supera la verificación de dígito de control.", r.mensaje());
    }

    @Test
    void cuAcc005_fe3_laFranquiciaRechazaLaTarjeta() {
        pasarela.rechazar();

        ResultadoValidacion r = validarDatos.ejecutar(SolicitudValidacion.alCrear(TipoPerfil.CLIENTE, clienteValido()));

        assertEquals(CodigoResultadoValidacion.TARJETA_NO_VALIDA, r.codigo());
    }

    @Test
    void cuAcc005_fe3_alModificarConTarjetaNuevaSeVerificaEsaTarjeta() {
        repositorios.registrarCliente(42L, "CC", "1098765432", "laura@correo.co", "lgomez");
        DatosPerfil d = clienteValido();
        d.incluyeCredencial = false;
        d.anioVencimiento = 2020;

        ResultadoValidacion r = validarDatos.ejecutar(SolicitudValidacion.alModificar(TipoPerfil.CLIENTE, d, 42L));

        assertEquals(CodigoResultadoValidacion.TARJETA_NO_VALIDA, r.codigo(), "la tarjeta guardada no oculta la nueva");
        assertEquals("La tarjeta está vencida.", r.mensaje());
    }

    /** D6 (decisión (a), ADR-006): como DS-ACC-005, la tarjeta sin franquicia es "tarjeta no válida" (FE-3). */
    @Test
    void cuAcc005_fe3_tarjetaDiligenciadaSinFranquicia() {
        repositorios.registrarCliente(42L, "CC", "1098765432", "laura@correo.co", "lgomez");
        DatosPerfil d = clienteValido();
        d.incluyeCredencial = false;
        d.codigoFranquicia = null;

        ResultadoValidacion r = validarDatos.ejecutar(SolicitudValidacion.alModificar(TipoPerfil.CLIENTE, d, 42L));

        assertEquals(CodigoResultadoValidacion.TARJETA_NO_VALIDA, r.codigo(), r.mensaje());
        assertEquals("Seleccione la franquicia de la tarjeta (VISA, MASTERCARD o DINERS).", r.mensaje());
    }

    @Test
    void cuAcc005_fe4_sinCategoriasDeDistribuidorSaleComoErrorDeDatosSinExcepcion() {
        ValidarDatos sinCategorias = new ValidarDatos(repositorios.catalogosSinCategorias(), repositorios.personas(),
                repositorios.usuarios(), new VerificarTarjeta(pasarela, new RelojFijo(LocalDate.of(2026, 11, 30))));

        ResultadoValidacion r = sinCategorias.ejecutar(
                SolicitudValidacion.alCrear(TipoPerfil.DISTRIBUIDOR, distribuidorValido()));

        assertEquals(CodigoResultadoValidacion.ERROR_CONEXION_BD, r.codigo());
        assertEquals("No hay categorías de distribuidor activas.", r.mensaje());
    }

    // ---------------------------------------------------------------- FE-4
    @Test
    void cuAcc005_fe4_errorConexionBaseDatos() {
        repositorios.simularFallaDeConexion();

        ResultadoValidacion r = validarDatos.ejecutar(SolicitudValidacion.alCrear(TipoPerfil.CLIENTE, clienteValido()));

        assertEquals(CodigoResultadoValidacion.ERROR_CONEXION_BD, r.codigo());
        assertFalse(r.valido());
    }

    // ---------------------------------------------------------------- datos de prueba
    private static DatosPerfil comunes() {
        DatosPerfil d = new DatosPerfil();
        d.codigoTipoIdentificacion = "CC";
        d.identificacion = "1098765432";
        d.nombreCompleto = "Laura Gómez";
        d.correo = "laura@correo.co";
        d.telefono = "3001234567";
        d.nombreUsuario = "lgomez";
        d.credencial = "Clave#2026a";
        d.confirmacionCredencial = "Clave#2026a";
        d.incluyeCredencial = true;
        return d;
    }

    static DatosPerfil clienteValido() {
        DatosPerfil d = comunes();
        d.direccionLinea = "Calle 26 # 13-19";
        d.direccionCiudad = "Bogotá";
        d.direccionDepartamento = "Cundinamarca";
        d.direccionPais = "Colombia";
        d.codigoPlan = "ORO";
        d.codigoPeriodoPago = "ANU";
        d.incluyeTarjeta = true;
        d.codigoFranquicia = "VISA";
        d.numeroTarjeta = "4111111111111111";
        d.nombreTitular = "LAURA GOMEZ";
        d.mesVencimiento = 12;
        d.anioVencimiento = 2028;
        d.codigoSeguridad = "123";
        return d;
    }

    static DatosPerfil empleadoValido() {
        DatosPerfil d = comunes();
        d.codigoEmpleado = "EMP-099";
        d.codigoArea = "SOP";
        d.numeroNivelSoporte = 1;
        return d;
    }

    static DatosPerfil distribuidorValido() {
        DatosPerfil d = comunes();
        d.codigoTipoIdentificacion = "NIT";
        d.identificacion = "900123456-7";
        d.codigoDistribuidor = "DIS-099";
        return d;
    }
}
