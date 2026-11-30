package edu.udistrital.ChibchaWeb.presentation.componentes;

import edu.udistrital.ChibchaWeb.presentation.tema.Tema;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/** Cuadrícula de tarjetas seleccionables: representa los menús "Gestionar ..." de cada módulo. */
public class MenuOpciones extends JPanel {
    private static final Color[] COLORES = {
            new Color(0x1F4E8C), new Color(0xD4952B), new Color(0x1E7F4F), new Color(0x7A3E9D),
            new Color(0xB42318), new Color(0x0E7490)};
    private int indice;

    public MenuOpciones(int columnas) {
        super(new GridLayout(0, columnas, 16, 16));
        setOpaque(false);
    }

    public MenuOpciones agregar(String sigla, String titulo, String descripcion, String codigoCasoUso, Runnable accion) {
        Color color = COLORES[indice++ % COLORES.length];
        add(new Tile(sigla, titulo, descripcion, codigoCasoUso, color, accion));
        return this;
    }

    private static final class Tile extends PanelTarjeta {
        Tile(String sigla, String titulo, String descripcion, String codigo, Color color, Runnable accion) {
            super(new BorderLayout(14, 0));
            conRelleno(20, 20);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            setPreferredSize(new Dimension(280, 118));
            Avatar icono = new Avatar(sigla, 46, new Color(color.getRed(), color.getGreen(), color.getBlue(), 30),
                    color, false);
            JPanel izquierda = new JPanel(new BorderLayout());
            izquierda.setOpaque(false);
            izquierda.add(icono, BorderLayout.NORTH);
            add(izquierda, BorderLayout.WEST);

            JPanel textos = new JPanel();
            textos.setOpaque(false);
            textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));
            JLabel cod = new JLabel(codigo);
            cod.setFont(Tema.fuente(java.awt.Font.BOLD, 11));
            cod.setForeground(color);
            JLabel t = new JLabel(titulo);
            t.setFont(Tema.subtitulo());
            t.setForeground(Tema.TEXTO);
            JLabel d = new JLabel("<html><div style='width:190px'>" + descripcion + "</div></html>");
            d.setFont(Tema.pequena());
            d.setForeground(Tema.TEXTO_SECUNDARIO);
            Componentes.fijarTamanoHtml(d);
            textos.add(cod);
            textos.add(Box.createVerticalStrut(3));
            textos.add(t);
            textos.add(Box.createVerticalStrut(5));
            textos.add(d);
            add(textos, BorderLayout.CENTER);

            JLabel flecha = new JLabel("›");
            flecha.setFont(Tema.fuente(java.awt.Font.BOLD, 24));
            flecha.setForeground(Tema.TEXTO_SUAVE);
            add(flecha, BorderLayout.EAST);

            MouseAdapter raton = new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    conColores(Tema.SUPERFICIE, color);
                    flecha.setForeground(color);
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    if (!getVisibleRect().contains(javax.swing.SwingUtilities.convertPoint(e.getComponent(), e.getPoint(), Tile.this))) {
                        conColores(Tema.SUPERFICIE, Tema.BORDE);
                        flecha.setForeground(Tema.TEXTO_SUAVE);
                    }
                }

                @Override
                public void mouseClicked(MouseEvent e) {
                    conColores(Tema.SUPERFICIE, Tema.BORDE);
                    flecha.setForeground(Tema.TEXTO_SUAVE);
                    accion.run();
                }
            };
            addMouseListener(raton);
            textos.addMouseListener(raton);
            icono.addMouseListener(raton);
            setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        }
    }
}
