package edu.udistrital.ChibchaWeb.presentation.componentes;

import edu.udistrital.ChibchaWeb.presentation.tema.Tema;

import javax.swing.JPasswordField;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Insets;
import java.awt.RenderingHints;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.util.Arrays;

/** Campo de contraseña con texto guía y opción de mostrar/ocultar. */
public class CampoClave extends JPasswordField {
    private final String guia;
    private final char ocultar;

    public CampoClave(String guia) {
        super(18);
        this.guia = guia;
        this.ocultar = getEchoChar();
        setFont(Tema.normal());
        setBackground(Tema.SUPERFICIE);
        setForeground(Tema.TEXTO);
        setBorder(new BordeCampo());
        putClientProperty("JTextField.placeholderText", guia);
        putClientProperty("JPasswordField.showRevealButton", true);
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

    public void mostrar(boolean visible) {
        setEchoChar(visible ? (char) 0 : ocultar);
    }

    public void marcarError(boolean error) {
        putClientProperty(BordeCampo.PROPIEDAD_ERROR, error);
        repaint();
    }

    public String valor() {
        char[] c = getPassword();
        String v = new String(c);
        Arrays.fill(c, '\0');
        return v;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (getPassword().length == 0 && guia != null && !Tema.usaFlatLaf()) {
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
