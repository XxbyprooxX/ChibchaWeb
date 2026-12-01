package edu.udistrital.ChibchaWeb.vista.principal;

import edu.udistrital.ChibchaWeb.controlador.puertos.ServiciosPresentacion;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.vista.componentes.Mensajes;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.Sesion;
import edu.udistrital.ChibchaWeb.vista.tema.Tema;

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

    /**
     * ACC-001 «Cargar Datos Iniciales De Empresa»: se pide después de cargar la interfaz de arranque y antes de mostrar
     * las opciones de acceso. Si falla, muestra el mensaje y devuelve {@code false} (decisión S2 = a).
     *
     * @trace CU-ACC-001 DA-ACC-001
     */
    public boolean cargarInterfaz() {
        try {
            servicios.cargarInterfaz().cargarInterfaz();
            return true;
        } catch (ExcepcionBaseDatos e) {
            // @trace CU-ACC-001/FE-2
            Mensajes.errorBaseDatos(this, e.getMessage());
        } catch (ExcepcionNegocio e) {
            // @trace CU-ACC-001/FE-1
            Mensajes.error(this, "Datos iniciales incompletos", e.getMessage());
        } catch (RuntimeException e) {
            // Un defecto inesperado al cargar tampoco puede dejar la app abierta sin ventana.
            Mensajes.error(this, "Error al cargar la interfaz", String.valueOf(e.getMessage()));
        }
        return false;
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
