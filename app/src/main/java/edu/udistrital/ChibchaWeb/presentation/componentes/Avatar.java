package edu.udistrital.ChibchaWeb.presentation.componentes;

import edu.udistrital.ChibchaWeb.presentation.tema.Tema;

import javax.swing.JComponent;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

/** Insignia circular o cuadrada con iniciales (sustituye iconos binarios). */
public class Avatar extends JComponent {
    private String texto;
    private final int tamano;
    private final Color fondo;
    private final Color frente;
    private final boolean circular;

    public Avatar(String texto, int tamano, Color fondo, Color frente, boolean circular) {
        this.texto = texto;
        this.tamano = tamano;
        this.fondo = fondo;
        this.frente = frente;
        this.circular = circular;
        setPreferredSize(new Dimension(tamano, tamano));
        setMinimumSize(new Dimension(tamano, tamano));
        setMaximumSize(new Dimension(tamano, tamano));
    }

    public static String iniciales(String nombre) {
        if (nombre == null || nombre.isBlank()) return "?";
        String[] partes = nombre.trim().split("\\s+");
        String r = partes[0].substring(0, 1) + (partes.length > 1 ? partes[1].substring(0, 1) : "");
        return r.toUpperCase();
    }

    public void setTexto(String texto) {
        this.texto = texto;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        int s = Math.min(getWidth(), getHeight());
        g2.setColor(fondo);
        if (circular) {
            g2.fillOval(0, 0, s, s);
        } else {
            g2.fillRoundRect(0, 0, s, s, s / 3, s / 3);
        }
        g2.setColor(frente);
        g2.setFont(Tema.fuente(Font.BOLD, Math.max(10, tamano * 0.38f)));
        FontMetrics fm = g2.getFontMetrics();
        int x = (s - fm.stringWidth(texto)) / 2;
        int y = (s - fm.getHeight()) / 2 + fm.getAscent();
        g2.drawString(texto, x, y);
        g2.dispose();
    }
}
