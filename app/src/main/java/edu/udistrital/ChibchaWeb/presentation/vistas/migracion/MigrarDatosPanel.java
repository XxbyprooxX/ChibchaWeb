package edu.udistrital.ChibchaWeb.presentation.vistas.migracion;

import edu.udistrital.ChibchaWeb.presentation.puertos.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.LoteMigracion;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ServicioMigracion;
import edu.udistrital.ChibchaWeb.presentation.componentes.Boton;
import edu.udistrital.ChibchaWeb.presentation.componentes.Componentes;
import edu.udistrital.ChibchaWeb.presentation.componentes.FormularioBuilder;
import edu.udistrital.ChibchaWeb.presentation.componentes.Mensajes;
import edu.udistrital.ChibchaWeb.presentation.componentes.PanelTarjeta;
import edu.udistrital.ChibchaWeb.presentation.componentes.TarjetaMetrica;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Navegador;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Rutas;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Vista;
import edu.udistrital.ChibchaWeb.presentation.tema.Tema;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingWorker;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

/**
 * MIG-002 Migrar Datos de Sistema Anterior (incluye MIG-003 Verificar Datos Insertados).
 * Ejecuta la migración en segundo plano con SwingWorker, barra de progreso y bitácora.
 * <p>Fuera de alcance (contrato_casos_de_uso.pdf, cláusula segunda: MIG-002). Se conserva sin cambios con su servicio simulado (ADR-003).
 */
public class MigrarDatosPanel extends Vista {
    private final PuertoMigracion servicio;
    private final JComboBox<String> sistema = Componentes.combo(ServicioMigracion.SISTEMAS);
    private final JCheckBox[] entidades = new JCheckBox[ServicioMigracion.ENTIDADES.length];
    private final JCheckBox verificar = new JCheckBox("Verificar datos insertados al finalizar (MIG-003)");
    private final JProgressBar progreso = Componentes.barraProgreso();
    private final JTextArea bitacora = new JTextArea();
    private final JPanel resumen = new JPanel(new GridLayout(1, 3, 12, 0));
    private final Boton iniciar = new Boton("Iniciar migración", Boton.Variante.PRIMARIO, e -> iniciar());
    private final Boton cancelar = new Boton("Cancelar", Boton.Variante.SECUNDARIO, e -> cancelar());
    private SwingWorker<LoteMigracion, Object[]> tarea;

    public MigrarDatosPanel(Navegador nav) {
        super(nav, "Migrar Datos de Sistema Anterior",
                "MIG-002 · Los registros se leen del sistema legado, se validan y se insertan en la nueva base de datos.",
                Rutas.MIGRACION);
        this.servicio = nav.servicios().migracion();
        PanelTarjeta config = new PanelTarjeta(new BorderLayout(0, 12));
        config.setPreferredSize(new Dimension(360, 10));
        FormularioBuilder f = new FormularioBuilder(1);
        f.seccion("Configuración", null);
        f.obligatorio("Sistema de origen", sistema);
        JPanel checks = new JPanel();
        checks.setOpaque(false);
        checks.setLayout(new BoxLayout(checks, BoxLayout.Y_AXIS));
        for (int i = 0; i < entidades.length; i++) {
            entidades[i] = new JCheckBox(ServicioMigracion.ENTIDADES[i], true);
            entidades[i].setOpaque(false);
            entidades[i].setFont(Tema.normal());
            checks.add(entidades[i]);
            checks.add(Box.createVerticalStrut(4));
        }
        f.campoAncho("Entidades a migrar", checks, true);
        verificar.setSelected(true);
        verificar.setEnabled(false);
        verificar.setOpaque(false);
        verificar.setFont(Tema.pequena());
        f.componente(verificar);
        config.add(f.construir(), BorderLayout.CENTER);
        config.add(Componentes.barraAcciones(cancelar, iniciar), BorderLayout.SOUTH);

        PanelTarjeta ejecucion = new PanelTarjeta(new BorderLayout(0, 12));
        JPanel norte = new JPanel(new BorderLayout(0, 12));
        norte.setOpaque(false);
        norte.add(Componentes.cabeceraSeccion("Ejecución", "Progreso y bitácora del proceso", null), BorderLayout.NORTH);
        norte.add(progreso, BorderLayout.CENTER);
        resumen.setOpaque(false);
        norte.add(resumen, BorderLayout.SOUTH);
        ejecucion.add(norte, BorderLayout.NORTH);
        bitacora.setEditable(false);
        bitacora.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        bitacora.setBackground(new Color(0x0F1E36));
        bitacora.setForeground(new Color(0xD5DEEB));
        bitacora.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));
        JScrollPane sp = new JScrollPane(bitacora);
        sp.setBorder(BorderFactory.createEmptyBorder());
        Componentes.estilizarScroll(sp);
        ejecucion.add(sp, BorderLayout.CENTER);

        JPanel cuerpo = new JPanel(new BorderLayout(16, 0));
        cuerpo.setOpaque(false);
        cuerpo.add(config, BorderLayout.WEST);
        cuerpo.add(ejecucion, BorderLayout.CENTER);
        getContenido().add(cuerpo, BorderLayout.CENTER);
    }

    @Override
    public void alMostrar() {
        if (tarea == null || tarea.isDone()) {
            progreso.setValue(0);
            bitacora.setText("Listo para iniciar. Seleccione el sistema de origen y las entidades.\n");
            pintarResumen(0, 0, 0);
            iniciar.setEnabled(true);
        }
    }

    private void pintarResumen(int leidos, int migrados, int rechazados) {
        resumen.removeAll();
        resumen.add(new TarjetaMetrica("Leídos", String.valueOf(leidos), "registros origen", Tema.PRIMARIO));
        resumen.add(new TarjetaMetrica("Migrados", String.valueOf(migrados), "insertados", Tema.EXITO));
        resumen.add(new TarjetaMetrica("Rechazados", String.valueOf(rechazados), "con errores", Tema.ERROR));
        resumen.revalidate();
        resumen.repaint();
    }

    private void log(String texto) {
        bitacora.append("[" + LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss")) + "] " + texto + "\n");
        bitacora.setCaretPosition(bitacora.getDocument().getLength());
    }

    private void cancelar() {
        if (tarea != null && !tarea.isDone()) {
            tarea.cancel(true);
            log("Migración cancelada por el usuario.");
            iniciar.setEnabled(true);
        } else {
            volver();
        }
    }

    private void iniciar() {
        List<String> seleccion = new ArrayList<>();
        for (JCheckBox c : entidades) {
            if (c.isSelected()) seleccion.add(c.getText());
        }
        if (seleccion.isEmpty()) {
            Mensajes.error(this, "Datos incompletos", "Seleccione al menos una entidad a migrar.");
            return;
        }
        String origen = (String) sistema.getSelectedItem();
        iniciar.setEnabled(false);
        bitacora.setText("");
        progreso.setValue(0);
        log("Conectando con " + origen + "...");
        tarea = new SwingWorker<>() {
            @Override
            protected LoteMigracion doInBackground() throws Exception {
                return servicio.migrar(origen, seleccion, (p, m) -> publish(new Object[]{p, m}));
            }

            @Override
            protected void process(List<Object[]> fragmentos) {
                for (Object[] f : fragmentos) {
                    progreso.setValue((Integer) f[0]);
                    log((String) f[1]);
                }
            }

            @Override
            protected void done() {
                if (isCancelled()) {
                    return;
                }
                try {
                    LoteMigracion lote = get();
                    pintarResumen(lote.getTotalLeidos(), lote.getTotalMigrados(), lote.getTotalRechazados());
                    log("Migración finalizada: " + lote.getCodigo() + " · " + lote.getEstado().getEtiqueta());
                    log("Ejecutando MIG-003 Verificar Datos Insertados...");
                    int[] v = servicio.verificar(lote);
                    log("Verificación: " + v[0] + " registros íntegros, " + v[1] + " inconsistentes.");
                    progreso.setValue(100);
                    Mensajes.exito(MigrarDatosPanel.this, "Migración completada", "Lote " + lote.getCodigo()
                            + "\nLeídos: " + lote.getTotalLeidos() + " · Migrados: " + lote.getTotalMigrados()
                            + " · Rechazados: " + lote.getTotalRechazados()
                            + "\nVerificados correctamente: " + v[0] + " · Inconsistentes: " + v[1]);
                } catch (ExecutionException ex) {
                    Throwable causa = ex.getCause();
                    if (causa instanceof ExcepcionBaseDatos) {
                        Mensajes.errorBaseDatos(MigrarDatosPanel.this, causa.getMessage());
                    } else {
                        Mensajes.error(MigrarDatosPanel.this, "Error en la migración", String.valueOf(causa.getMessage()));
                    }
                } catch (InterruptedException ex) {
                    Thread.currentThread().interrupt();
                } catch (ExcepcionBaseDatos ex) {
                    Mensajes.errorBaseDatos(MigrarDatosPanel.this, ex.getMessage());
                } finally {
                    iniciar.setEnabled(true);
                }
            }
        };
        tarea.execute();
    }
}
