package edu.udistrital.ChibchaWeb.vista.vistas.dominios;

import edu.udistrital.ChibchaWeb.controlador.puertos.*;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Cliente;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.EstadoSolicitudDominio;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.SolicitudDominio;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionRed;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ServicioDominios;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.Sesion;
import edu.udistrital.ChibchaWeb.vista.componentes.Boton;
import edu.udistrital.ChibchaWeb.vista.componentes.CampoTexto;
import edu.udistrital.ChibchaWeb.vista.componentes.Componentes;
import edu.udistrital.ChibchaWeb.vista.componentes.FormularioBuilder;
import edu.udistrital.ChibchaWeb.vista.componentes.Mensajes;
import edu.udistrital.ChibchaWeb.vista.componentes.PanelTarjeta;
import edu.udistrital.ChibchaWeb.vista.navegacion.Navegador;
import edu.udistrital.ChibchaWeb.vista.navegacion.Rutas;
import edu.udistrital.ChibchaWeb.vista.navegacion.Vista;

import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagLayout;
import java.util.List;

/**
 * DOM-002 Solicitar Registro de Dominio: formulario con tres URL y Cédula/NIT del propietario
 * (opciones Enviar y Cancelar) → validación → XML → envío al registrador externo.
 */
public class SolicitarRegistroDominioPanel extends Vista {
    private final PuertoSolicitarRegistroDominio servicio;
    private final CampoTexto identificacion = new CampoTexto("Cédula o NIT del propietario");
    private final CampoTexto[] urls = {
            new CampoTexto("www.miempresa.com.co"), new CampoTexto("www.miempresa.co"), new CampoTexto("www.mi-empresa.com")};

    public SolicitarRegistroDominioPanel(Navegador nav) {
        super(nav, "Solicitar Registro de Dominio",
                "DOM-002 · Indique tres opciones en orden de prioridad; el registrador asigna la primera disponible.",
                Rutas.DOMINIOS);
        this.servicio = nav.servicios().solicitarRegistroDominio();
        PanelTarjeta tarjeta = new PanelTarjeta(new BorderLayout(0, 12));
        tarjeta.conRelleno(26, 30);
        tarjeta.setPreferredSize(new Dimension(620, 470));
        FormularioBuilder f = new FormularioBuilder(1);
        f.seccion("Propietario del dominio", null);
        f.obligatorio("Cédula / NIT del propietario", identificacion);
        f.seccion("Opciones de dominio", "Formato: www.nombre.extensión");
        for (int i = 0; i < urls.length; i++) {
            f.obligatorio("Opción " + (i + 1) + (i == 0 ? " (prioridad más alta)" : ""), urls[i]);
        }
        tarjeta.add(f.construir(), BorderLayout.CENTER);
        tarjeta.add(Componentes.filaBotones(FlowLayout.RIGHT,
                new Boton("Cancelar", Boton.Variante.SECUNDARIO, e -> volver()),
                new Boton("Enviar", Boton.Variante.PRIMARIO, e -> enviar())), BorderLayout.SOUTH);
        JPanel centro = new JPanel(new GridBagLayout());
        centro.setOpaque(false);
        centro.add(tarjeta);
        getContenido().add(Componentes.desplazable(centro), BorderLayout.CENTER);
    }

    @Override
    public void alMostrar() {
        identificacion.setText(Sesion.persona().getIdentificacion());
        for (CampoTexto u : urls) {
            u.setText("");
        }
    }

    private void enviar() {
        List<String> lista = List.of(urls[0].valor(), urls[1].valor(), urls[2].valor());
        String errores = servicio.validarSolicitud(identificacion.valor(), lista);
        for (int i = 0; i < urls.length; i++) {
            urls[i].marcarError(!ServicioDominios.urlValida(lista.get(i)));
        }
        if (!errores.isEmpty()) {
            if (!Mensajes.errorDatosReintentar(this, errores)) {
                volver();
            }
            return;
        }
        try {
            SolicitudDominio s = servicio.solicitarRegistro((Cliente) Sesion.persona(), identificacion.valor(), lista);
            new XmlSolicitudDialog(this, s).setVisible(true);
            if (s.getEstado() == EstadoSolicitudDominio.REGISTRADA) {
                Mensajes.exito(this, "Solicitud enviada", "La solicitud fue enviada al registrador.\n" + s.getObservacion());
            } else {
                Mensajes.advertencia(this, "Solicitud enviada",
                        "La solicitud fue enviada, pero ninguna de las opciones está disponible. Intente con otras URL.");
            }
            volver();
        } catch (ExcepcionBaseDatos ex) {
            Mensajes.errorBaseDatos(this, ex.getMessage());
        } catch (ExcepcionRed ex) {
            Mensajes.errorRed(this, ex.getMessage());
        } catch (ExcepcionNegocio ex) {
            Mensajes.error(this, "Error en los datos", ex.getMessage());
        }
    }
}
