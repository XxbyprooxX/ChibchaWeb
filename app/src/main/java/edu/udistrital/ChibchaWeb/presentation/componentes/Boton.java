package edu.udistrital.ChibchaWeb.presentation.componentes;

import edu.udistrital.ChibchaWeb.presentation.tema.Tema;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionListener;

/** Botón redondeado con variantes visuales consistentes en cualquier Look & Feel. */
public class Boton extends JButton {
    public enum Variante { PRIMARIO, SECUNDARIO, PELIGRO, EXITO, FANTASMA, ACENTO }

    private Variante variante;

    public Boton(String texto, Variante variante) {
        super(texto);
        this.variante = variante;
        setFont(Tema.negrita());
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setOpaque(false);
        setRolloverEnabled(true);
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        setBorder(BorderFactory.createEmptyBorder(9, 18, 9, 18));
        aplicarColorTexto();
    }

    public Boton(String texto, Variante variante, ActionListener accion) {
        this(texto, variante);
        addActionListener(accion);
    }

    public void setVariante(Variante variante) {
        this.variante = variante;
        aplicarColorTexto();
        repaint();
    }

    private void aplicarColorTexto() {
        switch (variante) {
            case SECUNDARIO -> setForeground(Tema.TEXTO);
            case FANTASMA -> setForeground(Tema.PRIMARIO);
            default -> setForeground(Color.WHITE);
        }
    }

    private Color fondoBase() {
        return switch (variante) {
            case PRIMARIO -> Tema.PRIMARIO;
            case SECUNDARIO -> Tema.SUPERFICIE;
            case PELIGRO -> Tema.ERROR;
            case EXITO -> Tema.EXITO;
            case ACENTO -> Tema.ACENTO;
            case FANTASMA -> new Color(0, 0, 0, 0);
        };
    }

    @Override
    public Dimension getPreferredSize() {
        Dimension d = super.getPreferredSize();
        return new Dimension(Math.max(d.width, 96), Math.max(d.height, 38));
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        Color fondo = fondoBase();
        boolean hover = getModel().isRollover() && isEnabled();
        boolean presionado = getModel().isPressed() && isEnabled();
        if (variante == Variante.SECUNDARIO) {
            g2.setColor(hover ? new Color(0xF2F5FA) : fondo);
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, Tema.RADIO, Tema.RADIO);
            g2.setColor(hover ? Tema.BORDE_FOCO : Tema.BORDE);
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, Tema.RADIO, Tema.RADIO);
        } else if (variante == Variante.FANTASMA) {
            if (hover) {
                g2.setColor(Tema.PRIMARIO_SUAVE);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), Tema.RADIO, Tema.RADIO);
            }
        } else {
            Color c = presionado ? fondo.darker().darker() : hover ? fondo.darker() : fondo;
            g2.setColor(c);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), Tema.RADIO, Tema.RADIO);
        }
        if (!isEnabled()) {
            g2.setColor(new Color(255, 255, 255, 140));
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), Tema.RADIO, Tema.RADIO);
        }
        g2.dispose();
        super.paintComponent(g);
    }
}
