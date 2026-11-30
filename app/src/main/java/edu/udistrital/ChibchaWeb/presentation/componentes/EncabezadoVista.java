package edu.udistrital.ChibchaWeb.presentation.componentes;

import edu.udistrital.ChibchaWeb.presentation.tema.Tema;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.event.ActionListener;

/** Encabezado de cada vista: botón Volver, título, descripción y zona de acciones a la derecha. */
public class EncabezadoVista extends JPanel {
    private final JLabel titulo;
    private final JLabel descripcion;
    private final JPanel acciones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));

    public EncabezadoVista(String textoTitulo, String textoDescripcion, ActionListener alVolver) {
        super(new BorderLayout(12, 0));
        setOpaque(false);
        JPanel textos = new JPanel();
        textos.setOpaque(false);
        textos.setLayout(new BoxLayout(textos, BoxLayout.Y_AXIS));
        if (alVolver != null) {
            Boton volver = new Boton("←  Volver", Boton.Variante.FANTASMA, alVolver);
            volver.setBorder(BorderFactory.createEmptyBorder(4, 6, 4, 10));
            volver.setAlignmentX(Component.LEFT_ALIGNMENT);
            textos.add(volver);
            textos.add(Box.createVerticalStrut(4));
        }
        titulo = new JLabel(textoTitulo);
        titulo.setFont(Tema.titulo());
        titulo.setForeground(Tema.TEXTO);
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);
        descripcion = new JLabel(textoDescripcion == null ? "" : textoDescripcion);
        descripcion.setFont(Tema.normal());
        descripcion.setForeground(Tema.TEXTO_SECUNDARIO);
        descripcion.setAlignmentX(Component.LEFT_ALIGNMENT);
        textos.add(titulo);
        textos.add(Box.createVerticalStrut(4));
        textos.add(descripcion);
        add(textos, BorderLayout.CENTER);
        acciones.setOpaque(false);
        add(acciones, BorderLayout.EAST);
    }

    public void agregarAccion(JComponent c) {
        acciones.add(c);
    }

    public void setDescripcion(String texto) {
        descripcion.setText(texto);
    }
}
