package edu.udistrital.ChibchaWeb.presentation.componentes;

import edu.udistrital.ChibchaWeb.presentation.tema.Tema;

import javax.swing.BorderFactory;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.Window;

/**
 * Cuadros de mensaje del sistema según los diagramas de actividades:
 * éxito/aviso con "Aceptar", error de datos con "Reintentar"/"Salir", confirmación "Confirmar"/"Cancelar".
 */
public final class Mensajes {
    public enum Tipo { EXITO, ERROR, ADVERTENCIA, INFO }

    private Mensajes() {
    }

    private static int mostrar(Component padre, Tipo tipo, String titulo, String mensaje, String... botones) {
        Window ventana = Componentes.ventanaDe(padre);
        JDialog d = new JDialog(ventana, titulo, java.awt.Dialog.ModalityType.APPLICATION_MODAL);
        final int[] eleccion = {-1};
        Color color;
        Color suave;
        String simbolo;
        switch (tipo) {
            case EXITO -> { color = Tema.EXITO; suave = Tema.EXITO_SUAVE; simbolo = "✓"; }
            case ERROR -> { color = Tema.ERROR; suave = Tema.ERROR_SUAVE; simbolo = "!"; }
            case ADVERTENCIA -> { color = Tema.ADVERTENCIA; suave = Tema.ADVERTENCIA_SUAVE; simbolo = "?"; }
            default -> { color = Tema.INFO; suave = Tema.INFO_SUAVE; simbolo = "i"; }
        }
        JPanel raiz = new JPanel(new BorderLayout(16, 0));
        raiz.setBackground(Tema.SUPERFICIE);
        raiz.setBorder(BorderFactory.createEmptyBorder(22, 24, 18, 24));
        JPanel icono = new JPanel(new BorderLayout());
        icono.setOpaque(false);
        icono.add(new Avatar(simbolo, 40, suave, color, true), BorderLayout.NORTH);
        raiz.add(icono, BorderLayout.WEST);

        JPanel cuerpo = new JPanel(new BorderLayout(0, 6));
        cuerpo.setOpaque(false);
        JLabel t = new JLabel(titulo);
        t.setFont(Tema.subtitulo());
        t.setForeground(Tema.TEXTO);
        cuerpo.add(t, BorderLayout.NORTH);
        String html = mensaje.replace("&", "&amp;").replace("<", "&lt;").replace("\n", "<br>");
        JLabel m = new JLabel("<html><div style='width:300px'>" + html + "</div></html>");
        m.setFont(Tema.normal());
        m.setForeground(Tema.TEXTO_SECUNDARIO);
        cuerpo.add(Componentes.fijarTamanoHtml(m), BorderLayout.CENTER);
        raiz.add(cuerpo, BorderLayout.CENTER);

        JPanel acciones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        acciones.setOpaque(false);
        acciones.setBorder(BorderFactory.createEmptyBorder(18, 0, 0, 0));
        for (int i = 0; i < botones.length; i++) {
            int indice = i;
            Boton.Variante v = i == 0 ? Boton.Variante.PRIMARIO : Boton.Variante.SECUNDARIO;
            Boton b = new Boton(botones[i], v, e -> {
                eleccion[0] = indice;
                d.dispose();
            });
            acciones.add(b);
            if (i == 0) {
                d.getRootPane().setDefaultButton(b);
            }
        }
        java.util.List<java.awt.Component> orden = new java.util.ArrayList<>(java.util.Arrays.asList(acciones.getComponents()));
        java.util.Collections.reverse(orden);
        acciones.removeAll();
        orden.forEach(acciones::add);
        raiz.add(acciones, BorderLayout.SOUTH);
        d.setContentPane(raiz);
        d.setResizable(false);
        d.pack();
        d.setLocationRelativeTo(ventana);
        d.setVisible(true);
        return eleccion[0];
    }

    public static void exito(Component padre, String titulo, String mensaje) {
        mostrar(padre, Tipo.EXITO, titulo, mensaje, "Aceptar");
    }

    public static void info(Component padre, String titulo, String mensaje) {
        mostrar(padre, Tipo.INFO, titulo, mensaje, "Aceptar");
    }

    public static void advertencia(Component padre, String titulo, String mensaje) {
        mostrar(padre, Tipo.ADVERTENCIA, titulo, mensaje, "Aceptar");
    }

    public static void error(Component padre, String titulo, String mensaje) {
        mostrar(padre, Tipo.ERROR, titulo, mensaje, "Aceptar");
    }

    /** "Mostrar mensaje de error de base de datos con opción Aceptar". */
    public static void errorBaseDatos(Component padre, String detalle) {
        mostrar(padre, Tipo.ERROR, "Error de base de datos",
                "No fue posible completar la operación por un problema con la base de datos.\n" + detalle, "Aceptar");
    }

    /** "Mostrar mensaje de error de red con opción Aceptar". */
    public static void errorRed(Component padre, String detalle) {
        mostrar(padre, Tipo.ERROR, "Error de red", detalle, "Aceptar");
    }

    /** "Mostrar mensaje de error en los datos con opciones: Reintentar y Salir". Devuelve true si reintenta. */
    public static boolean errorDatosReintentar(Component padre, String detalle) {
        return mostrar(padre, Tipo.ERROR, "Error en los datos", detalle, "Reintentar", "Salir") == 0;
    }

    /** "Mostrar mensaje de búsqueda sin resultados con opción Finalizar". */
    public static void sinResultados(Component padre, String detalle) {
        mostrar(padre, Tipo.INFO, "Búsqueda sin resultados", detalle, "Finalizar");
    }

    /** Confirmación genérica; devuelve true si se elige la primera opción. */
    public static boolean confirmar(Component padre, String titulo, String mensaje, String si, String no) {
        return mostrar(padre, Tipo.ADVERTENCIA, titulo, mensaje, si, no) == 0;
    }
}
