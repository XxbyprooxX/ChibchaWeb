package edu.udistrital.ChibchaWeb.presentation.vistas.pagos;

import edu.udistrital.ChibchaWeb.presentation.puertos.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Cargo;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Pagador;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.TarjetaCredito;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.Formatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ServicioPagos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.Sesion;
import edu.udistrital.ChibchaWeb.presentation.componentes.Boton;
import edu.udistrital.ChibchaWeb.presentation.componentes.CampoTexto;
import edu.udistrital.ChibchaWeb.presentation.componentes.Componentes;
import edu.udistrital.ChibchaWeb.presentation.componentes.FormularioBuilder;
import edu.udistrital.ChibchaWeb.presentation.componentes.Mensajes;
import edu.udistrital.ChibchaWeb.presentation.tema.Tema;

import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.math.BigDecimal;

/**
 * PAG-002 Formulario de cobro con opciones Cargar y Cancelar: nombre del cobrador, ID del cliente o
 * distribuidor, razón o motivo del cobro y monto total a pagar.
 */
public class FormularioCobroDialog extends JDialog {
    private final PuertoCargarPago servicio;
    private final Pagador pagador;
    private final CampoTexto cobrador = new CampoTexto("Nombre del cobrador");
    private final CampoTexto idPagador = new CampoTexto("");
    private final JTextArea motivo = Componentes.areaTexto(3);
    private final CampoTexto monto = new CampoTexto("0");
    private final JComboBox<TarjetaCredito> tarjeta;
    private final JLabel cupo = new JLabel(" ");
    private Cargo resultado;

    private FormularioCobroDialog(Component padre, Pagador pagador, PuertoCargarPago servicio) {
        super(Componentes.ventanaDe(padre), "Formulario de cobro",
                ModalityType.APPLICATION_MODAL);
        this.servicio = servicio;
        this.pagador = pagador;
        tarjeta = Componentes.combo(pagador.getTarjetas().toArray(new TarjetaCredito[0]));
        JPanel raiz = new JPanel(new BorderLayout(0, 14));
        raiz.setBackground(Tema.SUPERFICIE);
        raiz.setBorder(BorderFactory.createEmptyBorder(22, 26, 18, 26));
        raiz.add(Componentes.cabeceraSeccion("Cargar pago a tarjeta de crédito",
                pagador.getTipoPersona() + ": " + pagador.getNombreCompleto(), null), BorderLayout.NORTH);

        cobrador.setText(Sesion.persona().getNombreCompleto());
        idPagador.setText(pagador.getIdentificacion());
        idPagador.setEditable(false);
        idPagador.setBackground(new java.awt.Color(0xF4F6F9));
        monto.setText(servicio.valorSugerido(pagador).toPlainString());
        motivo.setText(pagador instanceof edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Cliente c && c.getPlan() != null
                ? "Pago plan " + c.getPlan().getNombre() + " · periodo " + c.getPeriodoPago().getNombre().toLowerCase()
                : "Cobro por distribución autorizada ChibchaWeb");
        FormularioBuilder f = new FormularioBuilder(2);
        f.obligatorio("Nombre del cobrador", cobrador);
        f.obligatorio("ID del cliente o distribuidor", idPagador);
        f.campoAncho("Razón o motivo del cobro", Componentes.envolverArea(motivo), true);
        f.obligatorio("Monto total a pagar (COP)", monto);
        f.obligatorio("Tarjeta de crédito", tarjeta);
        cupo.setFont(Tema.pequena());
        cupo.setForeground(Tema.TEXTO_SECUNDARIO);
        f.componente(cupo);
        tarjeta.addActionListener(e -> actualizarCupo());
        actualizarCupo();
        JPanel cuerpo = f.construir();
        cuerpo.setPreferredSize(new Dimension(560, 300));
        raiz.add(cuerpo, BorderLayout.CENTER);
        Boton cargar = new Boton("Cargar", Boton.Variante.PRIMARIO, e -> cargar());
        raiz.add(Componentes.filaBotones(FlowLayout.RIGHT,
                new Boton("Cancelar", Boton.Variante.SECUNDARIO, e -> dispose()), cargar), BorderLayout.SOUTH);
        getRootPane().setDefaultButton(cargar);
        setContentPane(raiz);
        setResizable(false);
        pack();
        setLocationRelativeTo(getOwner());
    }

    /** Abre el formulario y devuelve el cargo registrado (aprobado o rechazado) o null si se canceló. */
    public static Cargo abrir(Component padre, Pagador pagador, PuertoCargarPago servicio) {
        FormularioCobroDialog d = new FormularioCobroDialog(padre, pagador, servicio);
        d.setVisible(true);
        return d.resultado;
    }

    private void actualizarCupo() {
        TarjetaCredito t = (TarjetaCredito) tarjeta.getSelectedItem();
        cupo.setText(t == null ? "El pagador no tiene tarjetas registradas."
                : "Titular: " + t.getNombreTitular() + " · vence " + t.getVencimiento()
                + " · cupo disponible " + Formatos.moneda(t.getCupoDisponible()));
    }

    private void cargar() {
        BigDecimal valor;
        try {
            valor = Formatos.parsearMonto(monto.valor());
        } catch (NumberFormatException ex) {
            monto.marcarError(true);
            Mensajes.error(this, "Monto inválido", "Ingrese el monto en números, sin símbolos.");
            return;
        }
        if (cobrador.valor().isEmpty()) {
            cobrador.marcarError(true);
            Mensajes.error(this, "Datos incompletos", "Ingrese el nombre del cobrador.");
            return;
        }
        try {
            resultado = servicio.cargarPago(pagador, (TarjetaCredito) tarjeta.getSelectedItem(), valor,
                    motivo.getText(), cobrador.valor());
            dispose();
        } catch (ExcepcionNegocio ex) {
            Mensajes.error(this, "Error en los datos", ex.getMessage());
        } catch (ExcepcionBaseDatos ex) {
            Mensajes.errorBaseDatos(this, ex.getMessage());
        }
    }
}
