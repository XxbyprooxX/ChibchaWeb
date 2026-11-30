package edu.udistrital.ChibchaWeb.presentation.vistas.soporte;

import edu.udistrital.ChibchaWeb.presentation.puertos.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.EstadoTicket;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.NivelSoporte;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Ticket;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.AlmacenDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ServicioSoporte;
import edu.udistrital.ChibchaWeb.presentation.componentes.Boton;
import edu.udistrital.ChibchaWeb.presentation.componentes.CampoTexto;
import edu.udistrital.ChibchaWeb.presentation.componentes.Componentes;
import edu.udistrital.ChibchaWeb.presentation.componentes.Mensajes;
import edu.udistrital.ChibchaWeb.presentation.componentes.ModeloTabla;
import edu.udistrital.ChibchaWeb.presentation.componentes.PanelDetalle;
import edu.udistrital.ChibchaWeb.presentation.componentes.PanelTarjeta;
import edu.udistrital.ChibchaWeb.presentation.componentes.PanelVacio;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Navegador;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Rutas;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Vista;
import edu.udistrital.ChibchaWeb.presentation.tema.Tema;

import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JSplitPane;
import javax.swing.JTable;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.List;

/**
 * TCK-003 Consultar Tickets: formulario de filtros (fecha, estado, ID y nivel) con opciones Buscar y
 * Limpiar → lista de tickets → detalle con opciones Escalar Ticket (TCK-004) y Resolver Ticket (TCK-005).
 */
public class ConsultarTicketsPanel extends Vista {
    private final PuertoConsultarTickets servicio;
    private final CampoTexto id = new CampoTexto("TCK-00000", 10);
    private final JComboBox<Object> estado;
    private final JComboBox<Object> nivel;
    private final JCheckBox porFecha = new JCheckBox("Rango de fechas");
    private final JSpinner desde = Componentes.selectorFechaHora(false);
    private final JSpinner hasta = Componentes.selectorFechaHora(false);
    private final ModeloTabla<Ticket> modelo = DetalleTicket.modelo();
    private final JTable tabla = Componentes.tabla(modelo);
    private final PanelDetalle detalle = new PanelDetalle(2);
    private final CardLayout tarjetas = new CardLayout();
    private final JPanel derecha = new JPanel(tarjetas);
    private final Boton escalar = new Boton("Escalar Ticket", Boton.Variante.ACENTO, e -> escalar());
    private final Boton resolver = new Boton("Resolver Ticket", Boton.Variante.EXITO, e -> resolver());
    private final JLabel contador = new JLabel(" ");
    private Ticket seleccionado;

    public ConsultarTicketsPanel(Navegador nav) {
        super(nav, "Consultar tickets", "TCK-003 · Consulta diaria de los tickets generados (RF-25).", Rutas.SOPORTE);
        this.servicio = nav.servicios().consultarTickets();
        Object[] estados = new Object[EstadoTicket.values().length + 1];
        estados[0] = "Todos los estados";
        System.arraycopy(EstadoTicket.values(), 0, estados, 1, EstadoTicket.values().length);
        estado = Componentes.combo(estados);
        List<NivelSoporte> ns = nav.servicios().catalogos().niveles();
        Object[] niveles = new Object[ns.size() + 1];
        niveles[0] = "Todos los niveles";
        for (int i = 0; i < ns.size(); i++) niveles[i + 1] = ns.get(i);
        nivel = Componentes.combo(niveles);

        PanelTarjeta filtros = new PanelTarjeta(new GridBagLayout());
        filtros.conRelleno(14, 18);
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(0, 0, 0, 10);
        c.fill = GridBagConstraints.HORIZONTAL;
        c.gridy = 0;
        id.setPreferredSize(new Dimension(150, 38));
        id.setMinimumSize(new Dimension(120, 38));
        estado.setPreferredSize(new Dimension(180, 38));
        nivel.setPreferredSize(new Dimension(180, 38));
        filtros.add(etiqueta("ID"), c);
        filtros.add(id, c);
        filtros.add(etiqueta("Estado"), c);
        filtros.add(estado, c);
        filtros.add(etiqueta("Nivel"), c);
        filtros.add(nivel, c);
        c.weightx = 1;
        filtros.add(new JLabel(), c);
        c.weightx = 0;
        filtros.add(new Boton("Limpiar", Boton.Variante.SECUNDARIO, e -> limpiar()), c);
        c.insets = new Insets(0, 0, 0, 0);
        filtros.add(new Boton("Buscar", Boton.Variante.PRIMARIO, e -> buscar(true)), c);

        porFecha.setOpaque(false);
        porFecha.setFont(Tema.pequena());
        porFecha.addActionListener(e -> {
            desde.setEnabled(porFecha.isSelected());
            hasta.setEnabled(porFecha.isSelected());
        });
        JPanel fechas = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT, 10, 0));
        fechas.setOpaque(false);
        fechas.add(porFecha);
        fechas.add(etiqueta("Desde"));
        fechas.add(desde);
        fechas.add(etiqueta("Hasta"));
        fechas.add(hasta);
        GridBagConstraints f = new GridBagConstraints();
        f.gridy = 1;
        f.gridx = 0;
        f.gridwidth = 9;
        f.anchor = GridBagConstraints.WEST;
        f.insets = new Insets(12, -10, 0, 0);
        filtros.add(fechas, f);
        id.addActionListener(e -> buscar(true));

        PanelTarjeta lista = new PanelTarjeta(new BorderLayout(0, 10));
        contador.setFont(Tema.pequena());
        contador.setForeground(Tema.TEXTO_SECUNDARIO);
        lista.add(Componentes.cabeceraSeccion("Tickets", "Seleccione un ticket de la lista", contador), BorderLayout.NORTH);
        lista.add(Componentes.envolverTabla(tabla), BorderLayout.CENTER);
        tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) seleccionar();
        });

        PanelTarjeta panelDetalle = new PanelTarjeta(new BorderLayout(0, 10));
        panelDetalle.add(Componentes.desplazable(detalle), BorderLayout.CENTER);
        panelDetalle.add(Componentes.barraAcciones(escalar, resolver), BorderLayout.SOUTH);
        PanelTarjeta vacio = new PanelTarjeta(new BorderLayout());
        vacio.add(new PanelVacio("TK", "Detalle del ticket", "Seleccione un ticket para escalarlo o resolverlo."));
        derecha.setOpaque(false);
        derecha.add(vacio, "vacio");
        derecha.add(panelDetalle, "detalle");

        JSplitPane split = Componentes.dividir(lista, derecha, 0.55);
        JPanel cuerpo = new JPanel(new BorderLayout(0, 16));
        cuerpo.setOpaque(false);
        cuerpo.add(filtros, BorderLayout.NORTH);
        cuerpo.add(split, BorderLayout.CENTER);
        getContenido().add(cuerpo, BorderLayout.CENTER);
    }

    private static JLabel etiqueta(String t) {
        JLabel l = new JLabel(t);
        l.setFont(Tema.fuente(java.awt.Font.BOLD, 12));
        l.setForeground(Tema.TEXTO_SECUNDARIO);
        return l;
    }

    @Override
    public void alMostrar() {
        limpiar();
        buscar(false);
    }

    private void limpiar() {
        id.setText("");
        estado.setSelectedIndex(0);
        nivel.setSelectedIndex(0);
        porFecha.setSelected(false);
        desde.setEnabled(false);
        hasta.setEnabled(false);
        Componentes.fijarFecha(desde, java.time.LocalDateTime.now().minusDays(7));
        Componentes.fijarFecha(hasta, java.time.LocalDateTime.now());
        seleccionado = null;
        tarjetas.show(derecha, "vacio");
    }

    private void buscar(boolean avisar) {
        ServicioSoporte.FiltroTickets f = new ServicioSoporte.FiltroTickets();
        f.id = id.valor();
        f.estado = estado.getSelectedItem() instanceof EstadoTicket e ? e : null;
        f.nivel = nivel.getSelectedItem() instanceof NivelSoporte n ? n : null;
        if (porFecha.isSelected()) {
            f.desde = Componentes.valorFecha(desde).toLocalDate();
            f.hasta = Componentes.valorFecha(hasta).toLocalDate();
        }
        try {
            List<Ticket> lista = servicio.buscar(f);
            modelo.setDatos(lista);
            contador.setText(lista.size() + " ticket(s)");
            seleccionado = null;
            tarjetas.show(derecha, "vacio");
            if (lista.isEmpty() && avisar) {
                Mensajes.sinResultados(this, "No hay tickets que cumplan los criterios de búsqueda.");
            }
        } catch (ExcepcionBaseDatos ex) {
            Mensajes.errorBaseDatos(this, ex.getMessage());
        }
    }

    private void seleccionar() {
        int f = tabla.getSelectedRow();
        if (f < 0) return;
        seleccionado = modelo.getFila(tabla.convertRowIndexToModel(f));
        DetalleTicket.llenar(detalle, seleccionado);
        boolean abierto = seleccionado.getEstado() != EstadoTicket.RESUELTO;
        escalar.setEnabled(abierto && seleccionado.getNivelActual().getNumero() < 3);
        resolver.setEnabled(abierto);
        tarjetas.show(derecha, "detalle");
    }

    private void escalar() {
        if (seleccionado == null) return;
        NivelSoporte n = EscalarTicketDialog.elegir(this, seleccionado, nav.servicios().catalogos());
        if (n == null) return;
        try {
            nav.servicios().escalarTicket().escalar(seleccionado, n);
            Mensajes.exito(this, "Ticket escalado", "El ticket " + seleccionado.getCodigo() + " fue escalado a "
                    + n.getNombre() + ".");
            buscar(false);
        } catch (ExcepcionNegocio ex) {
            Mensajes.advertencia(this, "No se pudo escalar", ex.getMessage());
        } catch (ExcepcionBaseDatos ex) {
            Mensajes.errorBaseDatos(this, ex.getMessage());
        }
    }

    private void resolver() {
        if (seleccionado == null) return;
        if (ResolverTicketDialog.resolver(this, seleccionado, nav.servicios().resolverTicket())) {
            Mensajes.exito(this, "Ticket actualizado", "El ticket " + seleccionado.getCodigo() + " quedó en estado "
                    + seleccionado.getEstado().getEtiqueta() + ".");
            buscar(false);
        }
    }
}
