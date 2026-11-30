package edu.udistrital.ChibchaWeb.presentation.vistas.acceso;

import edu.udistrital.ChibchaWeb.presentation.componentes.PanelTarjeta;
import edu.udistrital.ChibchaWeb.presentation.tema.Tema;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.GridBagLayout;

/** Marco común para las pantallas de acceso: tarjeta centrada con título y descripción. */
public class MarcoAcceso extends JPanel {
    private final PanelTarjeta tarjeta;

    public MarcoAcceso(String etiqueta, String titulo, String descripcion, int ancho) {
        super(new GridBagLayout());
        setBackground(Tema.FONDO);
        tarjeta = new PanelTarjeta(new BorderLayout(0, 18)) {
            @Override
            public Dimension getPreferredSize() {
                return new Dimension(ancho, super.getPreferredSize().height);
            }
        };
        tarjeta.conRelleno(32, 36);
        JPanel cabecera = new JPanel();
        cabecera.setOpaque(false);
        cabecera.setLayout(new BoxLayout(cabecera, BoxLayout.Y_AXIS));
        JLabel e = new JLabel(etiqueta);
        e.setFont(Tema.fuente(java.awt.Font.BOLD, 11));
        e.setForeground(Tema.ACENTO.darker());
        JLabel t = new JLabel(titulo);
        t.setFont(Tema.titulo());
        t.setForeground(Tema.TEXTO);
        JLabel d = new JLabel("<html><div style='width:" + (int) ((ancho - 80) * 0.74) + "px'>" + descripcion + "</div></html>");
        d.setFont(Tema.normal());
        d.setForeground(Tema.TEXTO_SECUNDARIO);
        edu.udistrital.ChibchaWeb.presentation.componentes.Componentes.fijarTamanoHtml(d);
        for (JComponent c : new JComponent[]{e, t, d}) {
            c.setAlignmentX(Component.LEFT_ALIGNMENT);
        }
        cabecera.add(e);
        cabecera.add(Box.createVerticalStrut(6));
        cabecera.add(t);
        cabecera.add(Box.createVerticalStrut(6));
        cabecera.add(d);
        tarjeta.add(cabecera, BorderLayout.NORTH);
        add(tarjeta);
        setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));
    }

    public void setCuerpo(JComponent cuerpo) {
        tarjeta.add(cuerpo, BorderLayout.CENTER);
    }

    public void setPie(JComponent pie) {
        tarjeta.add(pie, BorderLayout.SOUTH);
    }
}
