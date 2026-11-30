package edu.udistrital.ChibchaWeb.presentation.vistas.dominios;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.OpcionDominio;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.SolicitudDominio;
import edu.udistrital.ChibchaWeb.presentation.componentes.Boton;
import edu.udistrital.ChibchaWeb.presentation.componentes.Componentes;
import edu.udistrital.ChibchaWeb.presentation.componentes.Insignia;
import edu.udistrital.ChibchaWeb.presentation.tema.Tema;

import javax.swing.BorderFactory;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.datatransfer.StringSelection;

/** RF-19: archivo XML generado con los datos de la solicitud y respuesta del registrador. */
public class XmlSolicitudDialog extends JDialog {
    public XmlSolicitudDialog(Component padre, SolicitudDominio s) {
        super(Componentes.ventanaDe(padre), "Archivo XML de la solicitud",
                ModalityType.APPLICATION_MODAL);
        JPanel raiz = new JPanel(new BorderLayout(0, 14));
        raiz.setBackground(Tema.SUPERFICIE);
        raiz.setBorder(BorderFactory.createEmptyBorder(22, 24, 18, 24));
        JPanel cabecera = new JPanel(new BorderLayout(0, 8));
        cabecera.setOpaque(false);
        cabecera.add(Componentes.cabeceraSeccion("solicitud-" + s.getId() + ".xml", s.getObservacion(),
                new Insignia(s.getEstado().getEtiqueta(), Insignia.tonoPara(s.getEstado().getEtiqueta()))), BorderLayout.NORTH);
        JPanel opciones = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        opciones.setOpaque(false);
        for (OpcionDominio o : s.getOpciones()) {
            opciones.add(new Insignia(o.getPrioridad() + ". " + o.getUrl() + (o.isValida() ? " · disponible" : " · no disponible"),
                    o.isValida() ? Insignia.Tono.EXITO : Insignia.Tono.ERROR));
        }
        cabecera.add(opciones, BorderLayout.CENTER);
        raiz.add(cabecera, BorderLayout.NORTH);
        JTextArea xml = new JTextArea(s.getContenidoXml());
        xml.setEditable(false);
        xml.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        xml.setBackground(new Color(0x0F1E36));
        xml.setForeground(new Color(0xE6EDF7));
        xml.setCaretColor(Color.WHITE);
        xml.setBorder(BorderFactory.createEmptyBorder(12, 14, 12, 14));
        JScrollPane sp = new JScrollPane(xml);
        sp.setBorder(BorderFactory.createEmptyBorder());
        sp.setPreferredSize(new Dimension(640, 320));
        Componentes.estilizarScroll(sp);
        raiz.add(sp, BorderLayout.CENTER);
        raiz.add(Componentes.filaBotones(FlowLayout.RIGHT,
                new Boton("Copiar XML", Boton.Variante.SECUNDARIO, e -> java.awt.Toolkit.getDefaultToolkit()
                        .getSystemClipboard().setContents(new StringSelection(s.getContenidoXml()), null)),
                new Boton("Aceptar", Boton.Variante.PRIMARIO, e -> dispose())), BorderLayout.SOUTH);
        setContentPane(raiz);
        pack();
        setLocationRelativeTo(getOwner());
    }
}
