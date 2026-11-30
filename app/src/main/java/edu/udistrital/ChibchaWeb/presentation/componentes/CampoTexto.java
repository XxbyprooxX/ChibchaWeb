package edu.udistrital.ChibchaWeb.presentation.componentes;

import edu.udistrital.ChibchaWeb.presentation.tema.Tema;

import javax.swing.JTextField;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Insets;
import java.awt.RenderingHints;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

/** Campo de texto con texto guía (placeholder) y borde moderno. */
public class CampoTexto extends JTextField {
    private String guia;

    public CampoTexto(String guia) {
        this(guia, 18);
    }

    public CampoTexto(String guia, int columnas) {
        super(columnas);
        this.guia = guia;
        setFont(Tema.normal());
        setForeground(Tema.TEXTO);
        setBackground(Tema.SUPERFICIE);
        setCaretColor(Tema.PRIMARIO);
        setBorder(new BordeCampo());
        putClientProperty("JTextField.placeholderText", guia);
        addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                repaint();
            }

            @Override
            public void focusLost(FocusEvent e) {
                repaint();
            }
        });
        getDocument().addDocumentListener(new OyenteDocumento(() -> marcarError(false)));
    }

    public void setGuia(String guia) {
        this.guia = guia;
        repaint();
    }

    public void marcarError(boolean error) {
        putClientProperty(BordeCampo.PROPIEDAD_ERROR, error);
        repaint();
    }

    public String valor() {
        return getText().trim();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (getText().isEmpty() && guia != null && !Tema.usaFlatLaf()) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            g2.setColor(Tema.TEXTO_SUAVE);
            g2.setFont(getFont());
            Insets in = getInsets();
            int y = (getHeight() + g2.getFontMetrics().getAscent() - g2.getFontMetrics().getDescent()) / 2;
            g2.drawString(guia, in.left, y);
            g2.dispose();
        }
    }
}
