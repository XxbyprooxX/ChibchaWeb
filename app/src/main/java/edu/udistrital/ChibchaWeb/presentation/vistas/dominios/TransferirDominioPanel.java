package edu.udistrital.ChibchaWeb.presentation.vistas.dominios;

import edu.udistrital.ChibchaWeb.presentation.puertos.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Cliente;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.SolicitudDominio;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ServicioDominios;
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

import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagLayout;

/**
 * DOM-003 Transferir Dominio Existente: formulario (Cédula/NIT y URL) con opciones Enviar y Cancelar;
 * el dominio se valida con el registrador antes de registrar la transferencia.
 * <p>Fuera de alcance (contrato_casos_de_uso.pdf, cláusula segunda: DOM-003). Se conserva sin cambios con su servicio simulado (ADR-003).
 */
public class TransferirDominioPanel extends Vista {
    private final PuertoTransferirDominio servicio;
    private final CampoTexto identificacion = new CampoTexto("Cédula o NIT");
    private final CampoTexto url = new CampoTexto("www.dominio-existente.com");

    public TransferirDominioPanel(Navegador nav) {
        super(nav, "Transferir Dominio Existente",
                "DOM-003 · El registrador valida que el dominio exista antes de registrar la transferencia.",
                Rutas.DOMINIOS);
        this.servicio = nav.servicios().transferirDominio();
        PanelTarjeta tarjeta = new PanelTarjeta(new BorderLayout(0, 12));
        tarjeta.conRelleno(26, 30);
        tarjeta.setPreferredSize(new Dimension(560, 330));
        FormularioBuilder f = new FormularioBuilder(1);
        f.seccion("Datos de la transferencia", null);
        f.obligatorio("Cédula / NIT", identificacion);
        f.obligatorio("URL del dominio", url);
        tarjeta.add(f.construir(), BorderLayout.CENTER);
        tarjeta.add(Componentes.filaBotones(FlowLayout.RIGHT,
                new Boton("Cancelar", Boton.Variante.SECUNDARIO, e -> volver()),
                new Boton("Enviar", Boton.Variante.PRIMARIO, e -> enviar())), BorderLayout.SOUTH);
        JPanel centro = new JPanel(new GridBagLayout());
        centro.setOpaque(false);
        centro.add(tarjeta);
        getContenido().add(centro, BorderLayout.CENTER);
    }

    @Override
    public void alMostrar() {
        identificacion.setText(Sesion.persona().getIdentificacion());
        url.setText("");
    }

    private void enviar() {
        try {
            SolicitudDominio s = servicio.transferir((Cliente) Sesion.persona(), identificacion.valor(), url.valor());
            Mensajes.exito(this, "Transferencia registrada", "El dominio " + s.getResumenUrls()
                    + " quedó asociado a su cuenta.");
            volver();
        } catch (ExcepcionNegocio ex) {
            url.marcarError(true);
            Mensajes.error(this, "Dominio no existente", ex.getMessage());
        } catch (ExcepcionBaseDatos ex) {
            Mensajes.errorBaseDatos(this, ex.getMessage());
        }
    }
}
