package edu.udistrital.ChibchaWeb.vista.vistas.consultas;

import edu.udistrital.ChibchaWeb.controlador.puertos.*;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Persona;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ServicioConsultas;
import edu.udistrital.ChibchaWeb.vista.componentes.Boton;
import edu.udistrital.ChibchaWeb.vista.componentes.CampoTexto;
import edu.udistrital.ChibchaWeb.vista.componentes.Componentes;
import edu.udistrital.ChibchaWeb.vista.componentes.Insignia;
import edu.udistrital.ChibchaWeb.vista.componentes.Mensajes;
import edu.udistrital.ChibchaWeb.vista.componentes.ModeloTabla;
import edu.udistrital.ChibchaWeb.vista.componentes.PanelDetalle;
import edu.udistrital.ChibchaWeb.vista.componentes.PanelTarjeta;
import edu.udistrital.ChibchaWeb.vista.componentes.PanelVacio;
import edu.udistrital.ChibchaWeb.vista.navegacion.Navegador;
import edu.udistrital.ChibchaWeb.vista.navegacion.Rutas;
import edu.udistrital.ChibchaWeb.vista.navegacion.Vista;
import edu.udistrital.ChibchaWeb.vista.tema.Tema;
import edu.udistrital.ChibchaWeb.vista.vistas.comun.DetallesPersona;

import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.List;

/**
 * Base de CONS-002/003/004: formulario de filtros (Buscar / Limpiar) → lista de resultados con opción
 * Seleccionar → datos básicos con opciones Más detalles y Salir → vista detallada (Cerrar).
 */
public abstract class ConsultaPersonasPanel<T extends Persona> extends Vista {
    protected final PuertoConsultas servicio;
    private final JComboBox<ServicioConsultas.Criterio> criterio;
    private final CampoTexto valor = new CampoTexto("Valor a buscar", 24);
    private final ModeloTabla<T> modelo;
    private final JTable tabla;
    private final CardLayout tarjetasResultados = new CardLayout();
    private final JPanel resultados = new JPanel(tarjetasResultados);
    private final PanelDetalle basicos = new PanelDetalle(4);
    private final JPanel panelBasicos;
    private final JLabel contador = new JLabel(" ");
    private T seleccionado;

    protected ConsultaPersonasPanel(Navegador nav, String titulo, String descripcion, String sigla,
                                    ServicioConsultas.Criterio[] criterios, Class<T> tipo) {
        super(nav, titulo, descripcion, Rutas.CONSULTAS);
        this.servicio = nav.servicios().consultas();
        criterio = Componentes.combo(criterios);
        modelo = columnas();
        tabla = Componentes.tabla(modelo);

        PanelTarjeta filtros = new PanelTarjeta(new GridBagLayout());
        filtros.conRelleno(16, 18);
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(0, 0, 0, 12);
        c.fill = GridBagConstraints.HORIZONTAL;
        c.gridy = 0;
        JLabel l1 = new JLabel("Filtrar por");
        l1.setFont(Tema.fuente(java.awt.Font.BOLD, 12));
        l1.setForeground(Tema.TEXTO_SECUNDARIO);
        filtros.add(l1, c);
        criterio.setPreferredSize(new Dimension(190, 38));
        filtros.add(criterio, c);
        c.weightx = 1;
        filtros.add(valor, c);
        c.weightx = 0;
        filtros.add(new Boton("Limpiar", Boton.Variante.SECUNDARIO, e -> limpiar()), c);
        c.insets = new Insets(0, 0, 0, 0);
        filtros.add(new Boton("Buscar", Boton.Variante.PRIMARIO, e -> buscar(true)), c);
        valor.addActionListener(e -> buscar(true));
        if (servicio.soloPropio(tipo)) {
            c.gridy = 1;
            c.gridx = 0;
            c.gridwidth = 5;
            c.insets = new Insets(12, 0, 0, 0);
            filtros.add(new Insignia("Su rol solo permite consultar su propia información", Insignia.Tono.ADVERTENCIA), c);
        }

        PanelTarjeta lista = new PanelTarjeta(new BorderLayout(0, 10));
        contador.setFont(Tema.pequena());
        contador.setForeground(Tema.TEXTO_SECUNDARIO);
        lista.add(Componentes.cabeceraSeccion("Resultados", "Seleccione un registro para ver sus datos básicos", contador),
                BorderLayout.NORTH);
        resultados.setOpaque(false);
        resultados.add(new PanelVacio(sigla, "Realice una búsqueda",
                "Elija un criterio, escriba un valor y pulse Buscar. Deje el valor vacío para listar todo."), "vacio");
        resultados.add(Componentes.envolverTabla(tabla), "tabla");
        lista.add(resultados, BorderLayout.CENTER);
        lista.add(Componentes.filaBotones(FlowLayout.RIGHT,
                new Boton("Seleccionar", Boton.Variante.PRIMARIO, e -> seleccionar())), BorderLayout.SOUTH);
        tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) seleccionar();
        });
        tabla.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                if (e.getClickCount() == 2 && seleccionado != null) {
                    verDetalle();
                }
            }
        });

        PanelTarjeta tarjetaBasicos = new PanelTarjeta(new BorderLayout(0, 6));
        tarjetaBasicos.add(basicos, BorderLayout.CENTER);
        tarjetaBasicos.add(Componentes.filaBotones(FlowLayout.RIGHT,
                new Boton("Salir", Boton.Variante.SECUNDARIO, e -> volver()),
                new Boton("Más detalles", Boton.Variante.PRIMARIO, e -> {
                    if (seleccionado != null) verDetalle();
                })), BorderLayout.SOUTH);
        panelBasicos = tarjetaBasicos;
        panelBasicos.setVisible(false);

        JPanel cuerpo = new JPanel(new BorderLayout(0, 16));
        cuerpo.setOpaque(false);
        cuerpo.add(filtros, BorderLayout.NORTH);
        cuerpo.add(lista, BorderLayout.CENTER);
        cuerpo.add(panelBasicos, BorderLayout.SOUTH);
        getContenido().add(cuerpo, BorderLayout.CENTER);
    }

    /** «¿Opción seleccionada?» = Más detalles → «Consultar datos detallados» → vista detallada (opción Cerrar). */
    private void verDetalle() {
        try {
            servicio.verDetalle(seleccionado);
            new DetallePersonaDialog(this, seleccionado).setVisible(true);
        } catch (ExcepcionBaseDatos ex) {
            Mensajes.errorBaseDatos(this, ex.getMessage());
        } catch (ExcepcionNegocio ex) {
            Mensajes.error(this, "Consulta no permitida", ex.getMessage());
        }
    }

    protected abstract ModeloTabla<T> columnas();

    protected abstract List<T> consultar(ServicioConsultas.Criterio criterio, String valor) throws ExcepcionBaseDatos;

    protected abstract String nombrePlural();

    @Override
    public void alMostrar() {
        limpiar();
        if (servicio.soloPropio(tipoConsulta())) {
            buscar(false);
        }
    }

    protected abstract Class<T> tipoConsulta();

    private void limpiar() {
        valor.setText("");
        criterio.setSelectedIndex(0);
        modelo.setDatos(List.of());
        contador.setText(" ");
        seleccionado = null;
        panelBasicos.setVisible(false);
        tarjetasResultados.show(resultados, "vacio");
    }

    private void buscar(boolean avisar) {
        try {
            List<T> lista = consultar((ServicioConsultas.Criterio) criterio.getSelectedItem(), valor.valor());
            seleccionado = null;
            panelBasicos.setVisible(false);
            if (lista.isEmpty()) {
                modelo.setDatos(List.of());
                contador.setText("0 resultados");
                tarjetasResultados.show(resultados, "vacio");
                if (avisar) {
                    Mensajes.sinResultados(this, "No se encontraron " + nombrePlural() + " con el criterio indicado.");
                }
                return;
            }
            modelo.setDatos(lista);
            contador.setText(lista.size() + " resultado(s)");
            tarjetasResultados.show(resultados, "tabla");
        } catch (ExcepcionBaseDatos ex) {
            Mensajes.errorBaseDatos(this, ex.getMessage());
        }
    }

    private void seleccionar() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) return;
        seleccionado = modelo.getFila(tabla.convertRowIndexToModel(fila));
        basicos.limpiar();
        DetallesPersona.basicos(basicos, seleccionado);
        basicos.terminar();
        panelBasicos.setVisible(true);
        revalidate();
    }
}
