package edu.udistrital.ChibchaWeb.presentation.vistas.acceso;

import edu.udistrital.ChibchaWeb.presentation.puertos.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionRed;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ServicioAutenticacion;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ValidadorDatos;
import edu.udistrital.ChibchaWeb.presentation.componentes.Boton;
import edu.udistrital.ChibchaWeb.presentation.componentes.CampoClave;
import edu.udistrital.ChibchaWeb.presentation.componentes.CampoTexto;
import edu.udistrital.ChibchaWeb.presentation.componentes.Componentes;
import edu.udistrital.ChibchaWeb.presentation.componentes.FormularioBuilder;
import edu.udistrital.ChibchaWeb.presentation.componentes.Mensajes;
import edu.udistrital.ChibchaWeb.presentation.componentes.PanelTarjeta;
import edu.udistrital.ChibchaWeb.presentation.principal.PanelAcceso;
import edu.udistrital.ChibchaWeb.presentation.tema.Tema;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;

/**
 * ACC-003 Recuperar Contraseña en tres pasos: formulario de recuperación (Enviar/Cancelar),
 * enlace recibido en el correo y formulario de nueva contraseña (Guardar/Cancelar).
 */
public class RecuperarContrasenaPanel extends MarcoAcceso {
    private static final String PASO_SOLICITAR = "solicitar";
    private static final String PASO_ENLACE = "enlace";
    private static final String PASO_NUEVA = "nueva";

    private final PanelAcceso acceso;
    private final PuertoRecuperarContrasena servicio;
    private final CardLayout pasos = new CardLayout();
    private final JPanel contenedor = new JPanel(pasos);
    private final JLabel[] indicadores = new JLabel[3];
    private final CampoTexto cuenta = new CampoTexto("Correo o usuario registrado");
    private final JLabel correoEnlace = new JLabel();
    private final CampoClave nueva = new CampoClave("Nueva contraseña");
    private final CampoClave confirmar = new CampoClave("Confirmar nueva contraseña");
    private String token;

    public RecuperarContrasenaPanel(PanelAcceso acceso) {
        super("ACC-003 · RECUPERAR CONTRASEÑA", "Recupere el acceso a su cuenta",
                "Le enviaremos un enlace al correo registrado para definir una nueva contraseña.", 480);
        this.servicio = acceso.servicios().recuperarContrasena();
        this.acceso = acceso;
        contenedor.setOpaque(false);
        contenedor.add(pasoSolicitar(), PASO_SOLICITAR);
        contenedor.add(pasoEnlace(), PASO_ENLACE);
        contenedor.add(pasoNueva(), PASO_NUEVA);
        JPanel cuerpo = new JPanel(new BorderLayout(0, 16));
        cuerpo.setOpaque(false);
        cuerpo.add(barraPasos(), BorderLayout.NORTH);
        cuerpo.add(contenedor, BorderLayout.CENTER);
        setCuerpo(cuerpo);
    }

    private JPanel barraPasos() {
        JPanel p = new JPanel(new GridLayout(1, 3, 8, 0));
        p.setOpaque(false);
        String[] nombres = {"1. Cuenta", "2. Enlace", "3. Nueva contraseña"};
        for (int i = 0; i < 3; i++) {
            indicadores[i] = new JLabel(nombres[i]);
            indicadores[i].setFont(Tema.fuente(java.awt.Font.BOLD, 12));
            indicadores[i].setBorder(BorderFactory.createMatteBorder(0, 0, 3, 0, Tema.BORDE));
            p.add(indicadores[i]);
        }
        return p;
    }

    private void irPaso(String paso, int indice) {
        for (int i = 0; i < 3; i++) {
            boolean activo = i <= indice;
            indicadores[i].setForeground(activo ? Tema.PRIMARIO : Tema.TEXTO_SUAVE);
            indicadores[i].setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(0, 0, 3, 0, activo ? Tema.PRIMARIO : Tema.BORDE),
                    BorderFactory.createEmptyBorder(0, 0, 6, 0)));
        }
        pasos.show(contenedor, paso);
    }

    private JPanel pasoSolicitar() {
        JPanel p = new JPanel(new BorderLayout(0, 12));
        p.setOpaque(false);
        FormularioBuilder f = new FormularioBuilder(1);
        f.obligatorio("Correo o usuario registrado", cuenta);
        p.add(f.construir(), BorderLayout.CENTER);
        p.add(Componentes.filaBotones(FlowLayout.RIGHT,
                new Boton("Cancelar", Boton.Variante.SECUNDARIO, e -> acceso.mostrar(PanelAcceso.INICIO)),
                new Boton("Enviar", Boton.Variante.PRIMARIO, e -> enviar())), BorderLayout.SOUTH);
        cuenta.addActionListener(e -> enviar());
        return p;
    }

    private JPanel pasoEnlace() {
        JPanel p = new JPanel(new BorderLayout(0, 14));
        p.setOpaque(false);
        PanelTarjeta correo = new PanelTarjeta(new BorderLayout(0, 6)).conColores(Tema.INFO_SUAVE, new java.awt.Color(0xC7D7F5));
        correo.conRelleno(14, 16);
        JLabel asunto = new JLabel("Bandeja simulada · Recuperación de contraseña ChibchaWeb");
        asunto.setFont(Tema.negrita());
        asunto.setForeground(Tema.INFO);
        correo.add(asunto, BorderLayout.NORTH);
        correoEnlace.setFont(Tema.pequena());
        correoEnlace.setForeground(Tema.TEXTO);
        correo.add(correoEnlace, BorderLayout.CENTER);
        p.add(correo, BorderLayout.CENTER);
        p.add(Componentes.filaBotones(FlowLayout.RIGHT,
                new Boton("Cancelar", Boton.Variante.SECUNDARIO, e -> acceso.mostrar(PanelAcceso.INICIO)),
                new Boton("Abrir enlace de recuperación", Boton.Variante.PRIMARIO, e -> {
                    nueva.setText("");
                    confirmar.setText("");
                    irPaso(PASO_NUEVA, 2);
                })), BorderLayout.SOUTH);
        return p;
    }

    private JPanel pasoNueva() {
        JPanel p = new JPanel(new BorderLayout(0, 12));
        p.setOpaque(false);
        FormularioBuilder f = new FormularioBuilder(1);
        f.obligatorio("Nueva contraseña", nueva);
        f.obligatorio("Confirmar nueva contraseña", confirmar);
        f.componente(Componentes.parrafo(ValidadorDatos.MENSAJE_CLAVE, 360));
        p.add(f.construir(), BorderLayout.CENTER);
        p.add(Componentes.filaBotones(FlowLayout.RIGHT,
                new Boton("Cancelar", Boton.Variante.SECUNDARIO, e -> acceso.mostrar(PanelAcceso.INICIO)),
                new Boton("Guardar", Boton.Variante.PRIMARIO, e -> guardar())), BorderLayout.SOUTH);
        return p;
    }

    public void alMostrar() {
        cuenta.setText("");
        token = null;
        irPaso(PASO_SOLICITAR, 0);
    }

    private void enviar() {
        if (cuenta.valor().isEmpty()) {
            cuenta.marcarError(true);
            Mensajes.error(this, "Datos incompletos", "Ingrese el correo o usuario registrado.");
            return;
        }
        try {
            token = servicio.solicitarRecuperacion(cuenta.valor());
            correoEnlace.setText("<html><div style='width:270px'>Para: " + servicio.correoDeToken(token)
                    + "<br><br>Hola, recibimos una solicitud para restablecer su contraseña. Abra el siguiente enlace:"
                    + "<br><u style='color:#175CD3'>https://chibchaweb.co/recuperar?token=" + token + "</u></div></html>");
            irPaso(PASO_ENLACE, 1);
        } catch (ExcepcionNegocio ex) {
            Mensajes.error(this, "Cuenta no encontrada", ex.getMessage());
        } catch (ExcepcionBaseDatos ex) {
            Mensajes.errorBaseDatos(this, ex.getMessage());
        } catch (ExcepcionRed ex) {
            Mensajes.errorRed(this, ex.getMessage());
        }
    }

    private void guardar() {
        try {
            servicio.cambiarContrasena(token, nueva.getPassword(), confirmar.getPassword());
            Mensajes.exito(this, "Cambio exitoso", "Su contraseña fue actualizada. Ya puede iniciar sesión.");
            acceso.mostrar(PanelAcceso.INICIO);
        } catch (ExcepcionNegocio ex) {
            nueva.marcarError(true);
            confirmar.marcarError(true);
            Mensajes.error(this, "Error en los datos", ex.getMessage());
        } catch (ExcepcionBaseDatos ex) {
            Mensajes.errorBaseDatos(this, ex.getMessage());
        }
    }
}
