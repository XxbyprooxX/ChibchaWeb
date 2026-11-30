package edu.udistrital.ChibchaWeb.presentation.componentes;

import edu.udistrital.ChibchaWeb.presentation.tema.Tema;

import javax.swing.BorderFactory;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.LayoutManager;
import java.awt.RenderingHints;

/** Superficie blanca redondeada con borde sutil, usada para agrupar contenido. */
public class PanelTarjeta extends JPanel {
    private Color fondo = Tema.SUPERFICIE;
    private Color borde = Tema.BORDE;

    public PanelTarjeta() {
        this(new BorderLayout());
    }

    public PanelTarjeta(LayoutManager layout) {
        super(layout);
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(18, 20, 18, 20));
    }

    public PanelTarjeta conColores(Color fondo, Color borde) {
        this.fondo = fondo;
        this.borde = borde;
        repaint();
        return this;
    }

    public PanelTarjeta conRelleno(int v, int h) {
        setBorder(BorderFactory.createEmptyBorder(v, h, v, h));
        return this;
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(fondo);
        g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, Tema.RADIO + 4, Tema.RADIO + 4);
        g2.setColor(borde);
        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, Tema.RADIO + 4, Tema.RADIO + 4);
        g2.dispose();
        super.paintComponent(g);
    }
}
