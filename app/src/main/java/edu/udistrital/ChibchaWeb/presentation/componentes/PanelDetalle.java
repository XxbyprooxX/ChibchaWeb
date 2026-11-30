package edu.udistrital.ChibchaWeb.presentation.componentes;

import edu.udistrital.ChibchaWeb.presentation.tema.Tema;

import javax.swing.BorderFactory;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSeparator;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

/** Lista de pares clave/valor de solo lectura, con secciones; se usa en vistas de detalle. */
public class PanelDetalle extends JPanel {
    private final int columnas;
    private int fila;
    private int columna;

    public PanelDetalle(int columnas) {
        super(new GridBagLayout());
        this.columnas = columnas;
        setOpaque(false);
    }

    public PanelDetalle limpiar() {
        removeAll();
        fila = 0;
        columna = 0;
        revalidate();
        repaint();
        return this;
    }

    public PanelDetalle seccion(String titulo) {
        if (columna > 0) {
            fila += 2;
            columna = 0;
        }
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.gridy = fila++;
        c.gridwidth = columnas;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;
        c.insets = new Insets(fila > 1 ? 14 : 0, 0, 4, 0);
        JLabel t = new JLabel(titulo.toUpperCase());
        t.setFont(Tema.fuente(java.awt.Font.BOLD, 11));
        t.setForeground(Tema.ACENTO.darker());
        add(t, c);
        c.gridy = fila++;
        c.insets = new Insets(0, 0, 10, 0);
        JSeparator s = new JSeparator();
        s.setForeground(Tema.BORDE);
        add(s, c);
        return this;
    }

    public PanelDetalle dato(String clave, String valor) {
        JLabel v = new JLabel(valor == null || valor.isBlank() ? "—" : valor);
        v.setFont(Tema.fuente(java.awt.Font.PLAIN, 14));
        v.setForeground(Tema.TEXTO);
        return dato(clave, v);
    }

    public PanelDetalle dato(String clave, JComponent valor) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = columna;
        c.gridy = fila;
        c.anchor = GridBagConstraints.WEST;
        c.fill = GridBagConstraints.NONE;
        c.weightx = 1;
        c.insets = new Insets(0, 0, 2, 16);
        JLabel k = new JLabel(clave);
        k.setFont(Tema.fuente(java.awt.Font.PLAIN, 12));
        k.setForeground(Tema.TEXTO_SECUNDARIO);
        add(k, c);
        c.gridy = fila + 1;
        c.insets = new Insets(0, 0, 12, 16);
        add(valor, c);
        columna++;
        if (columna >= columnas) {
            columna = 0;
            fila += 2;
        }
        return this;
    }

    /** Dato que ocupa todo el ancho del panel (textos largos). */
    public PanelDetalle datoAncho(String clave, JComponent valor) {
        if (columna > 0) {
            columna = 0;
            fila += 2;
        }
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.gridy = fila;
        c.gridwidth = columnas;
        c.anchor = GridBagConstraints.WEST;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;
        c.insets = new Insets(0, 0, 2, 0);
        JLabel k = new JLabel(clave);
        k.setFont(Tema.fuente(java.awt.Font.PLAIN, 12));
        k.setForeground(Tema.TEXTO_SECUNDARIO);
        add(k, c);
        c.gridy = fila + 1;
        c.insets = new Insets(0, 0, 12, 0);
        add(valor, c);
        fila += 2;
        return this;
    }

    public PanelDetalle terminar() {
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.gridy = fila + 2;
        c.weighty = 1;
        JPanel relleno = new JPanel();
        relleno.setOpaque(false);
        add(relleno, c);
        setBorder(BorderFactory.createEmptyBorder());
        revalidate();
        repaint();
        return this;
    }
}
