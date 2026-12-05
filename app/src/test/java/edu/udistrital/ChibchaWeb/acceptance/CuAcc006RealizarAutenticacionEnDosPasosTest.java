package edu.udistrital.ChibchaWeb.acceptance;

import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CodigoVerificacionCorreo;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoVerificacionCorreo;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.RealizarAutenticacionEnDosPasos;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ServicioAutenticacionEnDosPasos;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.VerificacionEnCurso;
import edu.udistrital.ChibchaWeb.dobles.GeneradorSecuencial;
import edu.udistrital.ChibchaWeb.dobles.NotificadorFalso;
import edu.udistrital.ChibchaWeb.dobles.RelojAjustable;
import edu.udistrital.ChibchaWeb.dobles.RepositoriosEnMemoria;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Pruebas de aceptación de CU-ACC-006 Realizar Autenticación en Dos Pasos: ramas de DA-ACC-006 (ADR-004) y
 * fragmentos de DS-ACC-006 (límite de envíos, error de red, 3 intentos del código).
 *
 * @trace CU-ACC-006 DS-ACC-006 DA-ACC-006
 */
class CuAcc006RealizarAutenticacionEnDosPasosTest {
    private static final String CORREO = "ana@correo.co";

    private RepositoriosEnMemoria repositorios;
    private RelojAjustable reloj;
    private NotificadorFalso notificador;
    private RealizarAutenticacionEnDosPasos autenticacion;
    private VerificacionEnCurso verificacion;

    @BeforeEach
    void preparar() {
        repositorios = RepositoriosEnMemoria.conCatalogos();
        reloj = new RelojAjustable(LocalDateTime.of(2026, 11, 30, 10, 0));
        notificador = new NotificadorFalso();
        autenticacion = new ServicioAutenticacionEnDosPasos(repositorios.parametros(), reloj, new GeneradorSecuencial(),
                notificador);
        verificacion = VerificacionEnCurso.para(CORREO);
    }

    // ---------------------------------------------------------------- FP
    @Test
    void cuAcc006_fp_codigoCorrectoVerificaElCorreo() {
        ResultadoVerificacionCorreo envio = autenticacion.enviarCodigo(verificacion);

        assertEquals(CodigoVerificacionCorreo.CODIGO_ENVIADO, envio.codigo());
        assertEquals(1, envio.enviosRealizados());
        assertEquals(3, envio.intentosRestantes());
        assertEquals(List.of(CORREO + ":111111"), notificador.enviados(), "el código va al correo");

        ResultadoVerificacionCorreo r = autenticacion.verificarCodigo(verificacion, " 111111 ");

        assertEquals(CodigoVerificacionCorreo.CORREO_VERIFICADO, r.codigo());
        assertTrue(r.exitoso());
        assertTrue(verificacion.correoVerificado(), "postcondición: correoVerificado = true");
    }

    // ---------------------------------------------------------------- FA-1 Reenviar código (envíos < 5)
    @Test
    void cuAcc006_fa1_reenviarGeneraUnCodigoNuevoYAnulaElAnterior() {
        autenticacion.enviarCodigo(verificacion);
        ResultadoVerificacionCorreo reenvio = autenticacion.enviarCodigo(verificacion);

        assertEquals(2, reenvio.enviosRealizados());
        assertEquals(CodigoVerificacionCorreo.CODIGO_INVALIDO, autenticacion.verificarCodigo(verificacion, "111111").codigo());
        assertEquals(CodigoVerificacionCorreo.CORREO_VERIFICADO, autenticacion.verificarCodigo(verificacion, "222222").codigo());
    }

    // ---------------------------------------------------------------- FE-1 Código inválido
    @Test
    void cuAcc006_fe1_codigoInvalidoPermiteReintentar() {
        autenticacion.enviarCodigo(verificacion);

        ResultadoVerificacionCorreo r = autenticacion.verificarCodigo(verificacion, "999999");

        assertEquals(CodigoVerificacionCorreo.CODIGO_INVALIDO, r.codigo());
        assertEquals("El código ingresado no es correcto.", r.mensaje());
        assertEquals(2, r.intentosRestantes());
        assertFalse(verificacion.correoVerificado());
        assertTrue(autenticacion.verificarCodigo(verificacion, "111111").exitoso(), "vuelve al formulario y puede reintentar");
    }

    @Test
    void cuAcc006_fe1_codigoVencidoEsInvalido() {
        autenticacion.enviarCodigo(verificacion);
        reloj.avanzarMinutos(11);

        ResultadoVerificacionCorreo r = autenticacion.verificarCodigo(verificacion, "111111");

        assertEquals(CodigoVerificacionCorreo.CODIGO_INVALIDO, r.codigo());
        assertFalse(verificacion.correoVerificado());
    }

    // ---------------------------------------------------------------- FE-2 Límite de envíos
    @Test
    void cuAcc006_fe2_alcanzarElLimiteDeEnviosNoEnviaMas() {
        for (int i = 0; i < 5; i++) {
            assertEquals(CodigoVerificacionCorreo.CODIGO_ENVIADO, autenticacion.enviarCodigo(verificacion).codigo());
        }

        ResultadoVerificacionCorreo r = autenticacion.enviarCodigo(verificacion);

        assertEquals(CodigoVerificacionCorreo.LIMITE_ENVIOS, r.codigo());
        assertEquals("Se alcanzó el límite de 5 envíos del código.", r.mensaje());
        assertEquals(5, notificador.enviados().size());
    }

    // ---------------------------------------------------------------- FE-3 Cancelar (el cierre es de la GUI)
    /** Cancelar solo cierra el diálogo (dispose, en la GUI): la Capa de Servicios deja el correo sin verificar. */
    @Test
    void cuAcc006_fe3_sinValidarUnCodigoElCorreoQuedaSinVerificar() {
        autenticacion.enviarCodigo(verificacion);

        assertFalse(verificacion.correoVerificado(), "postcondición: correoVerificado = false");
    }

    // ---------------------------------------------------------------- FE-4 Error de red
    @Test
    void cuAcc006_fe4_errorDeRedAlEnviarElCorreo() {
        notificador.simularErrorDeRed();

        ResultadoVerificacionCorreo r = autenticacion.enviarCodigo(verificacion);

        assertEquals(CodigoVerificacionCorreo.ERROR_RED, r.codigo());
        assertEquals("No fue posible contactar el servidor de correo.", r.mensaje());
        assertFalse(verificacion.correoVerificado());
    }

    // ---------------------------------------------------------------- FE-5 Tres intentos (DS-ACC-006, decisión P2)
    @Test
    void cuAcc006_fe5_tresIntentosFallidosAgotanLaVerificacion() {
        autenticacion.enviarCodigo(verificacion);
        autenticacion.verificarCodigo(verificacion, "000001");
        autenticacion.verificarCodigo(verificacion, "000002");
        ResultadoVerificacionCorreo tercero = autenticacion.verificarCodigo(verificacion, "000003");
        assertEquals(0, tercero.intentosRestantes());

        ResultadoVerificacionCorreo r = autenticacion.verificarCodigo(verificacion, "111111");

        assertEquals(CodigoVerificacionCorreo.INTENTOS_AGOTADOS, r.codigo());
        assertEquals("Se agotaron los intentos de verificación.", r.mensaje());
        assertFalse(verificacion.correoVerificado(), "ni con el código correcto");
    }

    // ---------------------------------------------------------------- datos de configuración
    @Test
    void cuAcc006_sinConexionALosParametrosNoSeEnviaNada() {
        repositorios.simularFallaDeConexion();

        ResultadoVerificacionCorreo r = autenticacion.enviarCodigo(verificacion);

        assertEquals(CodigoVerificacionCorreo.ERROR_DATOS, r.codigo());
        assertTrue(notificador.enviados().isEmpty());
    }
}
