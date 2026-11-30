package edu.udistrital.ChibchaWeb.presentation.vistas.consultas;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Cliente;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Distribuidor;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Dominio;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Persona;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.SitioWeb;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Venta;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.Formatos;
import edu.udistrital.ChibchaWeb.presentation.componentes.Avatar;
import edu.udistrital.ChibchaWeb.presentation.componentes.Boton;
import edu.udistrital.ChibchaWeb.presentation.componentes.Componentes;
import edu.udistrital.ChibchaWeb.presentation.componentes.Insignia;
import edu.udistrital.ChibchaWeb.presentation.componentes.ModeloTabla;
import edu.udistrital.ChibchaWeb.presentation.componentes.PanelDetalle;
import edu.udistrital.ChibchaWeb.presentation.tema.Tema;
import edu.udistrital.ChibchaWeb.presentation.vistas.comun.DetallesPersona;

import javax.swing.BorderFactory;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;

/** RF-15 Vista detallada de cliente, distribuidor o empleado con opción Cerrar. */
public class DetallePersonaDialog extends JDialog {
    public DetallePersonaDialog(Component padre, Persona persona) {
        super(Componentes.ventanaDe(padre),
                "Vista detallada · " + persona.getTipoPersona(), ModalityType.APPLICATION_MODAL);
        JPanel raiz = new JPanel(new BorderLayout(0, 16));
        raiz.setBackground(Tema.SUPERFICIE);
        raiz.setBorder(BorderFactory.createEmptyBorder(22, 26, 18, 26));

        JPanel cabecera = new JPanel(new BorderLayout(14, 0));
        cabecera.setOpaque(false);
        cabecera.add(new Avatar(Avatar.iniciales(persona.getNombreCompleto()), 52, Tema.PRIMARIO_SUAVE, Tema.PRIMARIO, true),
                BorderLayout.WEST);
        JPanel textos = new JPanel(new BorderLayout(0, 4));
        textos.setOpaque(false);
        JLabel nombre = new JLabel(persona.getNombreCompleto());
        nombre.setFont(Tema.titulo());
        textos.add(nombre, BorderLayout.NORTH);
        JPanel chips = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        chips.setOpaque(false);
        chips.add(new Insignia(persona.getTipoPersona(), Insignia.Tono.INFO));
        if (persona.getUsuario() != null) {
            String estado = persona.getUsuario().getEstadoCuenta().getEtiqueta();
            chips.add(new Insignia("Cuenta " + estado.toLowerCase(), Insignia.tonoPara(estado)));
        }
        textos.add(chips, BorderLayout.CENTER);
        cabecera.add(textos, BorderLayout.CENTER);
        raiz.add(cabecera, BorderLayout.NORTH);

        JTabbedPane pestanas = Componentes.pestanas();
        PanelDetalle detalle = new PanelDetalle(3);
        DetallesPersona.detallados(detalle, persona);
        detalle.terminar();
        detalle.setBorder(BorderFactory.createEmptyBorder(14, 6, 6, 6));
        pestanas.addTab("Información", Componentes.desplazable(detalle));
        if (persona instanceof Cliente c) {
            ModeloTabla<SitioWeb> sitios = new ModeloTabla<SitioWeb>()
                    .columna("Sitio", SitioWeb::getNombre)
                    .columna("Dominio", SitioWeb::getUrlDominio)
                    .columna("Plan", s -> s.getPlan().getNombre())
                    .columna("Alta", s -> Formatos.fecha(s.getFechaAlta()))
                    .columna("Estado", s -> new Insignia(s.isActivo() ? "Activo" : "Inactivo",
                            s.isActivo() ? Insignia.Tono.EXITO : Insignia.Tono.ERROR));
            sitios.setDatos(c.getSitiosWeb());
            pestanas.addTab("Sitios web (" + c.getSitiosWeb().size() + ")",
                    Componentes.envolverTabla(Componentes.tabla(sitios)));
            ModeloTabla<Dominio> dominios = new ModeloTabla<Dominio>()
                    .columna("URL", Dominio::getUrl)
                    .columna("Origen", d -> d.getOrigen().getEtiqueta())
                    .columna("Registro", d -> Formatos.fecha(d.getFechaRegistro()))
                    .columna("Vencimiento", d -> Formatos.fecha(d.getFechaVencimiento()));
            dominios.setDatos(c.getDominios());
            pestanas.addTab("Dominios (" + c.getDominios().size() + ")",
                    Componentes.envolverTabla(Componentes.tabla(dominios)));
        }
        if (persona instanceof Distribuidor d) {
            ModeloTabla<Venta> ventas = new ModeloTabla<Venta>()
                    .columna("Fecha", v -> Formatos.fecha(v.getFecha()))
                    .columna("Cliente", Venta::getCliente)
                    .columna("Plan", v -> v.getPlan().getNombre())
                    .columna("Valor", v -> Formatos.moneda(v.getValor()))
                    .columna("Estado", v -> new Insignia(v.getEstado().getEtiqueta(), Insignia.tonoPara(v.getEstado().getEtiqueta())));
            ventas.setDatos(d.getVentas());
            pestanas.addTab("Ventas (" + d.getVentas().size() + ")", Componentes.envolverTabla(Componentes.tabla(ventas)));
        }
        pestanas.setPreferredSize(new Dimension(760, 420));
        raiz.add(pestanas, BorderLayout.CENTER);
        Boton cerrar = new Boton("Cerrar", Boton.Variante.PRIMARIO, e -> dispose());
        raiz.add(Componentes.filaBotones(FlowLayout.RIGHT, cerrar), BorderLayout.SOUTH);
        getRootPane().setDefaultButton(cerrar);
        setContentPane(raiz);
        pack();
        setLocationRelativeTo(getOwner());
    }
}
