package edu.udistrital.ChibchaWeb.presentation.vistas.distribuidores;

import edu.udistrital.ChibchaWeb.presentation.puertos.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.ChequeComision;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Distribuidor;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Venta;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.Formatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ServicioComisiones;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ServicioPerfiles;
import edu.udistrital.ChibchaWeb.presentation.componentes.Boton;
import edu.udistrital.ChibchaWeb.presentation.componentes.Componentes;
import edu.udistrital.ChibchaWeb.presentation.componentes.Insignia;
import edu.udistrital.ChibchaWeb.presentation.componentes.Mensajes;
import edu.udistrital.ChibchaWeb.presentation.componentes.ModeloTabla;
import edu.udistrital.ChibchaWeb.presentation.componentes.PanelDetalle;
import edu.udistrital.ChibchaWeb.presentation.componentes.PanelTarjeta;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Navegador;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Rutas;
import edu.udistrital.ChibchaWeb.presentation.vistas.comun.VistaSeleccionDetalle;

import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import java.awt.BorderLayout;
import java.util.List;

/**
 * DIST-005 Generar Cheque a Distribuidor (incluye DIST-006 Calcular Comisión y DIST-007 Clasificar).
 * Lista de distribuidores → información con opción Generar cheque → documento del cheque.
 * <p>Fuera de alcance (contrato_casos_de_uso.pdf, cláusula segunda: DIST-005, DIST-006, DIST-007). Se conserva sin cambios con su servicio simulado (ADR-003).
 */
public class GenerarChequePanel extends VistaSeleccionDetalle<Distribuidor> {
    private static final String PANEL_DETALLE = "detalle";
    private final PuertoListaDistribuidores perfiles;
    private final PuertoComisiones comisiones;
    private final PanelDetalle detalle = new PanelDetalle(3);
    private final ModeloTabla<Venta> modeloVentas = new ModeloTabla<Venta>()
            .columna("Fecha", v -> Formatos.fecha(v.getFecha()))
            .columna("Cliente", Venta::getCliente)
            .columna("Plan", v -> v.getPlan().getNombre())
            .columna("Valor", v -> Formatos.moneda(v.getValor()));
    private final ModeloTabla<ChequeComision> modeloCheques = new ModeloTabla<ChequeComision>()
            .columna("Número", ChequeComision::getNumero)
            .columna("Fecha", c -> Formatos.fecha(c.getFechaEmision()))
            .columna("Categoría", c -> c.getCategoriaAplicada().getNombre())
            .columna("Valor", c -> Formatos.moneda(c.getValor()));

    public GenerarChequePanel(Navegador nav) {
        super(nav, "Generar Cheques por Comisiones",
                "DIST-005 · Básico (≤ 100 ventas activas) 10 % · Premium (> 100 ventas activas) 15 %.",
                Rutas.DISTRIBUIDORES, "Distribuidores para pago", "GC",
                "Seleccione el distribuidor al que desea pagar la comisión.");
        this.comisiones = nav.servicios().comisiones();
        this.perfiles = nav.servicios().listaDistribuidores();
        PanelTarjeta panel = new PanelTarjeta(new BorderLayout(0, 12));
        panel.add(Componentes.cabeceraSeccion("Información del distribuidor", "Clasificación y comisión calculadas", null),
                BorderLayout.NORTH);
        JPanel centro = new JPanel(new BorderLayout(0, 12));
        centro.setOpaque(false);
        centro.add(detalle, BorderLayout.NORTH);
        JTabbedPane pestanas = Componentes.pestanas();
        pestanas.addTab("Ventas activas", Componentes.envolverTabla(Componentes.tabla(modeloVentas)));
        pestanas.addTab("Cheques emitidos", Componentes.envolverTabla(Componentes.tabla(modeloCheques)));
        centro.add(pestanas, BorderLayout.CENTER);
        panel.add(centro, BorderLayout.CENTER);
        panel.add(Componentes.barraAcciones(new Boton("Generar cheque", Boton.Variante.ACENTO, e -> generar())),
                BorderLayout.SOUTH);
        agregarPanel(PANEL_DETALLE, panel);
    }

    @Override
    protected ModeloTabla<Distribuidor> columnas() {
        return ModificarDistribuidorPanel.modeloDistribuidores();
    }

    @Override
    protected List<Distribuidor> cargarLista() {
        try {
            return perfiles.distribuidores();
        } catch (ExcepcionBaseDatos ex) {
            Mensajes.errorBaseDatos(this, ex.getMessage());
            return List.of();
        }
    }

    @Override
    protected void mostrarSeleccion(Distribuidor d) {
        try {
            ServicioComisiones.DetalleComision c = comisiones.calcular(d);
            detalle.limpiar()
                    .dato("Razón social", d.getNombreCompleto())
                    .dato("NIT", d.getIdentificacion())
                    .dato("ID", d.getCodigoDistribuidor())
                    .dato("Ventas activas", String.valueOf(c.ventasActivas))
                    .dato("Categoría", new Insignia(c.categoria.getNombre(), Insignia.tonoPara(c.categoria.getNombre())))
                    .dato("Porcentaje", Formatos.porcentaje(c.porcentaje))
                    .dato("Total ventas activas", Formatos.moneda(c.totalVentas))
                    .dato("Comisión a pagar", Formatos.moneda(c.comision))
                    .dato("Correo de notificación", d.getCorreo())
                    .terminar();
            modeloVentas.setDatos(comisiones.ventasActivas(d));
            modeloCheques.setDatos(comisiones.cheques(d));
            mostrarPanel(PANEL_DETALLE);
        } catch (ExcepcionBaseDatos ex) {
            Mensajes.errorBaseDatos(this, ex.getMessage());
        }
    }

    private void generar() {
        if (seleccionado == null) return;
        try {
            ServicioComisiones.DetalleComision c = comisiones.calcular(seleccionado);
            ChequeComision cheque = comisiones.generarCheque(c);
            new ChequeDialog(this, cheque).setVisible(true);
            Mensajes.exito(this, "Cheque generado", "Se generó el cheque " + cheque.getNumero() + " por "
                    + Formatos.moneda(cheque.getValor()) + " y se notificó a " + seleccionado.getNombreCompleto() + ".");
            volver();
        } catch (ExcepcionNegocio ex) {
            Mensajes.advertencia(this, "Sin comisión", ex.getMessage());
        } catch (ExcepcionBaseDatos ex) {
            Mensajes.errorBaseDatos(this, ex.getMessage());
        }
    }
}
