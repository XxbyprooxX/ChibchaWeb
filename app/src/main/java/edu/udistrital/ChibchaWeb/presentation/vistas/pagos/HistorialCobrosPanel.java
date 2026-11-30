package edu.udistrital.ChibchaWeb.presentation.vistas.pagos;

import edu.udistrital.ChibchaWeb.presentation.puertos.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Cargo;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.EstadoCargo;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.Formatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ServicioPagos;
import edu.udistrital.ChibchaWeb.presentation.componentes.Componentes;
import edu.udistrital.ChibchaWeb.presentation.componentes.Insignia;
import edu.udistrital.ChibchaWeb.presentation.componentes.Mensajes;
import edu.udistrital.ChibchaWeb.presentation.componentes.ModeloTabla;
import edu.udistrital.ChibchaWeb.presentation.componentes.PanelTarjeta;
import edu.udistrital.ChibchaWeb.presentation.componentes.TarjetaMetrica;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Navegador;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Rutas;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Vista;
import edu.udistrital.ChibchaWeb.presentation.tema.Tema;

import javax.swing.JComboBox;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

/** RF-16 / RF-17: historial de cargos a tarjeta de crédito registrados en el sistema. */
public class HistorialCobrosPanel extends Vista {
    private final PuertoHistorialCobros servicio;
    private final ModeloTabla<Cargo> modelo = new ModeloTabla<Cargo>()
            .columna("Fecha", c -> Formatos.fechaHora(c.getFecha()))
            .columna("Pagador", c -> c.getPagador().getNombreCompleto())
            .columna("Tipo", c -> c.getPagador().getTipoPersona())
            .columna("Motivo", Cargo::getMotivo)
            .columna("Tarjeta", c -> c.getTarjeta().toString())
            .columna("Monto", c -> Formatos.moneda(c.getMonto()))
            .columna("Estado", c -> new Insignia(c.getEstado().getEtiqueta(), Insignia.tonoPara(c.getEstado().getEtiqueta())))
            .columna("Autorización", c -> c.getCodigoAutorizacion().isEmpty() ? "—" : c.getCodigoAutorizacion())
            .columna("Cobrador", Cargo::getCobrador);
    private final JComboBox<String> filtro = Componentes.combo(new String[]{"Todos", "Aprobado", "Rechazado"});
    private final JPanel metricas = new JPanel(new GridLayout(1, 3, 16, 0));

    public HistorialCobrosPanel(Navegador nav) {
        super(nav, "Historial de cobros", "Cargos enviados a las franquicias VISA, MASTERCARD y DINERS.", Rutas.PAGOS);
        this.servicio = nav.servicios().historialCobros();
        filtro.addActionListener(e -> alMostrar());
        getEncabezado().agregarAccion(filtro);
        JPanel cuerpo = new JPanel(new BorderLayout(0, 16));
        cuerpo.setOpaque(false);
        metricas.setOpaque(false);
        cuerpo.add(metricas, BorderLayout.NORTH);
        PanelTarjeta tabla = new PanelTarjeta(new BorderLayout());
        tabla.add(Componentes.envolverTabla(Componentes.tabla(modelo)), BorderLayout.CENTER);
        cuerpo.add(tabla, BorderLayout.CENTER);
        getContenido().add(cuerpo, BorderLayout.CENTER);
    }

    @Override
    public void alMostrar() {
        try {
            List<Cargo> todos = servicio.cargos();
            String f = (String) filtro.getSelectedItem();
            List<Cargo> lista = todos.stream().filter(c -> "Todos".equals(f) || c.getEstado().getEtiqueta().equals(f))
                    .collect(Collectors.toList());
            modelo.setDatos(lista);
            BigDecimal aprobado = todos.stream().filter(c -> c.getEstado() == EstadoCargo.APROBADO)
                    .map(Cargo::getMonto).reduce(BigDecimal.ZERO, BigDecimal::add);
            metricas.removeAll();
            metricas.add(new TarjetaMetrica("Cargos registrados", String.valueOf(todos.size()), "en total", Tema.PRIMARIO));
            metricas.add(new TarjetaMetrica("Recaudo aprobado", Formatos.moneda(aprobado), "suma de cargos aprobados", Tema.EXITO));
            metricas.add(new TarjetaMetrica("Rechazados", String.valueOf(todos.stream()
                    .filter(c -> c.getEstado() == EstadoCargo.RECHAZADO).count()), "por la franquicia", Tema.ERROR));
            metricas.revalidate();
            metricas.repaint();
        } catch (ExcepcionBaseDatos ex) {
            Mensajes.errorBaseDatos(this, ex.getMessage());
        }
    }
}
