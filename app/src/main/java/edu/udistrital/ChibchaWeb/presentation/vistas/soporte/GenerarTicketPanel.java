package edu.udistrital.ChibchaWeb.presentation.vistas.soporte;

import edu.udistrital.ChibchaWeb.presentation.puertos.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Cliente;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.SitioWeb;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Ticket;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ServicioSoporte;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.Sesion;
import edu.udistrital.ChibchaWeb.presentation.componentes.Boton;
import edu.udistrital.ChibchaWeb.presentation.componentes.CampoTexto;
import edu.udistrital.ChibchaWeb.presentation.componentes.Componentes;
import edu.udistrital.ChibchaWeb.presentation.componentes.FormularioBuilder;
import edu.udistrital.ChibchaWeb.presentation.componentes.Mensajes;
import edu.udistrital.ChibchaWeb.presentation.componentes.PanelTarjeta;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Navegador;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Rutas;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Vista;
import edu.udistrital.ChibchaWeb.presentation.tema.Tema;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.JSpinner;
import javax.swing.JTextArea;
import java.awt.BorderLayout;
import java.time.LocalDateTime;

/**
 * TCK-002 Generar Ticket: título, detalle secuencial de acciones, comportamiento anómalo y fecha/hora
 * del evento, con opciones Enviar y Cancelar (RF-23).
 */
public class GenerarTicketPanel extends Vista {
    private final PuertoGenerarTicket servicio;
    private final CampoTexto titulo = new CampoTexto("Título breve que describa el problema");
    private final JComboBox<SitioWeb> sitio = Componentes.combo(new SitioWeb[0]);
    private final JTextArea acciones = Componentes.areaTexto(5);
    private final JTextArea anomalia = Componentes.areaTexto(4);
    private final JSpinner fecha = Componentes.selectorFechaHora(true);

    public GenerarTicketPanel(Navegador nav) {
        super(nav, "Generar ticket", "TCK-002 · Describa la novedad reportada en su sitio web.", Rutas.SOPORTE);
        this.servicio = nav.servicios().generarTicket();
        PanelTarjeta tarjeta = new PanelTarjeta(new BorderLayout(0, 12));
        tarjeta.conRelleno(22, 26);
        FormularioBuilder f = new FormularioBuilder(2);
        f.campoAncho("Título", titulo, true);
        f.obligatorio("Sitio web afectado", sitio);
        f.obligatorio("Fecha y hora del evento", fecha);
        f.campoAncho("Detalle secuencial de las acciones realizadas antes de la falla",
                Componentes.envolverArea(acciones), true);
        f.campoAncho("Comportamiento anómalo o mensaje de error visualizado", Componentes.envolverArea(anomalia), true);
        PanelTarjeta info = new PanelTarjeta(new BorderLayout()).conColores(Tema.INFO_SUAVE, new java.awt.Color(0xC7D7F5));
        info.conRelleno(10, 14);
        info.add(Componentes.parrafo("Al enviar, el ticket recibe un ID, se asigna al <b>Nivel 1</b> de enrutamiento con "
                + "estado <b>Pendiente</b> y se vincula su usuario, correo y la fecha y hora de creación.", 640));
        f.componente(info);
        tarjeta.add(f.construir(), BorderLayout.CENTER);
        getContenido().add(Componentes.desplazable(tarjeta), BorderLayout.CENTER);
        getContenido().add(Componentes.barraAcciones(
                new Boton("Cancelar", Boton.Variante.SECUNDARIO, e -> volver()),
                new Boton("Enviar", Boton.Variante.PRIMARIO, e -> enviar())), BorderLayout.SOUTH);
    }

    @Override
    public void alMostrar() {
        Cliente c = (Cliente) Sesion.persona();
        sitio.setModel(new DefaultComboBoxModel<>(c.getSitiosWeb().toArray(new SitioWeb[0])));
        titulo.setText("");
        acciones.setText("");
        anomalia.setText("");
        Componentes.fijarFecha(fecha, LocalDateTime.now().withSecond(0).withNano(0));
    }

    private void enviar() {
        try {
            Ticket t = servicio.generarTicket((Cliente) Sesion.persona(), (SitioWeb) sitio.getSelectedItem(),
                    titulo.valor(), acciones.getText(), anomalia.getText(), Componentes.valorFecha(fecha));
            Mensajes.exito(this, "Ticket registrado", "Se registró el ticket " + t.getCodigo()
                    + " en el Nivel 1 con estado Pendiente.\nRecibirá la respuesta en " + t.getCorreoSesion() + ".");
            volver();
        } catch (ExcepcionNegocio ex) {
            Mensajes.error(this, "Error en los datos", ex.getMessage());
        } catch (ExcepcionBaseDatos ex) {
            Mensajes.errorBaseDatos(this, ex.getMessage());
        }
    }
}
