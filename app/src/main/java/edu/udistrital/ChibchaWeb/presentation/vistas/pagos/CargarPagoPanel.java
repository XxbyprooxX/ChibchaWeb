package edu.udistrital.ChibchaWeb.presentation.vistas.pagos;

import edu.udistrital.ChibchaWeb.presentation.puertos.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Cargo;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Cliente;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.EstadoCargo;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Pagador;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.Formatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ServicioPagos;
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

import java.awt.BorderLayout;
import java.util.List;

/**
 * PAG-002 Cargar Pago a Tarjeta de Crédito: listado de clientes y distribuidores con opción Seleccionar →
 * información de la persona con opciones Cargar pago y Cancelar → formulario de cobro.
 */
public class CargarPagoPanel extends VistaSeleccionDetalle<Pagador> {
    private static final String PANEL_DETALLE = "detalle";
    private final PuertoCargarPago servicio;
    private final PanelDetalle detalle = new PanelDetalle(2);

    public CargarPagoPanel(Navegador nav) {
        super(nav, "Cargar Pago a Tarjeta de Crédito",
                "PAG-002 · El cargo se envía a la franquicia de la tarjeta (simulada) para su aprobación.",
                Rutas.PAGOS, "Clientes y distribuidores", "CP",
                "Seleccione el cliente o distribuidor al que desea cargar el pago.");
        this.servicio = nav.servicios().cargarPago();
        PanelTarjeta panel = new PanelTarjeta(new BorderLayout(0, 12));
        panel.add(Componentes.cabeceraSeccion("Información de la persona seleccionada", null, null), BorderLayout.NORTH);
        panel.add(Componentes.desplazable(detalle), BorderLayout.CENTER);
        panel.add(Componentes.barraAcciones(
                new Boton("Cancelar", Boton.Variante.SECUNDARIO, e -> reiniciar()),
                new Boton("Cargar pago", Boton.Variante.PRIMARIO, e -> cargarPago())), BorderLayout.SOUTH);
        agregarPanel(PANEL_DETALLE, panel);
    }

    @Override
    protected ModeloTabla<Pagador> columnas() {
        return new ModeloTabla<Pagador>()
                .columna("Tipo", p -> new Insignia(p.getTipoPersona(),
                        p instanceof Cliente ? Insignia.Tono.INFO : Insignia.Tono.ACENTO))
                .columna("Identificación", Pagador::getIdentificacion)
                .columna("Nombre", Pagador::getNombreCompleto)
                .columna("Tarjeta", p -> p.getTarjetaPredeterminada() == null ? "—" : p.getTarjetaPredeterminada().toString());
    }

    @Override
    protected List<Pagador> cargarLista() {
        try {
            return servicio.pagadores();
        } catch (ExcepcionBaseDatos ex) {
            Mensajes.errorBaseDatos(this, ex.getMessage());
            return List.of();
        }
    }

    @Override
    protected void mostrarSeleccion(Pagador p) {
        detalle.limpiar()
                .seccion(p.getTipoPersona())
                .dato("Nombre", p.getNombreCompleto())
                .dato("Identificación", p.getIdentificacion())
                .dato("Correo", p.getCorreo())
                .dato("Teléfono", p.getTelefono());
        if (p instanceof Cliente c) {
            detalle.dato("Paquete", c.getPlan() == null ? "—" : c.getPlan().getNombre())
                    .dato("Plan de pago", c.getPeriodoPago() == null ? "—" : c.getPeriodoPago().getNombre());
        }
        detalle.dato("Valor sugerido", Formatos.moneda(servicio.valorSugerido(p)));
        detalle.seccion("Tarjetas registradas");
        p.getTarjetas().forEach(t -> detalle.dato(t.getFranquicia().getNombre(), t.getNumeroEnmascarado()
                + " · vence " + t.getVencimiento()));
        detalle.terminar();
        mostrarPanel(PANEL_DETALLE);
    }

    private void cargarPago() {
        if (seleccionado == null) return;
        Cargo cargo = FormularioCobroDialog.abrir(this, seleccionado, nav.servicios().cargarPago());
        if (cargo == null) {
            return;
        }
        if (cargo.getEstado() == EstadoCargo.APROBADO) {
            Mensajes.exito(this, "Pago registrado", "La franquicia " + cargo.getTarjeta().getFranquicia().getNombre()
                    + " aprobó el cargo por " + Formatos.moneda(cargo.getMonto()) + ".\nCódigo de autorización: "
                    + cargo.getCodigoAutorizacion());
        } else {
            Mensajes.error(this, "Pago rechazado", "La franquicia rechazó el cargo por "
                    + Formatos.moneda(cargo.getMonto()) + ". Verifique el cupo de la tarjeta o intente con otro medio.");
        }
        volver();
    }
}
