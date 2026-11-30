package edu.udistrital.ChibchaWeb.presentation.componentes;

import edu.udistrital.ChibchaWeb.presentation.tema.Tema;

import javax.swing.BorderFactory;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSeparator;
import java.awt.Component;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

/**
 * Constructor fluido de formularios sobre GridBagLayout. Organiza etiquetas encima de los campos
 * en N columnas proporcionales, con secciones y campos de ancho completo.
 */
public class FormularioBuilder {
    private final JPanel panel = new JPanel(new GridBagLayout());
    private final int columnas;
    private int fila;
    private int columna;

    public FormularioBuilder(int columnas) {
        this.columnas = columnas;
        panel.setOpaque(false);
    }

    private void saltarFila() {
        if (columna > 0) {
            fila += 2;
            columna = 0;
        }
    }

    public FormularioBuilder seccion(String titulo, String descripcion) {
        saltarFila();
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.gridy = fila++;
        c.gridwidth = columnas;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;
        c.insets = new Insets(fila > 1 ? 18 : 0, 0, 2, 0);
        JLabel t = new JLabel(titulo);
        t.setFont(Tema.subtitulo());
        t.setForeground(Tema.TEXTO);
        panel.add(t, c);
        if (descripcion != null) {
            c.gridy = fila++;
            c.insets = new Insets(0, 0, 4, 0);
            JLabel d = new JLabel(descripcion);
            d.setFont(Tema.pequena());
            d.setForeground(Tema.TEXTO_SECUNDARIO);
            panel.add(d, c);
        }
        c.gridy = fila++;
        c.insets = new Insets(6, 0, 10, 0);
        JSeparator s = new JSeparator();
        s.setForeground(Tema.BORDE);
        panel.add(s, c);
        return this;
    }

    public FormularioBuilder campo(String etiqueta, JComponent componente) {
        return campo(etiqueta, componente, 1, false);
    }

    public FormularioBuilder obligatorio(String etiqueta, JComponent componente) {
        return campo(etiqueta, componente, 1, true);
    }

    public FormularioBuilder campoAncho(String etiqueta, JComponent componente, boolean requerido) {
        return campo(etiqueta, componente, columnas, requerido);
    }

    public FormularioBuilder campo(String etiqueta, JComponent componente, int ancho, boolean requerido) {
        if (columna + ancho > columnas) {
            saltarFila();
        }
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = columna;
        c.gridy = fila;
        c.gridwidth = ancho;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.anchor = GridBagConstraints.WEST;
        c.weightx = 1.0 / columnas * ancho;
        int derecha = columna + ancho < columnas ? 16 : 0;
        c.insets = new Insets(0, 0, 5, derecha);
        JLabel l = new JLabel(requerido
                ? "<html>" + etiqueta + " <span style='color:#B42318'>*</span></html>" : etiqueta);
        l.setFont(Tema.fuente(java.awt.Font.BOLD, 12));
        l.setForeground(Tema.TEXTO_SECUNDARIO);
        l.setLabelFor(componente);
        panel.add(l, c);
        c.gridy = fila + 1;
        c.insets = new Insets(0, 0, 14, derecha);
        if (componente instanceof javax.swing.JScrollPane) {
            c.fill = GridBagConstraints.BOTH;
        }
        panel.add(componente, c);
        columna += ancho;
        if (columna >= columnas) {
            saltarFila();
        }
        return this;
    }

    public FormularioBuilder componente(Component componente) {
        saltarFila();
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.gridy = fila++;
        c.gridwidth = columnas;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;
        c.insets = new Insets(0, 0, 12, 0);
        panel.add(componente, c);
        return this;
    }

    public FormularioBuilder espacioVacio() {
        columna++;
        if (columna >= columnas) {
            saltarFila();
        }
        return this;
    }

    public JPanel construir() {
        saltarFila();
        GridBagConstraints relleno = new GridBagConstraints();
        relleno.gridx = 0;
        relleno.gridy = fila + 1;
        relleno.weighty = 1;
        relleno.gridwidth = columnas;
        JPanel vacio = new JPanel();
        vacio.setOpaque(false);
        panel.add(vacio, relleno);
        panel.setBorder(BorderFactory.createEmptyBorder());
        return panel;
    }
}
