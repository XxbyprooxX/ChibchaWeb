package edu.udistrital.ChibchaWeb.vista.principal;

import edu.udistrital.ChibchaWeb.vista.componentes.Mensajes;

import java.awt.GraphicsEnvironment;
import java.util.function.BiConsumer;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.SwingUtilities;

/**
 * Último recurso para las excepciones no controladas (defectos, no flujos del modelo): las pantallas manejan los
 * errores de negocio y de base de datos de cada CU; si aun así algo se escapa en el hilo de Swing, el usuario ve un
 * mensaje en lugar de una pantalla que no responde y el detalle queda en el registro.
 */
public final class ManejadorErroresInesperados implements Thread.UncaughtExceptionHandler {
    static final String TITULO = "Error inesperado";
    static final String MENSAJE = "Ocurrió un error inesperado y la operación no se completó.\nDetalle: ";

    private static final Logger LOG = Logger.getLogger(ManejadorErroresInesperados.class.getName());

    private final BiConsumer<String, String> mostrar;
    private final boolean hayPantalla;

    /** Muestra el error con {@link Mensajes#error} si hay pantalla. */
    public ManejadorErroresInesperados() {
        this((titulo, mensaje) -> Mensajes.error(null, titulo, mensaje), !GraphicsEnvironment.isHeadless());
    }

    /** Las pruebas inyectan dónde se muestra el mensaje. */
    ManejadorErroresInesperados(BiConsumer<String, String> mostrar, boolean hayPantalla) {
        this.mostrar = mostrar;
        this.hayPantalla = hayPantalla;
    }

    /** Lo instala para todos los hilos (incluido el de eventos de Swing). */
    public static void instalar() {
        Thread.setDefaultUncaughtExceptionHandler(new ManejadorErroresInesperados());
    }

    @Override
    public void uncaughtException(Thread hilo, Throwable error) {
        LOG.log(Level.SEVERE, "Excepción no controlada en el hilo " + hilo.getName(), error);
        if (!hayPantalla) {
            return;
        }
        String mensaje = MENSAJE + detalle(error);
        if (SwingUtilities.isEventDispatchThread()) {
            mostrarSinFallar(mensaje);
        } else {
            SwingUtilities.invokeLater(() -> mostrarSinFallar(mensaje));
        }
    }

    /** Texto del error para el usuario: su mensaje o, si no tiene, el nombre del tipo. */
    public static String detalle(Throwable error) {
        String texto = error.getMessage();
        return texto == null || texto.isBlank() ? error.getClass().getSimpleName() : texto;
    }

    private void mostrarSinFallar(String mensaje) {
        try {
            mostrar.accept(TITULO, mensaje);
        } catch (RuntimeException e) {
            // Si el propio cuadro de mensaje falla no se vuelve a intentar (evita un ciclo de errores).
            LOG.log(Level.SEVERE, "No se pudo mostrar el error inesperado", e);
        }
    }
}
