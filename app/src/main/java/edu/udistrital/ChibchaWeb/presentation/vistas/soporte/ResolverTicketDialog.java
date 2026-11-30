package edu.udistrital.ChibchaWeb.presentation.vistas.soporte;

import edu.udistrital.ChibchaWeb.presentation.puertos.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.EstadoTicket;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Ticket;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ServicioSoporte;
import edu.udistrital.ChibchaWeb.presentation.componentes.Boton;
import edu.udistrital.ChibchaWeb.presentation.componentes.Componentes;
import edu.udistrital.ChibchaWeb.presentation.componentes.FormularioBuilder;
import edu.udistrital.ChibchaWeb.presentation.componentes.Mensajes;
import edu.udistrital.ChibchaWeb.presentation.tema.Tema;

import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;

/** TCK-005 Resolver Ticket: formulario de solución (descripción + estado Resuelto/No resuelto) con Guardar y Cancelar. */
public class ResolverTicketDialog extends JDialog {
    private final PuertoResolverTicket servicio;
    private final Ticket ticket;
    private final JTextArea solucion = Componentes.areaTexto(6);
    private final JComboBox<EstadoTicket> estado = Componentes.combo(new EstadoTicket[]{EstadoTicket.RESUELTO,
            EstadoTicket.NO_RESUELTO});
    private boolean guardado;

    private ResolverTicketDialog(Component padre, Ticket ticket, PuertoResolverTicket servicio) {
        super(Componentes.ventanaDe(padre), "Resolver ticket " + ticket.getCodigo(),
                ModalityType.APPLICATION_MODAL);
        this.servicio = servicio;
        this.ticket = ticket;
        JPanel raiz = new JPanel(new BorderLayout(0, 14));
        raiz.setBackground(Tema.SUPERFICIE);
        raiz.setBorder(BorderFactory.createEmptyBorder(22, 26, 18, 26));
        raiz.add(Componentes.cabeceraSeccion("Solución del ticket", ticket.getTitulo(), null), BorderLayout.NORTH);
        solucion.setText(ticket.getSolucion());
        FormularioBuilder f = new FormularioBuilder(1);
        f.campoAncho("Descripción de la solución", Componentes.envolverArea(solucion), true);
        f.obligatorio("Estado del ticket", estado);
        JPanel cuerpo = f.construir();
        cuerpo.setPreferredSize(new Dimension(520, 260));
        raiz.add(cuerpo, BorderLayout.CENTER);
        Boton guardar = new Boton("Guardar", Boton.Variante.EXITO, e -> guardar());
        raiz.add(Componentes.filaBotones(FlowLayout.RIGHT,
                new Boton("Cancelar", Boton.Variante.SECUNDARIO, e -> dispose()), guardar), BorderLayout.SOUTH);
        setContentPane(raiz);
        setResizable(false);
        pack();
        setLocationRelativeTo(getOwner());
    }

    /** Devuelve true si la solución se guardó. */
    public static boolean resolver(Component padre, Ticket ticket, PuertoResolverTicket servicio) {
        ResolverTicketDialog d = new ResolverTicketDialog(padre, ticket, servicio);
        d.setVisible(true);
        return d.guardado;
    }

    private void guardar() {
        try {
            servicio.resolver(ticket, solucion.getText(), (EstadoTicket) estado.getSelectedItem());
            guardado = true;
            dispose();
        } catch (ExcepcionNegocio ex) {
            Mensajes.error(this, "Error en los datos", ex.getMessage());
        } catch (ExcepcionBaseDatos ex) {
            Mensajes.errorBaseDatos(this, ex.getMessage());
        }
    }
}
