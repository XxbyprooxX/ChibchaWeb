package edu.udistrital.ChibchaWeb.acceptance;

import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CodigoCrearPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CodigoResultadoValidacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.DatosPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoCrearPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoValidacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.SolicitudValidacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.TipoPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.CrearPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ServicioAutenticacionEnDosPasos;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ServicioCrearPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.RealizarAutenticacionEnDosPasos;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.RegistroEnCurso;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ServicioValidarDatos;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ValidarDatos;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.VerificacionEnCurso;
import edu.udistrital.ChibchaWeb.dobles.AlmacenContingenciaFalso;
import edu.udistrital.ChibchaWeb.dobles.GeneradorSecuencial;
import edu.udistrital.ChibchaWeb.dobles.AlmacenContingenciaFalso;
import edu.udistrital.ChibchaWeb.dobles.NotificadorFalso;
import edu.udistrital.ChibchaWeb.dobles.AlmacenContingenciaFalso;
import edu.udistrital.ChibchaWeb.dobles.PasarelaPagoFalsa;
import edu.udistrital.ChibchaWeb.dobles.AlmacenContingenciaFalso;
import edu.udistrital.ChibchaWeb.dobles.RelojAjustable;
import edu.udistrital.ChibchaWeb.dobles.AlmacenContingenciaFalso;
import edu.udistrital.ChibchaWeb.dobles.RepositoriosEnMemoria;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Cliente;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.EstadoCuenta;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Usuario;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Pruebas de aceptación de CU-ACC-004 Crear Perfil: ramas de DA-ACC-004 (ADR-004) con las decisiones Q1 = a
 * (guardar en la base) y Q2 = a (3 rechazos de datos cierran el registro).
 *
 * @trace CU-ACC-004 DS-ACC-004 DA-ACC-004
 */
class CuAcc004CrearPerfilTest {
    private static final String SAL = "sal-de-prueba";

    private RepositoriosEnMemoria repositorios;
    private RelojAjustable reloj;
    private AlmacenContingenciaFalso contingencia;
    private CrearPerfil crearPerfil;
    private RealizarAutenticacionEnDosPasos autenticacion;
    private RegistroEnCurso registro;

    @BeforeEach
    void preparar() {
        repositorios = RepositoriosEnMemoria.conCatalogos();
        reloj = new RelojAjustable(LocalDateTime.of(2026, 11, 30, 10, 0));
        ValidarDatos validarDatos = new ServicioValidarDatos(repositorios.catalogos(), repositorios.personas(),
                repositorios.usuarios(), new PasarelaPagoFalsa(), reloj);
        contingencia = new AlmacenContingenciaFalso();
        crearPerfil = new ServicioCrearPerfil(validarDatos, repositorios.catalogos(), repositorios.personas(),
                repositorios.roles(), repositorios.parametros(), () -> SAL, contingencia);
        autenticacion = new ServicioAutenticacionEnDosPasos(repositorios.parametros(), reloj, new GeneradorSecuencial(),
                new NotificadorFalso());
        registro = RegistroEnCurso.nuevo();
    }

    private static SolicitudValidacion solicitud(DatosPerfil datos) {
        return SolicitudValidacion.alCrear(TipoPerfil.CLIENTE, datos);
    }

    private VerificacionEnCurso correoVerificado(String correo) {
        VerificacionEnCurso verificacion = VerificacionEnCurso.para(correo);
        autenticacion.enviarCodigo(verificacion);
        autenticacion.verificarCodigo(verificacion, "111111");
        return verificacion;
    }

    // ---------------------------------------------------------------- FP
    @Test
    void cuAcc004_fp_datosValidosYCorreoVerificadoGuardanClienteYCuenta() {
        DatosPerfil datos = CuAcc005ValidarDatosTest.clienteValido();
        assertTrue(crearPerfil.validarRegistro(registro, solicitud(datos)).valido());

        ResultadoCrearPerfil r = crearPerfil.crearPerfilCliente(solicitud(datos), correoVerificado(datos.correo));

        assertEquals(CodigoCrearPerfil.PERFIL_CREADO, r.codigo(), r.mensaje());
        assertEquals("Su perfil fue creado. Ya puede iniciar sesión con el usuario \"lgomez\".", r.mensaje());
        Cliente guardado = assertInstanceOf(Cliente.class, repositorios.personasGuardadas().getFirst());
        Usuario cuenta = guardado.cuenta();
        assertEquals(EstadoCuenta.ACTIVA, cuenta.estadoCuenta(), "correo verificado → cuenta activa");
        assertEquals("CLIENTE", cuenta.rol().orElseThrow().codigo());
        assertEquals(SAL, cuenta.sal(), "sal del generador (RNF-07)");
        assertTrue(cuenta.verificarCredencial(datos.credencial));
        assertEquals(1, guardado.tarjetas().size());
        assertEquals(1, guardado.sitiosWeb().size());
    }

    // ---------------------------------------------------------------- FE-1 datos inválidos (< 3 intentos)
    @Test
    void cuAcc004_fe1_datosInvalidosMuestranErrorYPermitenCorregir() {
        DatosPerfil datos = CuAcc005ValidarDatosTest.clienteValido();
        datos.correo = "sin-arroba";

        ResultadoValidacion r = crearPerfil.validarRegistro(registro, solicitud(datos));

        assertEquals(CodigoResultadoValidacion.ESTRUCTURA_NO_VALIDA, r.codigo());
        assertFalse(registro.cerrado(), "¿Intentos fallidos < 3? = Sí: vuelve al formulario");
        assertTrue(repositorios.personasGuardadas().isEmpty());
    }

    // ---------------------------------------------------------------- FE-2 tercer rechazo (Q2 = a)
    @Test
    void cuAcc004_fe2_tercerRechazoCierraElRegistro() {
        DatosPerfil datos = CuAcc005ValidarDatosTest.clienteValido();
        datos.correo = "sin-arroba";
        crearPerfil.validarRegistro(registro, solicitud(datos));
        crearPerfil.validarRegistro(registro, solicitud(datos));
        assertFalse(registro.cerrado());

        crearPerfil.validarRegistro(registro, solicitud(datos));

        assertTrue(registro.cerrado(), "¿Intentos fallidos < 3? = No: se cierra y se muestra el inicio");
    }

    @Test
    void cuAcc004_fe2_unErrorDeBaseDeDatosNoCuentaComoRechazo() {
        repositorios.simularFallaDeConexion();
        DatosPerfil datos = CuAcc005ValidarDatosTest.clienteValido();
        for (int i = 0; i < 3; i++) {
            crearPerfil.validarRegistro(registro, solicitud(datos));
        }
        assertFalse(registro.cerrado());
    }

    // ---------------------------------------------------------------- FE-3 correo no verificado
    @Test
    void cuAcc004_fe3_correoNoVerificadoNoGuardaNada() {
        DatosPerfil datos = CuAcc005ValidarDatosTest.clienteValido();
        VerificacionEnCurso sinVerificar = VerificacionEnCurso.para(datos.correo);
        autenticacion.enviarCodigo(sinVerificar);

        ResultadoCrearPerfil r = crearPerfil.crearPerfilCliente(solicitud(datos), sinVerificar);

        assertEquals(CodigoCrearPerfil.CORREO_NO_VERIFICADO, r.codigo());
        assertEquals("No se creó el perfil porque el correo electrónico no fue verificado.", r.mensaje());
        assertTrue(repositorios.personasGuardadas().isEmpty());
    }

    @Test
    void cuAcc004_fe3_elCorreoVerificadoDebeSerElDelFormulario() {
        DatosPerfil datos = CuAcc005ValidarDatosTest.clienteValido();

        ResultadoCrearPerfil r = crearPerfil.crearPerfilCliente(solicitud(datos), correoVerificado("otro@correo.co"));

        assertEquals(CodigoCrearPerfil.CORREO_NO_VERIFICADO, r.codigo());
        assertTrue(repositorios.personasGuardadas().isEmpty());
    }

    // ---------------------------------------------------------------- FE-4 error de base de datos
    @Test
    void cuAcc004_fe4_errorDeBaseDeDatosAlGuardar() {
        DatosPerfil datos = CuAcc005ValidarDatosTest.clienteValido();
        VerificacionEnCurso verificacion = correoVerificado(datos.correo);
        repositorios.simularFallaAlGuardar();

        ResultadoCrearPerfil r = crearPerfil.crearPerfilCliente(solicitud(datos), verificacion);

        assertEquals(CodigoCrearPerfil.ERROR_CONEXION_BD, r.codigo());
        assertEquals("No fue posible establecer conexión con la base de datos.", r.mensaje());
        assertTrue(repositorios.personasGuardadas().isEmpty());
    }

    /** Strategy de contingencia (plan v16, 4.2): sin base, los datos del cliente van al archivo cifrado. */
    @Test
    void cuAcc004_fe4_losDatosDelClienteVanAlArchivoDeContingencia() {
        DatosPerfil datos = CuAcc005ValidarDatosTest.clienteValido();
        VerificacionEnCurso verificacion = correoVerificado(datos.correo);
        repositorios.simularFallaAlGuardar();

        crearPerfil.crearPerfilCliente(solicitud(datos), verificacion);

        assertEquals(1, contingencia.leerPendientes().size());
        Cliente pendiente = contingencia.leerPendientes().getFirst();
        assertEquals(datos.identificacion, pendiente.identificacion());
        assertEquals(datos.correo, pendiente.correo());
        assertEquals("lgomez", pendiente.cuenta().nombreUsuario());
        assertEquals(1, pendiente.tarjetas().size());
    }

    @Test
    void cuAcc004_fp_conBaseDisponibleNoSeUsaLaContingencia() {
        DatosPerfil datos = CuAcc005ValidarDatosTest.clienteValido();

        crearPerfil.crearPerfilCliente(solicitud(datos), correoVerificado(datos.correo));

        assertTrue(contingencia.leerPendientes().isEmpty());
    }

    // ---------------------------------------------------------------- ref ACC-005 dentro de crearPerfil
    @Test
    void cuAcc004_losDatosSeVuelvenAValidarAntesDeGuardar() {
        DatosPerfil datos = CuAcc005ValidarDatosTest.clienteValido();
        VerificacionEnCurso verificacion = correoVerificado(datos.correo);
        datos.telefono = "abc";

        ResultadoCrearPerfil r = crearPerfil.crearPerfilCliente(solicitud(datos), verificacion);

        assertEquals(CodigoCrearPerfil.DATOS_NO_VALIDOS, r.codigo());
        assertTrue(repositorios.personasGuardadas().isEmpty());
    }
}
