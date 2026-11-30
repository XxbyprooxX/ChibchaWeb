package edu.udistrital.ChibchaWeb.presentation.vistas.soporte;

import edu.udistrital.ChibchaWeb.presentation.puertos.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.NivelSoporte;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Ticket;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.AlmacenDatos;
import edu.udistrital.ChibchaWeb.presentation.componentes.Boton;
import edu.udistrital.ChibchaWeb.presentation.componentes.Componentes;
import edu.udistrital.ChibchaWeb.presentation.componentes.PanelTarjeta;
import edu.udistrital.ChibchaWeb.presentation.tema.Tema;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.FlowLayout;

/** TCK-004 Escalar Ticket: niveles de escalado con opciones Nivel 2 y Nivel 3. */
public class EscalarTicketDialog extends JDialog {
    private NivelSoporte elegido;

    private EscalarTicketDialog(Component padre, Ticket ticket, PuertoCatalogos catalogos) {
        super(Componentes.ventanaDe(padre), "Escalar ticket " + ticket.getCodigo(),
                ModalityType.APPLICATION_MODAL);
        JPanel raiz = new JPanel(new BorderLayout(0, 14));
        raiz.setBackground(Tema.SUPERFICIE);
        raiz.setBorder(BorderFactory.createEmptyBorder(22, 26, 18, 26));
        raiz.add(Componentes.cabeceraSeccion("Seleccione el nivel de escalado",
                "Nivel actual: " + ticket.getNivelActual().getNombre(), null), BorderLayout.NORTH);
        JPanel opciones = new JPanel();
        opciones.setOpaque(false);
        opciones.setLayout(new BoxLayout(opciones, BoxLayout.Y_AXIS));
        ButtonGroup grupo = new ButtonGroup();
        JRadioButton[] radios = new JRadioButton[2];
        int i = 0;
        for (NivelSoporte n : catalogos.niveles()) {
            if (n.getNumero() < 2) continue;
            PanelTarjeta t = new PanelTarjeta(new BorderLayout());
            t.conRelleno(10, 12);
            JRadioButton r = new JRadioButton("<html><b>" + n.getNombre() + "</b><br><span style='color:#667085'>"
                    + n.getDescripcion() + "</span></html>");
            r.setOpaque(false);
            r.setFont(Tema.normal());
            r.setEnabled(n.getNumero() > ticket.getNivelActual().getNumero());
            r.addActionListener(e -> elegido = n);
            grupo.add(r);
            t.add(r, BorderLayout.CENTER);
            t.setAlignmentX(Component.LEFT_ALIGNMENT);
            opciones.add(t);
            opciones.add(Box.createVerticalStrut(8));
            radios[i++] = r;
        }
        for (JRadioButton r : radios) {
            if (r != null && r.isEnabled()) {
                r.doClick();
                break;
            }
        }
        raiz.add(opciones, BorderLayout.CENTER);
        Boton escalar = new Boton("Escalar", Boton.Variante.ACENTO, e -> dispose());
        escalar.setEnabled(elegido != null);
        raiz.add(Componentes.filaBotones(FlowLayout.RIGHT, new Boton("Cancelar", Boton.Variante.SECUNDARIO, e -> {
            elegido = null;
            dispose();
        }), escalar), BorderLayout.SOUTH);
        setContentPane(raiz);
        setResizable(false);
        pack();
        setLocationRelativeTo(getOwner());
    }

    /** Devuelve el nivel elegido o null si se canceló. */
    public static NivelSoporte elegir(Component padre, Ticket ticket, PuertoCatalogos catalogos) {
        EscalarTicketDialog d = new EscalarTicketDialog(padre, ticket, catalogos);
        d.setVisible(true);
        return d.elegido;
    }
}
