package edu.udistrital.ChibchaWeb.presentation.vistas.acceso;

import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.AlmacenDatos;
import edu.udistrital.ChibchaWeb.presentation.componentes.Boton;
import edu.udistrital.ChibchaWeb.presentation.componentes.PanelTarjeta;
import edu.udistrital.ChibchaWeb.presentation.principal.PanelAcceso;
import edu.udistrital.ChibchaWeb.presentation.tema.Tema;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.GridLayout;

/** ACC-001 Cargar Interfaz: opciones de acceso Iniciar Sesión, Crear Perfil y Recuperar Contraseña. */
public class InicioAccesoPanel extends MarcoAcceso {
    public InicioAccesoPanel(PanelAcceso acceso) {
        super("ACC-001 · BIENVENIDO", "Acceso a ChibchaWeb",
                "Ingrese con su cuenta, cree un perfil de cliente nuevo o recupere su contraseña.", 460);
        JPanel cuerpo = new JPanel();
        cuerpo.setOpaque(false);
        cuerpo.setLayout(new BoxLayout(cuerpo, BoxLayout.Y_AXIS));
        Boton ingresar = new Boton("Iniciar sesión", Boton.Variante.PRIMARIO, e -> acceso.mostrar(PanelAcceso.LOGIN));
        Boton crear = new Boton("Crear perfil de cliente", Boton.Variante.SECUNDARIO, e -> acceso.mostrar(PanelAcceso.REGISTRO));
        Boton recuperar = new Boton("¿Olvidó su contraseña? Recuperarla", Boton.Variante.FANTASMA,
                e -> acceso.mostrar(PanelAcceso.RECUPERAR));
        for (Boton b : new Boton[]{ingresar, crear, recuperar}) {
            b.setAlignmentX(Component.LEFT_ALIGNMENT);
            b.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));
            cuerpo.add(b);
            cuerpo.add(Box.createVerticalStrut(10));
        }
        cuerpo.add(Box.createVerticalStrut(8));
        cuerpo.add(tarjetaDemo());
        setCuerpo(cuerpo);
    }

    private JPanel tarjetaDemo() {
        PanelTarjeta demo = new PanelTarjeta(new BorderLayout(0, 8)).conColores(Tema.ACENTO_SUAVE, new java.awt.Color(0xF1D9A7));
        demo.conRelleno(14, 16);
        demo.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel t = new JLabel("Cuentas de demostración · contraseña " + AlmacenDatos.CLAVE_DEMO);
        t.setFont(Tema.fuente(java.awt.Font.BOLD, 12));
        t.setForeground(new java.awt.Color(0x8A5A0B));
        demo.add(t, BorderLayout.NORTH);
        JPanel grid = new JPanel(new GridLayout(0, 2, 10, 3));
        grid.setOpaque(false);
        String[][] cuentas = {{"admin", "Administrador"}, {"cliente", "Cliente"}, {"distribuidor", "Distribuidor"},
                {"empleado", "Empleado (pagos)"}, {"rrhh", "Personal RR.HH."}, {"soporte", "Soporte técnico"}};
        for (String[] c : cuentas) {
            JLabel l = new JLabel("<html><b>" + c[0] + "</b> · " + c[1] + "</html>");
            l.setFont(Tema.pequena());
            l.setForeground(Tema.TEXTO);
            grid.add(l);
        }
        demo.add(grid, BorderLayout.CENTER);
        return demo;
    }
}
