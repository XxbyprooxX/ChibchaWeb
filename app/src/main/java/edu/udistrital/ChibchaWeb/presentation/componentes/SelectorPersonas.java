package edu.udistrital.ChibchaWeb.presentation.componentes;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Persona;
import edu.udistrital.ChibchaWeb.presentation.tema.Tema;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import java.awt.BorderLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;
import java.util.function.Supplier;
import java.util.stream.Collectors;

/**
 * "Mostrar lista de ... con opción Seleccionar": tabla filtrable de perfiles con botón Seleccionar.
 */
public class SelectorPersonas<T extends Persona> extends PanelTarjeta {
    private final ModeloTabla<T> modelo;
    private final JTable tabla;
    private final CampoTexto filtro = new CampoTexto("Filtrar por nombre, identificación, usuario o correo");
    private final Supplier<List<T>> proveedor;
    private final JLabel contador = new JLabel();
    private List<T> todos = List.of();

    public SelectorPersonas(String titulo, ModeloTabla<T> modelo, Supplier<List<T>> proveedor, Consumer<T> alSeleccionar) {
        super(new BorderLayout(0, 12));
        this.modelo = modelo;
        this.proveedor = proveedor;
        this.tabla = Componentes.tabla(modelo);
        contador.setFont(Tema.pequena());
        contador.setForeground(Tema.TEXTO_SECUNDARIO);

        JPanel arriba = new JPanel(new BorderLayout(0, 10));
        arriba.setOpaque(false);
        arriba.add(Componentes.cabeceraSeccion(titulo, null, contador), BorderLayout.NORTH);
        arriba.add(filtro, BorderLayout.CENTER);
        add(arriba, BorderLayout.NORTH);
        add(Componentes.envolverTabla(tabla), BorderLayout.CENTER);

        Boton seleccionar = new Boton("Seleccionar", Boton.Variante.PRIMARIO, e -> {
            T sel = getSeleccionado();
            if (sel == null) {
                Mensajes.advertencia(this, "Sin selección", "Seleccione un registro de la lista.");
            } else {
                alSeleccionar.accept(sel);
            }
        });
        add(Componentes.filaBotones(java.awt.FlowLayout.RIGHT, seleccionar), BorderLayout.SOUTH);
        tabla.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2 && getSeleccionado() != null) {
                    alSeleccionar.accept(getSeleccionado());
                }
            }
        });
        filtro.getDocument().addDocumentListener(new OyenteDocumento(this::aplicarFiltro));
    }

    public void recargar() {
        todos = proveedor.get();
        aplicarFiltro();
    }

    private void aplicarFiltro() {
        String f = filtro.valor().toLowerCase(Locale.ROOT);
        List<T> lista = todos.stream().filter(p -> f.isEmpty()
                || (p.getNombreCompleto() + " " + p.getIdentificacion() + " " + p.getNombreUsuario() + " " + p.getCorreo())
                .toLowerCase(Locale.ROOT).contains(f)).collect(Collectors.toList());
        modelo.setDatos(lista);
        contador.setText(lista.size() + " registro(s)");
    }

    public T getSeleccionado() {
        int fila = tabla.getSelectedRow();
        return fila < 0 ? null : modelo.getFila(tabla.convertRowIndexToModel(fila));
    }

    public JTable getTabla() {
        return tabla;
    }
}
