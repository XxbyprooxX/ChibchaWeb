package edu.udistrital.ChibchaWeb.presentation.componentes;

import edu.udistrital.ChibchaWeb.presentation.tema.Tema;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

/** Etiqueta en forma de píldora para estados (Pendiente, Aprobado, Premium, ...). */
public class Insignia extends JLabel {
    public enum Tono { NEUTRO, EXITO, ERROR, ADVERTENCIA, INFO, ACENTO }

    private Color fondo;

    public Insignia(String texto, Tono tono) {
        super(texto, SwingConstants.CENTER);
        setFont(Tema.fuente(java.awt.Font.BOLD, 11));
        setBorder(BorderFactory.createEmptyBorder(3, 10, 3, 10));
        setOpaque(false);
        setTono(tono);
    }

    public void setTono(Tono tono) {
        switch (tono) {
            case EXITO -> { fondo = Tema.EXITO_SUAVE; setForeground(Tema.EXITO); }
            case ERROR -> { fondo = Tema.ERROR_SUAVE; setForeground(Tema.ERROR); }
            case ADVERTENCIA -> { fondo = Tema.ADVERTENCIA_SUAVE; setForeground(Tema.ADVERTENCIA); }
            case INFO -> { fondo = Tema.INFO_SUAVE; setForeground(Tema.INFO); }
            case ACENTO -> { fondo = Tema.ACENTO_SUAVE; setForeground(new Color(0x8A5A0B)); }
            default -> { fondo = new Color(0xEEF1F5); setForeground(Tema.TEXTO_SECUNDARIO); }
        }
        repaint();
    }

    public static Tono tonoPara(String estado) {
        String e = estado == null ? "" : estado.toLowerCase();
        if (e.contains("rechaz") || e.contains("no resuelto") || e.contains("error") || e.contains("bloque")
                || e.contains("inválido") || e.contains("no válido") || e.contains("cancel") || e.contains("inactiva")) {
            return Tono.ERROR;
        }
        if (e.contains("aprob") || e.contains("resuelto") || e.contains("activa") || e.contains("registrada")
                || e.contains("completada") || e.contains("válido") || e.contains("atendida")) {
            return Tono.EXITO;
        }
        if (e.contains("pendiente") || e.contains("proceso") || e.contains("enviada")) {
            return Tono.ADVERTENCIA;
        }
        if (e.contains("premium")) {
            return Tono.ACENTO;
        }
        return Tono.INFO;
    }

    /** El texto visible es el valor de la celda (copiar, ordenar, accesibilidad). */
    @Override
    public String toString() {
        return getText();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setColor(fondo);
        int h = Math.min(getHeight(), getPreferredSize().height);
        int y = (getHeight() - h) / 2;
        int w = Math.min(getWidth(), getPreferredSize().width);
        int x = (getWidth() - w) / 2;
        g2.fillRoundRect(x, y, w, h, h, h);
        g2.dispose();
        super.paintComponent(g);
    }
}
