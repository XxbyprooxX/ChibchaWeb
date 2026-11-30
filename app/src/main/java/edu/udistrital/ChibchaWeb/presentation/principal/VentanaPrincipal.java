package edu.udistrital.ChibchaWeb.presentation.principal;

import edu.udistrital.ChibchaWeb.presentation.puertos.ServiciosPresentacion;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.Sesion;
import edu.udistrital.ChibchaWeb.presentation.tema.Tema;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.WindowConstants;
import java.awt.CardLayout;
import java.awt.Dimension;

/**
 * Ventana única de la aplicación. Un CardLayout raíz alterna entre el área de acceso
 * (ACC-001..ACC-006) y el área de trabajo autenticada (módulos según el rol).
 */
public class VentanaPrincipal extends JFrame {
    public static final String TARJETA_ACCESO = "acceso";
    public static final String TARJETA_APLICACION = "aplicacion";

    private final CardLayout raiz = new CardLayout();
    private final JPanel contenedor = new JPanel(raiz);
    private final ServiciosPresentacion servicios;
    private final PanelAcceso panelAcceso;
    private PanelAplicacion panelAplicacion;

    public VentanaPrincipal(ServiciosPresentacion servicios) {
        super("ChibchaWeb · Sistema de Gestión de Hosting");
        this.servicios = servicios;
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1180, 760));
        setSize(1366, 860);
        setLocationRelativeTo(null);
        contenedor.setBackground(Tema.FONDO);
        panelAcceso = new PanelAcceso(this);
        contenedor.add(panelAcceso, TARJETA_ACCESO);
        setContentPane(contenedor);
        mostrarAcceso();
    }

    /** Puertos que reciben las pantallas; los crea el composition root (ADR-003). */
    public ServiciosPresentacion servicios() {
        return servicios;
    }

    /** ACC-001: carga la interfaz de arranque; si hay sesión activa abre directamente la ventana principal. */
    public final void mostrarAcceso() {
        if (Sesion.activa()) {
            alIniciarSesion();
            return;
        }
        panelAcceso.mostrar(PanelAcceso.INICIO);
        raiz.show(contenedor, TARJETA_ACCESO);
    }

    /** ACC-002 / RF-31: muestra la ventana principal con los módulos habilitados según el rol. */
    public void alIniciarSesion() {
        if (panelAplicacion != null) {
            contenedor.remove(panelAplicacion);
        }
        panelAplicacion = new PanelAplicacion(this);
        contenedor.add(panelAplicacion, TARJETA_APLICACION);
        raiz.show(contenedor, TARJETA_APLICACION);
        contenedor.revalidate();
        setTitle("ChibchaWeb · " + Sesion.persona().getNombreCompleto() + " (" + Sesion.rol().getEtiqueta() + ")");
    }

    public void alCerrarSesion() {
        Sesion.cerrar();
        if (panelAplicacion != null) {
            contenedor.remove(panelAplicacion);
            panelAplicacion = null;
        }
        setTitle("ChibchaWeb · Sistema de Gestión de Hosting");
        panelAcceso.reiniciar();
        mostrarAcceso();
    }

    public PanelAplicacion getPanelAplicacion() {
        return panelAplicacion;
    }

    public PanelAcceso getPanelAcceso() {
        return panelAcceso;
    }
}
