package edu.udistrital.ChibchaWeb.presentation.componentes;

import edu.udistrital.ChibchaWeb.presentation.tema.Tema;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import java.awt.Component;
import java.awt.GridBagLayout;

/** Estado vacío: se muestra cuando no hay selección o la búsqueda no tiene resultados. */
public class PanelVacio extends JPanel {
    private final JLabel titulo = new JLabel("", SwingConstants.CENTER);
    private final JLabel detalle = new JLabel("", SwingConstants.CENTER);

    public PanelVacio(String sigla, String textoTitulo, String textoDetalle) {
        super(new GridBagLayout());
        setOpaque(false);
        JPanel caja = new JPanel();
        caja.setOpaque(false);
        caja.setLayout(new BoxLayout(caja, BoxLayout.Y_AXIS));
        Avatar a = new Avatar(sigla, 56, Tema.PRIMARIO_SUAVE, Tema.PRIMARIO, true);
        a.setAlignmentX(Component.CENTER_ALIGNMENT);
        titulo.setFont(Tema.subtitulo());
        titulo.setForeground(Tema.TEXTO);
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        detalle.setFont(Tema.normal());
        detalle.setForeground(Tema.TEXTO_SECUNDARIO);
        detalle.setAlignmentX(Component.CENTER_ALIGNMENT);
        caja.add(a);
        caja.add(Box.createVerticalStrut(12));
        caja.add(titulo);
        caja.add(Box.createVerticalStrut(4));
        caja.add(detalle);
        add(caja);
        setTextos(textoTitulo, textoDetalle);
    }

    public void setTextos(String textoTitulo, String textoDetalle) {
        titulo.setText(textoTitulo);
        detalle.setText("<html><div style='text-align:center;width:260px'>" + textoDetalle + "</div></html>");
    }
}
