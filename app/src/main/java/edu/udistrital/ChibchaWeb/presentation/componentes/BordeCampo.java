package edu.udistrital.ChibchaWeb.presentation.componentes;

import edu.udistrital.ChibchaWeb.presentation.tema.Tema;

import javax.swing.border.AbstractBorder;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Insets;
import java.awt.RenderingHints;

/** Borde redondeado para campos de entrada que resalta el foco y los errores de validación. */
public class BordeCampo extends AbstractBorder {
    public static final String PROPIEDAD_ERROR = "chibchaweb.error";

    @Override
    public void paintBorder(Component c, Graphics g, int x, int y, int w, int h) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        boolean error = Boolean.TRUE.equals(((javax.swing.JComponent) c).getClientProperty(PROPIEDAD_ERROR));
        Color color = error ? Tema.ERROR : c.hasFocus() ? Tema.BORDE_FOCO : Tema.BORDE;
        g2.setColor(color);
        g2.setStroke(new BasicStroke(c.hasFocus() || error ? 1.6f : 1f));
        g2.drawRoundRect(x, y, w - 1, h - 1, Tema.RADIO, Tema.RADIO);
        g2.dispose();
    }

    @Override
    public Insets getBorderInsets(Component c) {
        return new Insets(8, 11, 8, 11);
    }

    @Override
    public Insets getBorderInsets(Component c, Insets insets) {
        insets.set(8, 11, 8, 11);
        return insets;
    }
}
