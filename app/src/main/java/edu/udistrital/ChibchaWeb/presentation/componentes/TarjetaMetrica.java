package edu.udistrital.ChibchaWeb.presentation.componentes;

import edu.udistrital.ChibchaWeb.presentation.tema.Tema;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;

/** Indicador numérico (KPI) para el tablero de inicio. */
public class TarjetaMetrica extends PanelTarjeta {
    public TarjetaMetrica(String etiqueta, String valor, String nota, Color color) {
        super(new BorderLayout());
        conRelleno(16, 18);
        JPanel caja = new JPanel();
        caja.setOpaque(false);
        caja.setLayout(new BoxLayout(caja, BoxLayout.Y_AXIS));
        JPanel barra = new JPanel();
        barra.setBackground(color);
        barra.setPreferredSize(new java.awt.Dimension(28, 4));
        barra.setMaximumSize(new java.awt.Dimension(28, 4));
        barra.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel e = new JLabel(etiqueta);
        e.setFont(Tema.fuente(Font.BOLD, 12));
        e.setForeground(Tema.TEXTO_SECUNDARIO);
        e.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel v = new JLabel(valor);
        v.setFont(Tema.fuente(Font.BOLD, 26));
        v.setForeground(Tema.TEXTO);
        v.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel n = new JLabel(nota);
        n.setFont(Tema.pequena());
        n.setForeground(Tema.TEXTO_SUAVE);
        n.setAlignmentX(Component.LEFT_ALIGNMENT);
        caja.add(barra);
        caja.add(Box.createVerticalStrut(10));
        caja.add(e);
        caja.add(Box.createVerticalStrut(4));
        caja.add(v);
        caja.add(Box.createVerticalStrut(2));
        caja.add(n);
        add(caja, BorderLayout.CENTER);
    }
}
