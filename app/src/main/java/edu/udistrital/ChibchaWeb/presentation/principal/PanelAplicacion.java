package edu.udistrital.ChibchaWeb.presentation.principal;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Modulo;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Rol;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.Sesion;
import edu.udistrital.ChibchaWeb.presentation.componentes.Mensajes;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Navegador;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Rutas;
import edu.udistrital.ChibchaWeb.presentation.tema.Tema;
import edu.udistrital.ChibchaWeb.presentation.vistas.clientes.GestionClientePanel;
import edu.udistrital.ChibchaWeb.presentation.vistas.clientes.ModificarPerfilClientePanel;
import edu.udistrital.ChibchaWeb.presentation.vistas.clientes.OrdenarEliminacionPanel;
import edu.udistrital.ChibchaWeb.presentation.vistas.clientes.SolicitudesEliminacionPanel;
import edu.udistrital.ChibchaWeb.presentation.vistas.consultas.ConsultarClientePanel;
import edu.udistrital.ChibchaWeb.presentation.vistas.consultas.ConsultarDistribuidorPanel;
import edu.udistrital.ChibchaWeb.presentation.vistas.consultas.ConsultarEmpleadoPanel;
import edu.udistrital.ChibchaWeb.presentation.vistas.consultas.GestionConsultasPanel;
import edu.udistrital.ChibchaWeb.presentation.vistas.distribuidores.CrearDistribuidorPanel;
import edu.udistrital.ChibchaWeb.presentation.vistas.distribuidores.EliminarDistribuidorPanel;
import edu.udistrital.ChibchaWeb.presentation.vistas.distribuidores.GenerarChequePanel;
import edu.udistrital.ChibchaWeb.presentation.vistas.distribuidores.GestionDistribuidoresPanel;
import edu.udistrital.ChibchaWeb.presentation.vistas.distribuidores.ModificarDistribuidorPanel;
import edu.udistrital.ChibchaWeb.presentation.vistas.dominios.GestionDominiosPanel;
import edu.udistrital.ChibchaWeb.presentation.vistas.dominios.SolicitarRegistroDominioPanel;
import edu.udistrital.ChibchaWeb.presentation.vistas.dominios.SolicitudesDominioPanel;
import edu.udistrital.ChibchaWeb.presentation.vistas.dominios.TransferirDominioPanel;
import edu.udistrital.ChibchaWeb.presentation.vistas.empleados.CrearEmpleadoPanel;
import edu.udistrital.ChibchaWeb.presentation.vistas.empleados.EliminarEmpleadoPanel;
import edu.udistrital.ChibchaWeb.presentation.vistas.empleados.GestionEmpleadosPanel;
import edu.udistrital.ChibchaWeb.presentation.vistas.empleados.ModificarEmpleadoPanel;
import edu.udistrital.ChibchaWeb.presentation.vistas.migracion.GestionMigracionPanel;
import edu.udistrital.ChibchaWeb.presentation.vistas.migracion.MigrarDatosPanel;
import edu.udistrital.ChibchaWeb.presentation.vistas.migracion.VerificarDatosPanel;
import edu.udistrital.ChibchaWeb.presentation.vistas.pagos.CargarPagoPanel;
import edu.udistrital.ChibchaWeb.presentation.vistas.pagos.GestionPagosPanel;
import edu.udistrital.ChibchaWeb.presentation.vistas.pagos.HistorialCobrosPanel;
import edu.udistrital.ChibchaWeb.presentation.vistas.soporte.ConsultarTicketsPanel;
import edu.udistrital.ChibchaWeb.presentation.vistas.soporte.GenerarTicketPanel;
import edu.udistrital.ChibchaWeb.presentation.vistas.soporte.GestionSoportePanel;
import edu.udistrital.ChibchaWeb.presentation.vistas.soporte.MisTicketsPanel;

import javax.swing.JPanel;
import java.awt.BorderLayout;

/**
 * Área de trabajo autenticada: barra lateral + barra superior + Navegador (CardLayout) con
 * todas las vistas a las que el rol actual tiene acceso.
 */
public class PanelAplicacion extends JPanel {
    private final Navegador nav;
    private final VentanaPrincipal ventana;

    public PanelAplicacion(VentanaPrincipal ventana) {
        super(new BorderLayout());
        this.nav = new Navegador(ventana.servicios());
        this.ventana = ventana;
        setBackground(Tema.FONDO);
        registrarVistas();
        add(new BarraLateral(nav, this::cerrarSesion), BorderLayout.WEST);
        JPanel centro = new JPanel(new BorderLayout());
        centro.setBackground(Tema.FONDO);
        centro.add(new BarraSuperior(nav), BorderLayout.NORTH);
        centro.add(nav.getContenedor(), BorderLayout.CENTER);
        add(centro, BorderLayout.CENTER);
        nav.ir(Rutas.INICIO);
    }

    private boolean permite(Modulo m) {
        return m.permite(Sesion.rol());
    }

    private void registrarVistas() {
        Rol rol = Sesion.rol();
        nav.registrar(Rutas.INICIO, new PanelInicio(nav));

        if (permite(Modulo.CLIENTES)) {
            nav.registrar(Rutas.CLIENTES, new GestionClientePanel(nav));
            if (rol == Rol.CLIENTE) {
                nav.registrar(Rutas.CLI_MODIFICAR, new ModificarPerfilClientePanel(nav));
                nav.registrar(Rutas.CLI_ORDENAR_ELIMINACION, new OrdenarEliminacionPanel(nav));
            }
            if (rol == Rol.ADMINISTRADOR) {
                nav.registrar(Rutas.CLI_SOLICITUDES, new SolicitudesEliminacionPanel(nav));
            }
        }
        if (permite(Modulo.EMPLEADOS)) {
            nav.registrar(Rutas.EMPLEADOS, new GestionEmpleadosPanel(nav));
            nav.registrar(Rutas.EMP_CREAR, new CrearEmpleadoPanel(nav));
            nav.registrar(Rutas.EMP_MODIFICAR, new ModificarEmpleadoPanel(nav));
            nav.registrar(Rutas.EMP_ELIMINAR, new EliminarEmpleadoPanel(nav));
        }
        if (permite(Modulo.DISTRIBUIDORES)) {
            nav.registrar(Rutas.DISTRIBUIDORES, new GestionDistribuidoresPanel(nav));
            nav.registrar(Rutas.DIST_CREAR, new CrearDistribuidorPanel(nav));
            nav.registrar(Rutas.DIST_MODIFICAR, new ModificarDistribuidorPanel(nav));
            nav.registrar(Rutas.DIST_ELIMINAR, new EliminarDistribuidorPanel(nav));
            nav.registrar(Rutas.DIST_CHEQUES, new GenerarChequePanel(nav));
        }
        if (permite(Modulo.CONSULTAS)) {
            nav.registrar(Rutas.CONSULTAS, new GestionConsultasPanel(nav));
            nav.registrar(Rutas.CONS_CLIENTES, new ConsultarClientePanel(nav));
            nav.registrar(Rutas.CONS_DISTRIBUIDORES, new ConsultarDistribuidorPanel(nav));
            nav.registrar(Rutas.CONS_EMPLEADOS, new ConsultarEmpleadoPanel(nav));
        }
        if (permite(Modulo.PAGOS)) {
            nav.registrar(Rutas.PAGOS, new GestionPagosPanel(nav));
            nav.registrar(Rutas.PAG_CARGAR, new CargarPagoPanel(nav));
            nav.registrar(Rutas.PAG_HISTORIAL, new HistorialCobrosPanel(nav));
        }
        if (permite(Modulo.DOMINIOS)) {
            nav.registrar(Rutas.DOMINIOS, new GestionDominiosPanel(nav));
            nav.registrar(Rutas.DOM_REGISTRO, new SolicitarRegistroDominioPanel(nav));
            nav.registrar(Rutas.DOM_TRANSFERIR, new TransferirDominioPanel(nav));
            nav.registrar(Rutas.DOM_SOLICITUDES, new SolicitudesDominioPanel(nav));
        }
        if (permite(Modulo.SOPORTE)) {
            nav.registrar(Rutas.SOPORTE, new GestionSoportePanel(nav));
            if (rol == Rol.CLIENTE) {
                nav.registrar(Rutas.TCK_GENERAR, new GenerarTicketPanel(nav));
                nav.registrar(Rutas.TCK_MIS_TICKETS, new MisTicketsPanel(nav));
            } else {
                nav.registrar(Rutas.TCK_CONSULTAR, new ConsultarTicketsPanel(nav));
            }
        }
        if (permite(Modulo.MIGRACION)) {
            nav.registrar(Rutas.MIGRACION, new GestionMigracionPanel(nav));
            nav.registrar(Rutas.MIG_MIGRAR, new MigrarDatosPanel(nav));
            nav.registrar(Rutas.MIG_VERIFICAR, new VerificarDatosPanel(nav));
        }
    }

    private void cerrarSesion() {
        if (Mensajes.confirmar(this, "Cerrar sesión", "¿Desea cerrar la sesión actual?", "Cerrar sesión", "Cancelar")) {
            ventana.alCerrarSesion();
        }
    }

    public Navegador getNavegador() {
        return nav;
    }
}
