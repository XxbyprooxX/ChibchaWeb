package edu.udistrital.ChibchaWeb.presentation.componentes;

import javax.swing.JComponent;
import javax.swing.JPanel;
import javax.swing.Scrollable;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Rectangle;

/**
 * Contenedor para JScrollPane que se ajusta al ancho del viewport (sin desplazamiento horizontal)
 * y conserva su altura preferida (no estira el contenido verticalmente).
 */
public class PanelDesplazable extends JPanel implements Scrollable {
    public PanelDesplazable(JComponent contenido) {
        super(new BorderLayout());
        setOpaque(false);
        add(contenido, BorderLayout.NORTH);
    }

    @Override
    public Dimension getPreferredScrollableViewportSize() {
        return getPreferredSize();
    }

    @Override
    public int getScrollableUnitIncrement(Rectangle visibleRect, int orientation, int direction) {
        return 18;
    }

    @Override
    public int getScrollableBlockIncrement(Rectangle visibleRect, int orientation, int direction) {
        return visibleRect.height - 36;
    }

    @Override
    public boolean getScrollableTracksViewportWidth() {
        return true;
    }

    @Override
    public boolean getScrollableTracksViewportHeight() {
        return false;
    }
}
