package edu.udistrital.ChibchaWeb.unit.domain;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.EstadoCuenta;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TipoToken;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TokenSeguridad;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Usuario;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Operaciones de TokenSeguridad y de la composición Usuario → TokenSeguridad del modelo v15 (ACC-006).
 *
 * @trace dominio:TokenSeguridad dominio:Usuario CU-ACC-006
 */
class TokenSeguridadTest {
    private static final LocalDateTime EMISION = LocalDateTime.of(2026, 11, 30, 10, 0);

    private static TokenSeguridad token(Usuario cuenta, String codigo) {
        return cuenta.emitirToken(TipoToken.VERIFICACION_CORREO, TokenSeguridad.hashDe(codigo), EMISION, 10);
    }

    @Test
    void elCodigoSeGuardaComoHashYSeComparaPorHash() {
        TokenSeguridad t = token(new Usuario(null, ""), "123456");

        assertNotEquals("123456", t.codigoHash(), "el código en claro no se persiste");
        assertTrue(t.coincide("123456"));
        assertFalse(t.coincide("654321"));
        assertFalse(t.coincide(null));
    }

    @Test
    void esVigenteHastaSuExpiracionYMientrasNoSeUse() {
        TokenSeguridad t = token(new Usuario(null, ""), "123456");

        assertTrue(t.estaVigente(EMISION.plusMinutes(9)));
        assertFalse(t.estaVigente(EMISION.plusMinutes(10)));
        t.marcarUsado();
        assertFalse(t.estaVigente(EMISION.plusMinutes(1)));
    }

    @Test
    void cuentaEnviosEIntentosContraElMaximoParametrizado() {
        TokenSeguridad t = token(new Usuario(null, ""), "123456");
        t.registrarEnvio();
        t.registrarEnvio();
        assertEquals(2, t.enviosRealizados());
        assertFalse(t.superaMaximoEnvios(3));
        t.registrarEnvio();
        assertTrue(t.superaMaximoEnvios(3));

        t.registrarIntentoFallido();
        assertEquals(1, t.intentosRestantes(2));
        t.registrarIntentoFallido();
        assertTrue(t.superaMaximoIntentos(2));
        assertEquals(0, t.intentosRestantes(2));
    }

    @Test
    void reemitirConElTokenVigenteCambiaElCodigoYConservaLosContadores() {
        Usuario cuenta = new Usuario(null, "");
        TokenSeguridad primero = token(cuenta, "111111");
        primero.registrarEnvio();
        primero.registrarIntentoFallido();

        TokenSeguridad segundo = token(cuenta, "222222");

        assertSame(primero, segundo, "un token de verificación por cuenta");
        assertEquals(1, segundo.enviosRealizados());
        assertEquals(1, segundo.intentosFallidos());
        assertFalse(segundo.coincide("111111"));
        assertTrue(segundo.coincide("222222"));
    }

    @Test
    void soloDevuelveElTokenVigenteDelTipoPedido() {
        Usuario cuenta = new Usuario(null, "");
        token(cuenta, "111111");

        assertTrue(cuenta.buscarTokenVigente(TipoToken.VERIFICACION_CORREO, EMISION.plusMinutes(1)).isPresent());
        assertTrue(cuenta.buscarTokenVigente(TipoToken.RECUPERACION_CREDENCIAL, EMISION).isEmpty());
        assertTrue(cuenta.buscarTokenVigente(TipoToken.VERIFICACION_CORREO, EMISION.plusMinutes(11)).isEmpty());
    }

    @Test
    void activarDejaLaCuentaActiva() {
        Usuario cuenta = new Usuario(null, "");
        assertEquals(EstadoCuenta.PENDIENTE_VERIFICACION, cuenta.estadoCuenta());

        cuenta.activar();

        assertEquals(EstadoCuenta.ACTIVA, cuenta.estadoCuenta());
    }
}
