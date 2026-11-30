package edu.udistrital.ChibchaWeb.presentation.componentes;

import edu.udistrital.ChibchaWeb.presentation.tema.Tema;

import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.ListSelectionModel;
import javax.swing.SpinnerDateModel;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Calendar;
import java.util.Date;

/** Fábrica de componentes Swing con el estilo de ChibchaWeb. */
public final class Componentes {
    private Componentes() {
    }

    public static JLabel titulo(String texto) {
        JLabel l = new JLabel(texto);
        l.setFont(Tema.subtitulo());
        l.setForeground(Tema.TEXTO);
        return l;
    }

    public static JLabel texto(String texto) {
        JLabel l = new JLabel(texto);
        l.setFont(Tema.normal());
        l.setForeground(Tema.TEXTO_SECUNDARIO);
        return l;
    }

    /**
     * Párrafo HTML con ajuste de línea. {@code ancho} se expresa en píxeles reales; el motor HTML de Swing
     * escala las longitudes CSS (≈ 4/3), por lo que se compensa aquí.
     */
    public static JLabel parrafo(String html, int ancho) {
        JLabel l = new JLabel("<html><div style='width:" + anchoCss(ancho) + "px'>" + html + "</div></html>");
        l.setFont(Tema.normal());
        l.setForeground(Tema.TEXTO_SECUNDARIO);
        return fijarTamanoHtml(l);
    }

    /**
     * Calcula y fija el tamaño preferido de una etiqueta HTML con ajuste de línea. Evita que su altura
     * cambie entre pack() y el layout final (lo que colapsaría a los componentes vecinos).
     */
    public static JLabel fijarTamanoHtml(JLabel l) {
        Object vista = l.getClientProperty(javax.swing.plaf.basic.BasicHTML.propertyKey);
        if (vista instanceof javax.swing.text.View v) {
            float ancho = v.getPreferredSpan(javax.swing.text.View.X_AXIS);
            v.setSize(ancho, 0);
            int alto = (int) Math.ceil(v.getPreferredSpan(javax.swing.text.View.Y_AXIS));
            java.awt.Insets in = l.getInsets();
            l.setPreferredSize(new Dimension((int) Math.ceil(ancho) + in.left + in.right, alto + in.top + in.bottom));
        }
        return l;
    }

    /** Ventana propietaria de un componente (el propio componente si ya es una ventana). */
    public static java.awt.Window ventanaDe(Component c) {
        if (c == null) return null;
        if (c instanceof java.awt.Window w) return w;
        return javax.swing.SwingUtilities.getWindowAncestor(c);
    }

    public static javax.swing.JTabbedPane pestanas() {
        javax.swing.JTabbedPane p = new javax.swing.JTabbedPane();
        p.setUI(new PestanasUI());
        return p;
    }

    public static javax.swing.JProgressBar barraProgreso() {
        javax.swing.JProgressBar b = new javax.swing.JProgressBar(0, 100);
        b.setUI(new javax.swing.plaf.basic.BasicProgressBarUI() {
            @Override
            protected Color getSelectionBackground() {
                return Tema.TEXTO;
            }

            @Override
            protected Color getSelectionForeground() {
                return Color.WHITE;
            }
        });
        b.setForeground(Tema.PRIMARIO);
        b.setBackground(new Color(0xE7ECF3));
        b.setBorder(BorderFactory.createEmptyBorder());
        b.setStringPainted(true);
        b.setFont(Tema.fuente(Font.BOLD, 11));
        b.setPreferredSize(new Dimension(10, 18));
        return b;
    }

    public static int anchoCss(int pixeles) {
        return Math.round(pixeles * 0.75f);
    }

    public static <T> JComboBox<T> combo(T[] valores) {
        JComboBox<T> c = new JComboBox<>(valores);
        estilizarCombo(c);
        return c;
    }

    public static <T> void estilizarCombo(JComboBox<T> c) {
        c.setFont(Tema.normal());
        c.setBackground(Tema.SUPERFICIE);
        c.setPreferredSize(new Dimension(c.getPreferredSize().width, 38));
        c.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                                                          boolean isSelected, boolean cellHasFocus) {
                JLabel l = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                l.setBorder(BorderFactory.createEmptyBorder(6, 8, 6, 8));
                if (value == null) {
                    l.setText("Seleccione...");
                    l.setForeground(Tema.TEXTO_SUAVE);
                }
                return l;
            }
        });
    }

    public static JTextArea areaTexto(int filas) {
        JTextArea a = new JTextArea(filas, 20);
        a.setFont(Tema.normal());
        a.setLineWrap(true);
        a.setWrapStyleWord(true);
        a.setForeground(Tema.TEXTO);
        a.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));
        return a;
    }

    public static JScrollPane envolverArea(JTextArea area) {
        JScrollPane s = new JScrollPane(area);
        s.setBorder(new BordeCampo() {
            @Override
            public java.awt.Insets getBorderInsets(Component c) {
                return new java.awt.Insets(2, 2, 2, 2);
            }

            @Override
            public java.awt.Insets getBorderInsets(Component c, java.awt.Insets insets) {
                insets.set(2, 2, 2, 2);
                return insets;
            }
        });
        area.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent e) {
                s.repaint();
            }

            @Override
            public void focusLost(java.awt.event.FocusEvent e) {
                s.repaint();
            }
        });
        return estilizarScroll(s);
    }

    public static JTable tabla(ModeloTabla<?> modelo) {
        JTable t = new JTable(modelo);
        t.setFont(Tema.normal());
        t.setRowHeight(34);
        t.setShowVerticalLines(false);
        t.setShowHorizontalLines(true);
        t.setGridColor(new Color(0xEDF0F4));
        t.setIntercellSpacing(new Dimension(0, 1));
        t.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        t.setFillsViewportHeight(true);
        javax.swing.table.TableRowSorter<javax.swing.table.TableModel> orden = new javax.swing.table.TableRowSorter<>(modelo);
        ComparadorCeldas comparador = new ComparadorCeldas();
        for (int i = 0; i < modelo.getColumnCount(); i++) {
            orden.setComparator(i, comparador);
        }
        t.setRowSorter(orden);
        t.setBackground(Tema.SUPERFICIE);
        t.setSelectionBackground(Tema.SELECCION);
        t.setSelectionForeground(Tema.TEXTO);
        JTableHeader h = t.getTableHeader();
        h.setReorderingAllowed(false);
        h.setPreferredSize(new Dimension(h.getPreferredSize().width, 36));
        h.setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                                                           boolean hasFocus, int row, int column) {
                JLabel l = (JLabel) super.getTableCellRendererComponent(table, value, false, false, row, column);
                l.setFont(Tema.fuente(Font.BOLD, 12));
                l.setForeground(Tema.TEXTO_SECUNDARIO);
                l.setBackground(new Color(0xF1F4F8));
                l.setOpaque(true);
                l.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(0, 0, 1, 0, Tema.BORDE),
                        BorderFactory.createEmptyBorder(0, 12, 0, 12)));
                return l;
            }
        });
        DefaultTableCellRenderer celdas = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected,
                                                           boolean hasFocus, int row, int column) {
                if (value instanceof Insignia ins) {
                    JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));
                    p.setBackground(isSelected ? Tema.SELECCION : row % 2 == 1 ? Tema.FILA_ALTERNA : Tema.SUPERFICIE);
                    p.add(ins);
                    return p;
                }
                JLabel l = (JLabel) super.getTableCellRendererComponent(table, value, isSelected, false, row, column);
                l.setBorder(BorderFactory.createEmptyBorder(0, 12, 0, 12));
                l.setForeground(Tema.TEXTO);
                if (!isSelected) {
                    l.setBackground(row % 2 == 1 ? Tema.FILA_ALTERNA : Tema.SUPERFICIE);
                }
                l.setHorizontalAlignment(value instanceof Number ? SwingConstants.RIGHT : SwingConstants.LEFT);
                return l;
            }
        };
        t.setDefaultRenderer(Object.class, celdas);
        t.setDefaultRenderer(Number.class, celdas);
        t.setDefaultRenderer(Integer.class, celdas);
        t.setDefaultRenderer(Long.class, celdas);
        return t;
    }

    public static JScrollPane envolverTabla(JTable tabla) {
        JScrollPane s = new JScrollPane(tabla);
        s.setBorder(BorderFactory.createLineBorder(Tema.BORDE));
        s.getViewport().setBackground(Tema.SUPERFICIE);
        return estilizarScroll(s);
    }

    public static JScrollPane desplazable(JComponent contenido) {
        JScrollPane s = new JScrollPane(new PanelDesplazable(contenido));
        s.setBorder(BorderFactory.createEmptyBorder());
        s.setViewportBorder(null);
        s.setOpaque(false);
        s.getViewport().setOpaque(false);
        s.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        estilizarScroll(s);
        return s;
    }

    /** Aplica la barra de desplazamiento delgada a un JScrollPane. */
    public static JScrollPane estilizarScroll(JScrollPane s) {
        s.getVerticalScrollBar().setUI(new BarraDesplazamientoUI());
        s.getHorizontalScrollBar().setUI(new BarraDesplazamientoUI());
        s.getVerticalScrollBar().setUnitIncrement(18);
        s.getVerticalScrollBar().setOpaque(false);
        s.getHorizontalScrollBar().setOpaque(false);
        javax.swing.JPanel esquina = new javax.swing.JPanel();
        esquina.setBackground(Tema.SUPERFICIE);
        s.setCorner(JScrollPane.UPPER_RIGHT_CORNER, esquina);
        return s;
    }

    /** Panel dividido maestro-detalle con divisor limpio. */
    public static javax.swing.JSplitPane dividir(JComponent izquierda, JComponent derecha, double peso) {
        javax.swing.JSplitPane split = new javax.swing.JSplitPane(javax.swing.JSplitPane.HORIZONTAL_SPLIT, izquierda, derecha);
        javax.swing.plaf.basic.BasicSplitPaneUI ui = new javax.swing.plaf.basic.BasicSplitPaneUI();
        split.setUI(ui);
        ui.getDivider().setBorder(null);
        split.setResizeWeight(peso);
        split.setBorder(null);
        split.setDividerSize(16);
        split.setOpaque(false);
        split.setContinuousLayout(true);
        return split;
    }

    public static JPanel filaBotones(int alineacion, JComponent... botones) {
        JPanel p = new JPanel(new FlowLayout(alineacion, 10, 0));
        p.setOpaque(false);
        for (JComponent b : botones) {
            p.add(b);
        }
        return p;
    }

    /** Barra inferior de acciones de un formulario (botones alineados a la derecha). */
    public static JPanel barraAcciones(JComponent... botones) {
        JPanel p = filaBotones(FlowLayout.RIGHT, botones);
        p.setBorder(BorderFactory.createEmptyBorder(14, 0, 0, 0));
        return p;
    }

    public static JSpinner selectorFechaHora(boolean conHora) {
        SpinnerDateModel m = new SpinnerDateModel(new Date(), null, null, Calendar.MINUTE);
        JSpinner s = new JSpinner(m);
        s.setEditor(new JSpinner.DateEditor(s, conHora ? "dd/MM/yyyy HH:mm" : "dd/MM/yyyy"));
        s.setFont(Tema.normal());
        s.setPreferredSize(new Dimension(160, 38));
        return s;
    }

    public static LocalDateTime valorFecha(JSpinner s) {
        return LocalDateTime.ofInstant(((Date) s.getValue()).toInstant(), ZoneId.systemDefault());
    }

    public static void fijarFecha(JSpinner s, LocalDateTime f) {
        s.setValue(Date.from(f.atZone(ZoneId.systemDefault()).toInstant()));
    }

    /** Panel con título de sección a la izquierda y componente opcional a la derecha. */
    public static JPanel cabeceraSeccion(String titulo, String descripcion, JComponent derecha) {
        JPanel p = new JPanel(new BorderLayout(10, 0));
        p.setOpaque(false);
        JPanel t = new JPanel(new BorderLayout(0, 2));
        t.setOpaque(false);
        t.add(titulo(titulo), BorderLayout.NORTH);
        if (descripcion != null) {
            JLabel d = texto(descripcion);
            d.setFont(Tema.pequena());
            t.add(d, BorderLayout.CENTER);
        }
        p.add(t, BorderLayout.CENTER);
        if (derecha != null) {
            p.add(derecha, BorderLayout.EAST);
        }
        p.setBorder(BorderFactory.createEmptyBorder(0, 0, 12, 0));
        return p;
    }
}
