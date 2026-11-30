package edu.udistrital.ChibchaWeb.vista.vistas.migracion;

import edu.udistrital.ChibchaWeb.controlador.puertos.*;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.LoteMigracion;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.Formatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ServicioMigracion;
import edu.udistrital.ChibchaWeb.vista.componentes.Componentes;
import edu.udistrital.ChibchaWeb.vista.componentes.Insignia;
import edu.udistrital.ChibchaWeb.vista.componentes.MenuOpciones;
import edu.udistrital.ChibchaWeb.vista.componentes.ModeloTabla;
import edu.udistrital.ChibchaWeb.vista.componentes.PanelTarjeta;
import edu.udistrital.ChibchaWeb.vista.navegacion.Navegador;
import edu.udistrital.ChibchaWeb.vista.navegacion.Rutas;
import edu.udistrital.ChibchaWeb.vista.navegacion.Vista;

import javax.swing.JPanel;
import java.awt.BorderLayout;

/** MIG-001 Gestionar Migración de Datos.
 * <p>Fuera de alcance (contrato_casos_de_uso.pdf, cláusula segunda: MIG-001). Se conserva sin cambios con su servicio simulado (ADR-003).
 */
public class GestionMigracionPanel extends Vista {
    private final PuertoMigracion servicio;
    private final ModeloTabla<LoteMigracion> modelo = new ModeloTabla<LoteMigracion>()
            .columna("Lote", LoteMigracion::getCodigo)
            .columna("Fecha", l -> Formatos.fechaHora(l.getFechaEjecucion()))
            .columna("Sistema origen", LoteMigracion::getSistemaOrigen)
            .columna("Leídos", Integer.class, LoteMigracion::getTotalLeidos)
            .columna("Migrados", Integer.class, LoteMigracion::getTotalMigrados)
            .columna("Rechazados", Integer.class, LoteMigracion::getTotalRechazados)
            .columna("Estado", l -> new Insignia(l.getEstado().getEtiqueta(), Insignia.tonoPara(l.getEstado().getEtiqueta())));

    public GestionMigracionPanel(Navegador nav) {
        super(nav, "Migración de Datos", "MIG-001 · Traslado de los registros del sistema legado (RF-27, RF-28).",
                Rutas.INICIO);
        this.servicio = nav.servicios().migracion();
        JPanel cuerpo = new JPanel(new BorderLayout(0, 20));
        cuerpo.setOpaque(false);
        MenuOpciones menu = new MenuOpciones(2)
                .agregar("MD", "Migrar Datos de Sistema Anterior",
                        "Leer, transformar e insertar los registros de hosting del sistema legado.", "MIG-002",
                        () -> nav.ir(Rutas.MIG_MIGRAR))
                .agregar("VD", "Verificar Datos Insertados",
                        "Comprobar la integridad de los registros migrados contra su hash de origen.", "MIG-003",
                        () -> nav.ir(Rutas.MIG_VERIFICAR));
        cuerpo.add(menu, BorderLayout.NORTH);
        PanelTarjeta lotes = new PanelTarjeta(new BorderLayout(0, 10));
        lotes.add(Componentes.cabeceraSeccion("Lotes ejecutados", "Historial de migraciones", null), BorderLayout.NORTH);
        lotes.add(Componentes.envolverTabla(Componentes.tabla(modelo)), BorderLayout.CENTER);
        cuerpo.add(lotes, BorderLayout.CENTER);
        getContenido().add(cuerpo, BorderLayout.CENTER);
    }

    @Override
    public void alMostrar() {
        modelo.setDatos(servicio.lotes());
    }
}
