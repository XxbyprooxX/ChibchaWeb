package edu.udistrital.ChibchaWeb.presentation.herramientas;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.ChequeComision;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.AlmacenDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ServicioAutenticacion;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ServicioComisiones;
import edu.udistrital.ChibchaWeb.presentation.componentes.Boton;
import edu.udistrital.ChibchaWeb.presentation.componentes.CampoTexto;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Navegador;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Rutas;
import edu.udistrital.ChibchaWeb.presentation.principal.PanelAcceso;
import edu.udistrital.ChibchaWeb.presentation.principal.VentanaPrincipal;
import edu.udistrital.ChibchaWeb.presentation.tema.Tema;
import edu.udistrital.ChibchaWeb.presentation.vistas.acceso.VerificacionCorreoDialog;
import edu.udistrital.ChibchaWeb.presentation.vistas.consultas.DetallePersonaDialog;
import edu.udistrital.ChibchaWeb.presentation.vistas.distribuidores.ChequeDialog;
import edu.udistrital.ChibchaWeb.presentation.vistas.dominios.XmlSolicitudDialog;

import javax.imageio.ImageIO;
import javax.swing.JDialog;
import javax.swing.JTable;
import javax.swing.SwingUtilities;
import java.awt.Component;
import java.awt.Container;
import java.awt.Rectangle;
import java.awt.Robot;
import java.awt.Window;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/**
 * Recorre la aplicación con cada rol y guarda una captura PNG de cada vista y diálogo.
 * Requiere un servidor gráfico (en Linux sin pantalla: xvfb-run). Uso: ver herramientas/verificar.sh.
 */
public class CapturasPantallas {
    private static VentanaPrincipal v;
    private static Robot robot;
    private static String dir;
    private static int n;

    private static void edt(Runnable r) throws Exception {
        SwingUtilities.invokeAndWait(r);
    }

    private static void later(Runnable r) {
        SwingUtilities.invokeLater(r);
    }

    private static void esperar(int ms) throws Exception {
        Thread.sleep(ms);
        edt(() -> { });
    }

    private static void shot(String nombre) throws Exception {
        esperar(450);
        guardar(new Rectangle(0, 0, 1366, 860), nombre);
    }

    private static void shotVentana(String nombre) throws Exception {
        esperar(1200);
        Window w = null;
        for (Window x : Window.getWindows()) {
            if (x.isShowing() && x instanceof JDialog) w = x;
        }
        Rectangle r = w == null ? new Rectangle(0, 0, 1366, 860) : w.getBounds();
        r.grow(4, 4);
        guardar(r, nombre);
    }

    private static void guardar(Rectangle r, String nombre) throws Exception {
        ImageIO.write(robot.createScreenCapture(r), "png", new File(dir, String.format("%02d_%s.png", ++n, nombre)));
    }

    private static void cerrarDialogos() throws Exception {
        edt(() -> {
            for (Window x : Window.getWindows()) {
                if (x instanceof JDialog && x.isShowing()) x.dispose();
            }
        });
        esperar(200);
    }

    private static <T extends Component> List<T> buscar(Container c, Class<T> tipo) {
        List<T> out = new ArrayList<>();
        for (Component x : c.getComponents()) {
            if (tipo.isInstance(x) && x.isShowing()) out.add(tipo.cast(x));
            if (x instanceof Container cc) out.addAll(buscar(cc, tipo));
        }
        return out;
    }

    private static void click(Container c, String texto) throws Exception {
        edt(() -> pulsar(c, texto));
    }

    private static void clickLater(Container c, String texto) {
        later(() -> pulsar(c, texto));
    }

    private static void pulsar(Container c, String texto) {
        for (Boton b : buscar(c, Boton.class)) {
            if (b.getText().equals(texto) && b.isEnabled()) {
                b.doClick();
                return;
            }
        }
    }

    private static void seleccionarFila(Container c, int fila) throws Exception {
        edt(() -> {
            List<JTable> t = buscar(c, JTable.class);
            if (!t.isEmpty() && t.get(0).getRowCount() > fila) t.get(0).setRowSelectionInterval(fila, fila);
        });
    }

    private static Navegador nav() {
        return v.getPanelAplicacion().getNavegador();
    }

    private static Container actual() {
        return nav().getActual();
    }

    private static void login(String usuario) throws Exception {
        edt(() -> {
            try {
                new ServicioAutenticacion().iniciarSesion(usuario, AlmacenDatos.CLAVE_DEMO.toCharArray());
            } catch (Exception e) {
                throw new IllegalStateException(e);
            }
            v.alIniciarSesion();
        });
    }

    private static void logout() throws Exception {
        edt(() -> v.alCerrarSesion());
    }

    private static void ir(String ruta) throws Exception {
        edt(() -> nav().ir(ruta));
    }

    public static void main(String[] args) throws Exception {
        dir = args.length > 0 ? args[0] : "docs/capturas";
        new File(dir).mkdirs();
        robot = new Robot();
        edt(() -> {
            Tema.instalar();
            v = new VentanaPrincipal(new edu.udistrital.ChibchaWeb.presentation.simulado.ServiciosSimulados());
            v.setBounds(0, 0, 1366, 860);
            v.setVisible(true);
        });

        // ---------------- Acceso
        shot("acc001_inicio");
        edt(() -> v.getPanelAcceso().mostrar(PanelAcceso.LOGIN));
        shot("acc002_login");
        edt(() -> v.getPanelAcceso().mostrar(PanelAcceso.REGISTRO));
        shot("acc004_registro");
        edt(() -> v.getPanelAcceso().mostrar(PanelAcceso.RECUPERAR));
        shot("acc003_recuperar_paso1");
        edt(() -> {
            for (CampoTexto c : buscar(v.getPanelAcceso(), CampoTexto.class)) c.setText("cliente");
        });
        click(v.getPanelAcceso(), "Enviar");
        shot("acc003_recuperar_paso2");
        click(v.getPanelAcceso(), "Abrir enlace de recuperación");
        shot("acc003_recuperar_paso3");
        later(() -> VerificacionCorreoDialog.verificar(v.getContentPane(), "nuevo@correo.co",
                v.servicios().verificacionCorreo("nuevo@correo.co")));
        shotVentana("acc006_verificacion");
        cerrarDialogos();
        edt(() -> v.getPanelAcceso().mostrar(PanelAcceso.REGISTRO));
        clickLater(v.getPanelAcceso(), "Confirmar");
        shotVentana("acc005_error_validacion");
        cerrarDialogos();

        // ---------------- Administrador
        login("admin");
        shot("admin_inicio");
        String[] rutasAdmin = {Rutas.CLIENTES, Rutas.CLI_SOLICITUDES, Rutas.EMPLEADOS, Rutas.EMP_CREAR, Rutas.EMP_MODIFICAR,
                Rutas.EMP_ELIMINAR, Rutas.DISTRIBUIDORES, Rutas.DIST_CREAR, Rutas.DIST_MODIFICAR, Rutas.DIST_ELIMINAR,
                Rutas.DIST_CHEQUES, Rutas.CONSULTAS, Rutas.CONS_CLIENTES, Rutas.CONS_DISTRIBUIDORES, Rutas.CONS_EMPLEADOS,
                Rutas.MIGRACION, Rutas.MIG_MIGRAR, Rutas.MIG_VERIFICAR};
        for (String r : rutasAdmin) {
            ir(r);
            shot("admin_" + r.replace('/', '_'));
            switch (r) {
                case Rutas.CLI_SOLICITUDES -> {
                    seleccionarFila(actual(), 0);
                    shot("admin_cli003_detalle");
                }
                case Rutas.EMP_MODIFICAR -> {
                    seleccionarFila(actual(), 1);
                    click(actual(), "Seleccionar");
                    shot("admin_emp003_info");
                    click(actual(), "Modificar");
                    shot("admin_emp003_formulario");
                }
                case Rutas.EMP_ELIMINAR -> {
                    seleccionarFila(actual(), 1);
                    click(actual(), "Seleccionar");
                    shot("admin_emp004_info");
                }
                case Rutas.DIST_CHEQUES -> {
                    seleccionarFila(actual(), 0);
                    click(actual(), "Seleccionar");
                    shot("admin_dist005_info");
                }
                case Rutas.CONS_CLIENTES, Rutas.CONS_DISTRIBUIDORES, Rutas.CONS_EMPLEADOS -> {
                    click(actual(), "Buscar");
                    seleccionarFila(actual(), 0);
                    shot("admin_" + r.replace('/', '_') + "_resultados");
                }
                case Rutas.MIG_MIGRAR -> {
                    click(actual(), "Iniciar migración");
                    Thread.sleep(1500);
                    shot("admin_mig002_en_curso");
                    Thread.sleep(5000);
                    shotVentana("admin_mig002_fin");
                    cerrarDialogos();
                }
                default -> { }
            }
        }
        ir(Rutas.MIG_VERIFICAR);
        shot("admin_mig003_con_lote");
        ir(Rutas.EMP_CREAR);
        clickLater(actual(), "Enviar");
        shotVentana("admin_emp002_reintentar_salir");
        cerrarDialogos();
        later(() -> new DetallePersonaDialog(v, AlmacenDatos.get().clientes.get(0)).setVisible(true));
        shotVentana("cons_detalle_cliente");
        cerrarDialogos();
        later(() -> new DetallePersonaDialog(v, AlmacenDatos.get().distribuidores.get(0)).setVisible(true));
        shotVentana("cons_detalle_distribuidor");
        cerrarDialogos();
        later(() -> {
            try {
                ServicioComisiones sc = new ServicioComisiones();
                ChequeComision ch = sc.generarCheque(sc.calcular(AlmacenDatos.get().distribuidores.get(0)));
                new ChequeDialog(v, ch).setVisible(true);
            } catch (Exception e) {
                throw new IllegalStateException(e);
            }
        });
        shotVentana("dist005_cheque");
        cerrarDialogos();
        logout();

        // ---------------- Cliente
        login("cliente");
        shot("cliente_inicio");
        for (String r : new String[]{Rutas.CLIENTES, Rutas.CLI_MODIFICAR, Rutas.CLI_ORDENAR_ELIMINACION, Rutas.DOMINIOS,
                Rutas.DOM_REGISTRO, Rutas.DOM_TRANSFERIR, Rutas.DOM_SOLICITUDES, Rutas.SOPORTE, Rutas.TCK_GENERAR,
                Rutas.TCK_MIS_TICKETS, Rutas.CONSULTAS, Rutas.CONS_CLIENTES}) {
            ir(r);
            shot("cliente_" + r.replace('/', '_'));
            if (r.equals(Rutas.TCK_MIS_TICKETS)) {
                seleccionarFila(actual(), 0);
                shot("cliente_mis_tickets_detalle");
            }
            if (r.equals(Rutas.CONS_CLIENTES)) {
                seleccionarFila(actual(), 0);
                shot("cliente_cons_propio");
            }
        }
        later(() -> new XmlSolicitudDialog(v, AlmacenDatos.get().solicitudesDominio.get(0)).setVisible(true));
        shotVentana("dom002_xml");
        cerrarDialogos();
        logout();

        // ---------------- Soporte técnico
        login("soporte");
        shot("soporte_inicio");
        ir(Rutas.SOPORTE);
        shot("soporte_menu");
        ir(Rutas.TCK_CONSULTAR);
        shot("soporte_tck003");
        seleccionarFila(actual(), 0);
        shot("soporte_tck003_detalle");
        clickLater(actual(), "Escalar Ticket");
        shotVentana("soporte_tck004_escalar");
        cerrarDialogos();
        clickLater(actual(), "Resolver Ticket");
        shotVentana("soporte_tck005_resolver");
        cerrarDialogos();
        logout();

        // ---------------- Empleado (pagos)
        login("empleado");
        shot("empleado_inicio");
        ir(Rutas.PAGOS);
        shot("empleado_pag001");
        ir(Rutas.PAG_CARGAR);
        seleccionarFila(actual(), 0);
        click(actual(), "Seleccionar");
        shot("empleado_pag002_info");
        clickLater(actual(), "Cargar pago");
        shotVentana("empleado_pag002_formulario_cobro");
        cerrarDialogos();
        ir(Rutas.PAG_HISTORIAL);
        shot("empleado_historial_cobros");
        logout();

        // ---------------- Distribuidor y RR.HH.
        login("distribuidor");
        shot("distribuidor_inicio");
        ir(Rutas.CONSULTAS);
        shot("distribuidor_consultas");
        logout();
        login("rrhh");
        shot("rrhh_inicio");
        logout();
        System.out.println("Capturas generadas: " + n);
        System.exit(0);
    }
}
