package edu.udistrital.ChibchaWeb.presentation.vistas.migracion;

import edu.udistrital.ChibchaWeb.presentation.puertos.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.LoteMigracion;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.RegistroMigrado;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ServicioMigracion;
import edu.udistrital.ChibchaWeb.presentation.componentes.Boton;
import edu.udistrital.ChibchaWeb.presentation.componentes.Componentes;
import edu.udistrital.ChibchaWeb.presentation.componentes.Insignia;
import edu.udistrital.ChibchaWeb.presentation.componentes.Mensajes;
import edu.udistrital.ChibchaWeb.presentation.componentes.ModeloTabla;
import edu.udistrital.ChibchaWeb.presentation.componentes.PanelTarjeta;
import edu.udistrital.ChibchaWeb.presentation.componentes.PanelVacio;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Navegador;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Rutas;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Vista;
import edu.udistrital.ChibchaWeb.presentation.tema.Tema;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.util.stream.Collectors;

/** MIG-003 Verificar Datos Insertados (RF-28): valida la confiabilidad de los registros migrados.
 * <p>Fuera de alcance (contrato_casos_de_uso.pdf, cláusula segunda: MIG-003). Se conserva sin cambios con su servicio simulado (ADR-003).
 */
public class VerificarDatosPanel extends Vista {
    private final PuertoMigracion servicio;
    private final JComboBox<LoteMigracion> lote = Componentes.combo(new LoteMigracion[0]);
    private final JCheckBox soloErrores = new JCheckBox("Mostrar solo registros con inconsistencias");
    private final ModeloTabla<RegistroMigrado> modelo = new ModeloTabla<RegistroMigrado>()
            .columna("ID origen", RegistroMigrado::getIdentificadorOrigen)
            .columna("Entidad destino", RegistroMigrado::getEntidadDestino)
            .columna("ID destino", r -> r.getIdentificadorDestino() == 0 ? "—" : String.valueOf(r.getIdentificadorDestino()))
            .columna("Hash origen", RegistroMigrado::getHashOrigen)
            .columna("Resultado", r -> new Insignia(r.isValido() ? "Válido" : "No válido",
                    r.isValido() ? Insignia.Tono.EXITO : Insignia.Tono.ERROR))
            .columna("Verificado", r -> r.isVerificado() ? "Sí" : "No")
            .columna("Observación", RegistroMigrado::getObservacion);
    private final JLabel resumen = new JLabel(" ");
    private final CardLayout tarjetas = new CardLayout();
    private final JPanel centro = new JPanel(tarjetas);

    public VerificarDatosPanel(Navegador nav) {
        super(nav, "Verificar Datos Insertados", "MIG-003 · Compare cada registro migrado con su hash de origen.",
                Rutas.MIGRACION);
        this.servicio = nav.servicios().migracion();
        PanelTarjeta barra = new PanelTarjeta(new BorderLayout(12, 0));
        barra.conRelleno(14, 18);
        lote.setPreferredSize(new Dimension(340, 38));
        JPanel izquierda = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        izquierda.setOpaque(false);
        JLabel l = new JLabel("Lote de migración");
        l.setFont(Tema.fuente(java.awt.Font.BOLD, 12));
        l.setForeground(Tema.TEXTO_SECUNDARIO);
        izquierda.add(l);
        izquierda.add(lote);
        soloErrores.setOpaque(false);
        soloErrores.setFont(Tema.pequena());
        izquierda.add(soloErrores);
        barra.add(izquierda, BorderLayout.CENTER);
        barra.add(new Boton("Verificar", Boton.Variante.PRIMARIO, e -> verificar()), BorderLayout.EAST);
        lote.addActionListener(e -> cargarRegistros());
        soloErrores.addActionListener(e -> cargarRegistros());

        PanelTarjeta tabla = new PanelTarjeta(new BorderLayout(0, 10));
        resumen.setFont(Tema.negrita());
        tabla.add(resumen, BorderLayout.NORTH);
        tabla.add(Componentes.envolverTabla(Componentes.tabla(modelo)), BorderLayout.CENTER);
        PanelTarjeta vacio = new PanelTarjeta(new BorderLayout());
        vacio.add(new PanelVacio("VD", "No hay lotes de migración",
                "Ejecute primero MIG-002 Migrar Datos de Sistema Anterior."));
        centro.setOpaque(false);
        centro.add(vacio, "vacio");
        centro.add(tabla, "tabla");

        JPanel cuerpo = new JPanel(new BorderLayout(0, 16));
        cuerpo.setOpaque(false);
        cuerpo.add(barra, BorderLayout.NORTH);
        cuerpo.add(centro, BorderLayout.CENTER);
        getContenido().add(cuerpo, BorderLayout.CENTER);
    }

    @Override
    public void alMostrar() {
        lote.setModel(new DefaultComboBoxModel<>(servicio.lotes().toArray(new LoteMigracion[0])));
        tarjetas.show(centro, servicio.lotes().isEmpty() ? "vacio" : "tabla");
        cargarRegistros();
    }

    private void cargarRegistros() {
        LoteMigracion l = (LoteMigracion) lote.getSelectedItem();
        if (l == null) {
            modelo.setDatos(java.util.List.of());
            resumen.setText(" ");
            return;
        }
        modelo.setDatos(l.getRegistros().stream().filter(r -> !soloErrores.isSelected() || !r.isValido())
                .collect(Collectors.toList()));
        long validos = l.getRegistros().stream().filter(RegistroMigrado::isValido).count();
        long verificados = l.getRegistros().stream().filter(RegistroMigrado::isVerificado).count();
        resumen.setForeground(validos == l.getRegistros().size() ? Tema.EXITO : Tema.ADVERTENCIA);
        resumen.setText(l.getCodigo() + " · " + l.getEstado().getEtiqueta() + " · " + validos + " de "
                + l.getRegistros().size() + " registros válidos · " + verificados + " verificados");
    }

    private void verificar() {
        LoteMigracion l = (LoteMigracion) lote.getSelectedItem();
        if (l == null) {
            Mensajes.advertencia(this, "Sin lotes", "No hay lotes de migración para verificar.");
            return;
        }
        try {
            int[] r = servicio.verificar(l);
            cargarRegistros();
            if (r[1] == 0) {
                Mensajes.exito(this, "Verificación exitosa", "Los " + r[0] + " registros migrados son confiables.");
            } else {
                Mensajes.advertencia(this, "Verificación con inconsistencias", r[0] + " registros íntegros y " + r[1]
                        + " con inconsistencias. Revise la columna Observación.");
            }
        } catch (ExcepcionBaseDatos ex) {
            Mensajes.errorBaseDatos(this, ex.getMessage());
        }
    }
}
