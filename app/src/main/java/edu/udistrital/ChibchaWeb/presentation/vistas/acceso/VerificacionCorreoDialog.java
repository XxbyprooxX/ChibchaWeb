package edu.udistrital.ChibchaWeb.presentation.vistas.acceso;

import edu.udistrital.ChibchaWeb.presentation.puertos.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionRed;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.NotificadorCorreo;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ServicioVerificacionCorreo;
import edu.udistrital.ChibchaWeb.presentation.componentes.Boton;
import edu.udistrital.ChibchaWeb.presentation.componentes.CampoTexto;
import edu.udistrital.ChibchaWeb.presentation.componentes.Componentes;
import edu.udistrital.ChibchaWeb.presentation.componentes.Mensajes;
import edu.udistrital.ChibchaWeb.presentation.componentes.PanelTarjeta;
import edu.udistrital.ChibchaWeb.presentation.tema.Tema;

import javax.swing.BorderFactory;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Window;

/**
 * ACC-006 Realizar autenticación en dos pasos: formulario de verificación con opciones
 * Verificar, Reenviar código y Cancelar (máximo 3 intentos y 5 envíos).
 */
public class VerificacionCorreoDialog extends JDialog {
    private final PuertoVerificacionCorreo servicio;
    private final CampoTexto codigo = new CampoTexto("000000", 8);
    private final JLabel estado = new JLabel();
    private final JLabel buzon = new JLabel();
    private boolean verificado;

    private VerificacionCorreoDialog(Window padre, String correo, PuertoVerificacionCorreo servicio) {
        super(padre, "Verificación de correo electrónico", ModalityType.APPLICATION_MODAL);
        this.servicio = servicio;
        JPanel raiz = new JPanel(new BorderLayout(0, 16));
        raiz.setBackground(Tema.SUPERFICIE);
        raiz.setBorder(BorderFactory.createEmptyBorder(24, 28, 20, 28));

        JPanel cabecera = new JPanel(new BorderLayout(0, 6));
        cabecera.setOpaque(false);
        JLabel t = new JLabel("Verifique su correo");
        t.setFont(Tema.titulo());
        cabecera.add(t, BorderLayout.NORTH);
        cabecera.add(Componentes.parrafo("Enviamos un código de 6 dígitos a <b>" + correo
                + "</b>. Ingréselo para confirmar que el correo le pertenece.", 360), BorderLayout.CENTER);
        raiz.add(cabecera, BorderLayout.NORTH);

        JPanel centro = new JPanel(new BorderLayout(0, 12));
        centro.setOpaque(false);
        PanelTarjeta simulado = new PanelTarjeta(new BorderLayout()).conColores(Tema.INFO_SUAVE, new java.awt.Color(0xC7D7F5));
        simulado.conRelleno(10, 14);
        buzon.setFont(Tema.pequena());
        buzon.setForeground(Tema.INFO);
        simulado.add(buzon, BorderLayout.CENTER);
        centro.add(simulado, BorderLayout.NORTH);
        codigo.setFont(Tema.fuente(Font.BOLD, 22));
        codigo.setHorizontalAlignment(SwingConstants.CENTER);
        centro.add(codigo, BorderLayout.CENTER);
        estado.setFont(Tema.pequena());
        estado.setForeground(Tema.TEXTO_SECUNDARIO);
        centro.add(estado, BorderLayout.SOUTH);
        raiz.add(centro, BorderLayout.CENTER);

        Boton verificar = new Boton("Verificar", Boton.Variante.PRIMARIO, e -> verificar());
        Boton reenviar = new Boton("Reenviar código", Boton.Variante.SECUNDARIO, e -> enviar());
        Boton cancelar = new Boton("Cancelar", Boton.Variante.SECUNDARIO, e -> dispose());
        raiz.add(Componentes.filaBotones(FlowLayout.RIGHT, cancelar, reenviar, verificar), BorderLayout.SOUTH);
        getRootPane().setDefaultButton(verificar);
        setContentPane(raiz);
        setResizable(false);
        pack();
        setLocationRelativeTo(padre);
    }

    /** Muestra el diálogo y devuelve true si el correo quedó verificado. */
    public static boolean verificar(Component padre, String correo, PuertoVerificacionCorreo servicio) {
        Window w = Componentes.ventanaDe(padre);
        VerificacionCorreoDialog d = new VerificacionCorreoDialog(w, correo, servicio);
        if (!d.enviar()) {
            return false;
        }
        d.pack();
        d.setLocationRelativeTo(w);
        d.setVisible(true);
        return d.verificado;
    }

    private boolean enviar() {
        try {
            NotificadorCorreo.CorreoEnviado c = servicio.enviarCodigo();
            buzon.setText("<html><b>Bandeja simulada · " + c.destinatario + "</b><br>" + c.cuerpo + "</html>");
            codigo.setText("");
            actualizarEstado();
            return true;
        } catch (ExcepcionNegocio ex) {
            // @trace CU-ACC-006/FE-2: DA-ACC-006 14 → 21 «Aceptar» → 15 «Cerrar ventana (correo no verificado)».
            Mensajes.advertencia(this, "Límite de envíos alcanzado", ex.getMessage());
            dispose();
            return false;
        } catch (ExcepcionRed ex) {
            Mensajes.errorRed(this, ex.getMessage());
            dispose();
            return false;
        }
    }

    private void actualizarEstado() {
        estado.setText("Intentos restantes: " + servicio.getIntentosRestantes() + "   ·   Envíos realizados: "
                + servicio.getEnviosRealizados() + " de " + ServicioVerificacionCorreo.MAX_ENVIOS);
    }

    private void verificar() {
        try {
            if (servicio.validar(codigo.valor())) {
                verificado = true;
                dispose();
                return;
            }
            codigo.marcarError(true);
            actualizarEstado();
            if (servicio.getIntentosRestantes() <= 0) {
                Mensajes.error(this, "Código inválido", "Se agotaron los intentos. El correo no fue verificado.");
                dispose();
            } else {
                Mensajes.error(this, "Código inválido", "El código ingresado no es correcto.");
            }
        } catch (ExcepcionNegocio ex) {
            Mensajes.error(this, "Código inválido", ex.getMessage());
            dispose();
        }
    }
}
