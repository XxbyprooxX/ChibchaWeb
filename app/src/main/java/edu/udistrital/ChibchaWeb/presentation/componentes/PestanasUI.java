package edu.udistrital.ChibchaWeb.presentation.componentes;

import edu.udistrital.ChibchaWeb.presentation.tema.Tema;

import javax.swing.plaf.basic.BasicTabbedPaneUI;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Insets;
import java.awt.Rectangle;
import java.awt.RenderingHints;

/** Pestañas planas con subrayado en la pestaña activa. */
public class PestanasUI extends BasicTabbedPaneUI {
    @Override
    protected void installDefaults() {
        super.installDefaults();
        tabInsets = new Insets(8, 14, 10, 14);
        selectedTabPadInsets = new Insets(0, 0, 0, 0);
        contentBorderInsets = new Insets(1, 0, 0, 0);
        tabAreaInsets = new Insets(0, 0, 0, 0);
        tabPane.setFont(Tema.negrita());
        tabPane.setBackground(Tema.SUPERFICIE);
        tabPane.setOpaque(false);
    }

    @Override
    protected void paintTabBackground(Graphics g, int placement, int index, int x, int y, int w, int h, boolean sel) {
        if (sel) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(Tema.PRIMARIO);
            g2.fillRoundRect(x + 6, y + h - 3, w - 12, 3, 3, 3);
            g2.dispose();
        }
    }

    @Override
    protected void paintTabBorder(Graphics g, int placement, int index, int x, int y, int w, int h, boolean sel) {
    }

    @Override
    protected void paintFocusIndicator(Graphics g, int placement, Rectangle[] rects, int index, Rectangle icon,
                                       Rectangle text, boolean sel) {
    }

    @Override
    protected void paintText(Graphics g, int placement, Font font, FontMetrics metrics, int index, String title,
                             Rectangle textRect, boolean sel) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        g2.setFont(font);
        g2.setColor(sel ? Tema.PRIMARIO : Tema.TEXTO_SECUNDARIO);
        g2.drawString(title, textRect.x, textRect.y + metrics.getAscent());
        g2.dispose();
    }

    @Override
    protected void paintContentBorder(Graphics g, int placement, int selectedIndex) {
        int y = calculateTabAreaHeight(placement, runCount, maxTabHeight);
        g.setColor(Tema.BORDE);
        g.fillRect(0, y, tabPane.getWidth(), 1);
    }
}
