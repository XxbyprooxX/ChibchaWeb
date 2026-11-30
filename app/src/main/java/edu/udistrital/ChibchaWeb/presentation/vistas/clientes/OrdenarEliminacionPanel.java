package edu.udistrital.ChibchaWeb.presentation.vistas.clientes;

import edu.udistrital.ChibchaWeb.presentation.puertos.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Cliente;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.SolicitudEliminacion;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.Formatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ServicioPerfiles;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.Sesion;
import edu.udistrital.ChibchaWeb.presentation.componentes.Boton;
import edu.udistrital.ChibchaWeb.presentation.componentes.Componentes;
import edu.udistrital.ChibchaWeb.presentation.componentes.FormularioBuilder;
import edu.udistrital.ChibchaWeb.presentation.componentes.Mensajes;
import edu.udistrital.ChibchaWeb.presentation.componentes.PanelTarjeta;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Navegador;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Rutas;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Vista;
import edu.udistrital.ChibchaWeb.presentation.tema.Tema;

import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridBagLayout;

/** CLI-004 Ordenar Eliminación de Perfil: confirmación de solicitud con opciones Confirmar y Cancelar. */
public class OrdenarEliminacionPanel extends Vista {
    private final PuertoOrdenarEliminacionPerfilCliente servicio;
    private final JTextArea motivo = Componentes.areaTexto(4);
    private final JLabel estado = new JLabel();
    private final Boton confirmar = new Boton("Confirmar", Boton.Variante.PELIGRO, e -> confirmar());

    public OrdenarEliminacionPanel(Navegador nav) {
        super(nav, "Ordenar Eliminación de Perfil",
                "CLI-004 · La solicitud se envía al Administrador, quien realiza la eliminación definitiva.",
                Rutas.CLIENTES);
        this.servicio = nav.servicios().ordenarEliminacionPerfilCliente();
        PanelTarjeta tarjeta = new PanelTarjeta(new BorderLayout(0, 16));
        tarjeta.conRelleno(26, 30);
        tarjeta.setPreferredSize(new java.awt.Dimension(640, 470));

        PanelTarjeta aviso = new PanelTarjeta(new BorderLayout()).conColores(Tema.ERROR_SUAVE, new java.awt.Color(0xF5C2BD));
        aviso.conRelleno(14, 16);
        aviso.add(Componentes.parrafo("<b style='color:#B42318'>Esta acción no se puede deshacer.</b><br>"
                + "Al atender la solicitud se eliminarán su perfil, sus credenciales de acceso, sus sitios web "
                + "y la información de pago asociada.", 520), BorderLayout.CENTER);
        tarjeta.add(aviso, BorderLayout.NORTH);

        FormularioBuilder f = new FormularioBuilder(1);
        f.campoAncho("Motivo de la solicitud (opcional)", Componentes.envolverArea(motivo), false);
        estado.setFont(Tema.negrita());
        f.componente(estado);
        tarjeta.add(f.construir(), BorderLayout.CENTER);
        tarjeta.add(Componentes.filaBotones(FlowLayout.RIGHT,
                new Boton("Cancelar", Boton.Variante.SECUNDARIO, e -> cancelar()), confirmar), BorderLayout.SOUTH);

        JPanel centro = new JPanel(new GridBagLayout());
        centro.setOpaque(false);
        centro.add(tarjeta);
        getContenido().add(centro, BorderLayout.CENTER);
    }

    @Override
    public void alMostrar() {
        motivo.setText("");
        SolicitudEliminacion s = servicio.solicitudPendiente((Cliente) Sesion.persona());
        if (s != null) {
            estado.setForeground(Tema.ADVERTENCIA);
            estado.setText("Ya tiene una solicitud pendiente desde el " + Formatos.fechaHora(s.getFechaSolicitud()) + ".");
            confirmar.setEnabled(false);
        } else {
            estado.setForeground(Tema.TEXTO_SECUNDARIO);
            estado.setText("¿Confirma que desea solicitar la eliminación de su perfil?");
            confirmar.setEnabled(true);
        }
    }

    private void cancelar() {
        Mensajes.info(this, "Solicitud cancelada", "No se registró ninguna solicitud de eliminación.");
        volver();
    }

    private void confirmar() {
        try {
            String texto = motivo.getText().isBlank() ? "Sin motivo indicado" : motivo.getText().trim();
            servicio.ordenarEliminacion((Cliente) Sesion.persona(), texto);
            Mensajes.exito(this, "Solicitud registrada",
                    "Su solicitud fue registrada y se notificó al Administrador.");
            volver();
        } catch (ExcepcionNegocio ex) {
            Mensajes.advertencia(this, "Solicitud existente", ex.getMessage());
        } catch (ExcepcionBaseDatos ex) {
            Mensajes.errorBaseDatos(this, ex.getMessage());
        }
    }
}
