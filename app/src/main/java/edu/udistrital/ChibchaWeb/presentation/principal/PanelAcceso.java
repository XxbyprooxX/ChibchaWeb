package edu.udistrital.ChibchaWeb.presentation.principal;

import edu.udistrital.ChibchaWeb.presentation.puertos.ServiciosPresentacion;
import edu.udistrital.ChibchaWeb.presentation.tema.Tema;
import edu.udistrital.ChibchaWeb.presentation.vistas.acceso.CrearPerfilPanel;
import edu.udistrital.ChibchaWeb.presentation.vistas.acceso.IniciarSesionPanel;
import edu.udistrital.ChibchaWeb.presentation.vistas.acceso.InicioAccesoPanel;
import edu.udistrital.ChibchaWeb.presentation.vistas.acceso.RecuperarContrasenaPanel;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

/** Contenedor de las pantallas previas a la autenticación con panel de marca a la izquierda. */
public class PanelAcceso extends JPanel {
    public static final String INICIO = "inicio";
    public static final String LOGIN = "login";
    public static final String REGISTRO = "registro";
    public static final String RECUPERAR = "recuperar";

    private final VentanaPrincipal ventana;
    private final CardLayout tarjetas = new CardLayout();
    private final JPanel contenido = new JPanel(tarjetas);
    private final IniciarSesionPanel login;
    private final CrearPerfilPanel registro;
    private final RecuperarContrasenaPanel recuperar;

    public PanelAcceso(VentanaPrincipal ventana) {
        super(new BorderLayout());
        this.ventana = ventana;
        setBackground(Tema.FONDO);
        add(new PanelMarca(), BorderLayout.WEST);
        contenido.setBackground(Tema.FONDO);
        login = new IniciarSesionPanel(this);
        registro = new CrearPerfilPanel(this);
        recuperar = new RecuperarContrasenaPanel(this);
        contenido.add(new InicioAccesoPanel(this), INICIO);
        contenido.add(login, LOGIN);
        contenido.add(registro, REGISTRO);
        contenido.add(recuperar, RECUPERAR);
        add(contenido, BorderLayout.CENTER);
    }

    public void mostrar(String tarjeta) {
        switch (tarjeta) {
            case LOGIN -> login.alMostrar();
            case REGISTRO -> registro.alMostrar();
            case RECUPERAR -> recuperar.alMostrar();
            default -> { }
        }
        tarjetas.show(contenido, tarjeta);
    }

    public void reiniciar() {
        login.alMostrar();
        registro.alMostrar();
        recuperar.alMostrar();
    }

    /** Puertos que usan las pantallas de acceso (ADR-003). */
    public ServiciosPresentacion servicios() {
        return ventana.servicios();
    }

    public VentanaPrincipal getVentana() {
        return ventana;
    }

    /** Panel decorativo con la identidad visual de ChibchaWeb. */
    private static final class PanelMarca extends JPanel {
        PanelMarca() {
            setPreferredSize(new Dimension(430, 10));
            setLayout(new BorderLayout());
            setBorder(BorderFactory.createEmptyBorder(48, 44, 40, 44));
            JPanel caja = new JPanel();
            caja.setOpaque(false);
            caja.setLayout(new BoxLayout(caja, BoxLayout.Y_AXIS));
            JLabel marca = new JLabel("ChibchaWeb");
            marca.setFont(Tema.fuente(Font.BOLD, 30));
            marca.setForeground(Color.WHITE);
            JLabel lema = new JLabel("<html><div style='width:250px'>Hosting colombiano para clientes, "
                    + "distribuidores y el equipo que los atiende.</div></html>");
            lema.setFont(Tema.fuente(Font.PLAIN, 15));
            lema.setForeground(new Color(0xC9D3E3));
            caja.add(marca);
            caja.add(Box.createVerticalStrut(10));
            caja.add(lema);
            caja.add(Box.createVerticalStrut(36));
            String[][] items = {
                    {"Perfiles y pagos", "Planes Plata, Oro y Platino con cobro a VISA, MASTERCARD o DINERS."},
                    {"Dominios", "Solicite el registro o la transferencia de su dominio en minutos."},
                    {"Soporte en 3 niveles", "Tickets enrutados según la complejidad de la novedad."},
                    {"Red de distribuidores", "Comisiones del 10 % (Básico) y 15 % (Premium)."}};
            for (String[] it : items) {
                JLabel t = new JLabel("●  " + it[0]);
                t.setFont(Tema.fuente(Font.BOLD, 14));
                t.setForeground(Tema.ACENTO);
                JLabel d = new JLabel("<html><div style='width:230px'>" + it[1] + "</div></html>");
                d.setFont(Tema.fuente(Font.PLAIN, 13));
                d.setForeground(new Color(0xAEB9CC));
                d.setBorder(BorderFactory.createEmptyBorder(3, 20, 0, 0));
                t.setAlignmentX(Component.LEFT_ALIGNMENT);
                d.setAlignmentX(Component.LEFT_ALIGNMENT);
                caja.add(t);
                caja.add(d);
                caja.add(Box.createVerticalStrut(18));
            }
            add(caja, BorderLayout.NORTH);
            JLabel pie = new JLabel("© 2026 ChibchaWeb S.A.S. · Bogotá, Colombia");
            pie.setFont(Tema.pequena());
            pie.setForeground(new Color(0x7F8BA0));
            add(pie, BorderLayout.SOUTH);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setPaint(new GradientPaint(0, 0, Tema.LATERAL, getWidth(), getHeight(), new Color(0x1B3A66)));
            g2.fillRect(0, 0, getWidth(), getHeight());
            g2.setStroke(new BasicStroke(1.4f));
            for (int i = 0; i < 7; i++) {
                g2.setColor(new Color(212, 149, 43, 26 + i * 6));
                int r = 140 + i * 46;
                g2.drawOval(getWidth() - r / 2 - 30, getHeight() - r / 2 - 10, r, r);
            }
            g2.dispose();
        }
    }
}
