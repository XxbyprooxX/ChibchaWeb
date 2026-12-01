package edu.udistrital.ChibchaWeb.vista.principal;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Una excepción que nadie atrapó en el hilo de Swing termina en un mensaje al usuario, no en silencio. */
class ManejadorErroresInesperadosTest {
    private final List<String> mostrados = new ArrayList<>();

    @Test
    void muestraElMensajeDeLaExcepcion() throws Exception {
        var manejador = new ManejadorErroresInesperados((titulo, mensaje) -> mostrados.add(titulo + "|" + mensaje), true);

        javax.swing.SwingUtilities.invokeAndWait(
                () -> manejador.uncaughtException(Thread.currentThread(), new IllegalStateException("sin nivel 1")));

        assertEquals(List.of(ManejadorErroresInesperados.TITULO + "|" + ManejadorErroresInesperados.MENSAJE
                + "sin nivel 1"), mostrados);
    }

    @Test
    void sinMensajeMuestraElTipoDeError() {
        assertEquals("NullPointerException", ManejadorErroresInesperados.detalle(new NullPointerException()));
    }

    @Test
    void siElCuadroDeMensajeFallaNoLanzaOtraExcepcion() throws Exception {
        var manejador = new ManejadorErroresInesperados((t, m) -> {
            throw new IllegalStateException("sin pantalla");
        }, true);

        javax.swing.SwingUtilities.invokeAndWait(() -> assertDoesNotThrow(
                () -> manejador.uncaughtException(Thread.currentThread(), new RuntimeException("x"))));
    }

    @Test
    void sinPantallaSoloRegistra() {
        var manejador = new ManejadorErroresInesperados((t, m) -> mostrados.add(m), false);

        manejador.uncaughtException(Thread.currentThread(), new RuntimeException("x"));

        assertTrue(mostrados.isEmpty());
    }
}
