package edu.udistrital.ChibchaWeb;

import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.CargarInterfaz;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.AtenderTicket;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ConsultarTickets;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.EscalarTicket;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.GenerarTicket;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ResolverTicket;
import edu.udistrital.ChibchaWeb.controlador.SoporteControlador;
import edu.udistrital.ChibchaWeb.modelo.persistencia.RepositorioTicketsJpa;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.CargarPago;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ListarPagadores;
import edu.udistrital.ChibchaWeb.controlador.CargarPagoControlador;
import edu.udistrital.ChibchaWeb.modelo.persistencia.RepositorioCargosJpa;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.SolicitarRegistroDominio;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ValidarSolicitudDominio;
import edu.udistrital.ChibchaWeb.controlador.SolicitarRegistroDominioControlador;
import edu.udistrital.ChibchaWeb.modelo.integracion.GeneradorXmlSolicitud;
import edu.udistrital.ChibchaWeb.modelo.integracion.RegistradorDominiosSimulado;
import edu.udistrital.ChibchaWeb.modelo.persistencia.RepositorioSolicitudesDominioJpa;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.CatalogosPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.CrearPerfilDistribuidor;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.IServicioConsultas;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ProxyAutorizacionConsultas;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ServicioConsultas;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.CrearPerfilEmpleado;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.EliminarPerfilDistribuidor;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ModificarPerfilDistribuidor;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.EliminarPerfilEmpleado;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ModificarPerfilEmpleado;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.EliminarPerfilCliente;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ListarSolicitudesEliminacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ModificarPerfilCliente;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.OrdenarEliminacionPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.CrearPerfilCliente;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.EnviarCodigoVerificacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.IniciarSesion;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.RestablecerCredencial;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.SolicitarRecuperacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ValidarDatos;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ValidarRegistroCliente;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.VerificarCodigo;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.VerificarTarjeta;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioParametros;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioPersonas;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioUsuarios;
import edu.udistrital.ChibchaWeb.modelo.persistencia.config.UnidadPersistencia;
import edu.udistrital.ChibchaWeb.modelo.integracion.BandejaCorreoSimulada;
import edu.udistrital.ChibchaWeb.modelo.integracion.GeneradorCodigoAleatorio;
import edu.udistrital.ChibchaWeb.modelo.integracion.GeneradorEnlaceAleatorio;
import edu.udistrital.ChibchaWeb.modelo.integracion.GeneradorSalAleatoria;
import edu.udistrital.ChibchaWeb.modelo.integracion.PasarelaPagoSimulada;
import edu.udistrital.ChibchaWeb.modelo.integracion.RelojDelSistema;
import edu.udistrital.ChibchaWeb.modelo.persistencia.RepositorioParametrosJpa;
import edu.udistrital.ChibchaWeb.modelo.persistencia.RepositorioPersonasJpa;
import edu.udistrital.ChibchaWeb.modelo.persistencia.RepositorioRolesJpa;
import edu.udistrital.ChibchaWeb.modelo.persistencia.RepositorioSolicitudesEliminacionJpa;
import edu.udistrital.ChibchaWeb.modelo.persistencia.RepositorioUsuariosJpa;
import edu.udistrital.ChibchaWeb.modelo.persistencia.RepositoriosCatalogoJpa;
import edu.udistrital.ChibchaWeb.controlador.CargarInterfazControlador;
import edu.udistrital.ChibchaWeb.controlador.CrearPerfilControlador;
import edu.udistrital.ChibchaWeb.controlador.ConsultasControlador;
import edu.udistrital.ChibchaWeb.controlador.CrearPerfilDistribuidorControlador;
import edu.udistrital.ChibchaWeb.controlador.CrearPerfilEmpleadoControlador;
import edu.udistrital.ChibchaWeb.controlador.EliminarPerfilDistribuidorControlador;
import edu.udistrital.ChibchaWeb.controlador.ModificarPerfilDistribuidorControlador;
import edu.udistrital.ChibchaWeb.controlador.EliminarPerfilEmpleadoControlador;
import edu.udistrital.ChibchaWeb.controlador.ModificarPerfilEmpleadoControlador;
import edu.udistrital.ChibchaWeb.controlador.EliminarPerfilClienteControlador;
import edu.udistrital.ChibchaWeb.controlador.EspejoSolicitudesGui;
import edu.udistrital.ChibchaWeb.controlador.ModificarPerfilClienteControlador;
import edu.udistrital.ChibchaWeb.controlador.OrdenarEliminacionControlador;
import edu.udistrital.ChibchaWeb.controlador.IniciarSesionControlador;
import edu.udistrital.ChibchaWeb.controlador.RecuperarContrasenaControlador;
import edu.udistrital.ChibchaWeb.controlador.ServiciosConCasosDeUso;
import edu.udistrital.ChibchaWeb.controlador.ValidarDatosControlador;
import edu.udistrital.ChibchaWeb.controlador.VerificacionCorreoControlador;
import edu.udistrital.ChibchaWeb.controlador.VerificacionesRecientes;
import edu.udistrital.ChibchaWeb.vista.principal.ManejadorErroresInesperados;
import edu.udistrital.ChibchaWeb.vista.principal.VentanaPrincipal;
import edu.udistrital.ChibchaWeb.controlador.puertos.PuertoBandejaCorreo;
import edu.udistrital.ChibchaWeb.controlador.puertos.ServiciosPresentacion;
import edu.udistrital.ChibchaWeb.controlador.simulado.ServiciosSimulados;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Cliente;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Distribuidor;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Empleado;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.AlmacenDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.NotificadorCorreo;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.SesionSimulada;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ServicioPerfiles;
import edu.udistrital.ChibchaWeb.vista.tema.Tema;
import edu.udistrital.ChibchaWeb.transicion.DatosInicialesDesdeGui;
import edu.udistrital.ChibchaWeb.transicion.PersonasConEspejoGui;
import edu.udistrital.ChibchaWeb.transicion.RepositoriosAlmacenGui;
import edu.udistrital.ChibchaWeb.transicion.CopiaInicialEnLaGui;
import edu.udistrital.ChibchaWeb.transicion.UsuariosEnTransicion;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.ErrorAccesoDatos;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.PersistenceException;

import javax.swing.JOptionPane;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.SwingUtilities;

/**
 * Composition root de ChibchaWeb: crea las implementaciones concretas y las inyecta por constructor (CLAUDE.md 5.5).
 * Arma la cadena GUI → Capa de Servicios → Modelo de dominio → Base de datos (ADR-005).
 *
 * <p>Desde ACC-004 (decisión Q1 = a) los CU migrados (ACC-002, ACC-003, ACC-004, ACC-005 al registrar, ACC-006) usan
 * PostgreSQL. Al arrancar se cargan los datos iniciales si faltan. Los CU aún simulados siguen con la memoria de la
 * GUI ({@link RepositoriosAlmacenGui}); los perfiles nuevos se copian ahí para que esas pantallas los vean (ADR-003).
 */
public final class App {
    /** Esquema de PostgreSQL de la aplicación (BD {@code chibchaweb} del contenedor {@code chibchaweb-db}). */
    static final String ESQUEMA = "chibchaweb";
    /** Hibernate crea las tablas que falten y conserva los datos entre ejecuciones. */
    private static final String GENERACION_ESQUEMA = "update";
    private static final String MENSAJE_SIN_BASE = "No fue posible establecer conexión con la base de datos.\n"
            + "Inicie el contenedor con: docker start chibchaweb-db";
    private static final String MENSAJE_ARRANQUE = "No fue posible iniciar ChibchaWeb.\nDetalle: ";
    private static final Logger REGISTRO_APP = Logger.getLogger(App.class.getName());

    /**
     * Registro de Hibernate (java.util.logging). Al arrancar escribe avisos informativos en la salida de errores
     * (versión, «built-in connection pool», «No JTA platform»), que NetBeans muestra en rojo como si fueran fallos.
     * Solo se dejan los errores graves. Se guarda la referencia para que JUL no descarte la configuración.
     */
    private static final Logger REGISTRO_HIBERNATE = Logger.getLogger("org.hibernate");

    private App() {
    }

    public static void main(String[] args) {
        REGISTRO_HIBERNATE.setLevel(Level.SEVERE);
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");
        ManejadorErroresInesperados.instalar();
        ServiciosPresentacion servicios;
        try {
            servicios = componerServicios();
        } catch (PersistenceException | ErrorAccesoDatos e) {
            // Evento «Error al conectar a la base de datos»: sin PostgreSQL la app no puede arrancar.
            JOptionPane.showMessageDialog(null, MENSAJE_SIN_BASE, "Error de base de datos", JOptionPane.ERROR_MESSAGE);
            System.exit(1);
            return;
        } catch (RuntimeException e) {
            // Datos iniciales que no se pueden cargar (defecto): se informa y se cierra en lugar de quedar sin ventana.
            REGISTRO_APP.log(Level.SEVERE, "No se pudo iniciar ChibchaWeb", e);
            JOptionPane.showMessageDialog(null, MENSAJE_ARRANQUE + ManejadorErroresInesperados.detalle(e),
                    "Error al iniciar", JOptionPane.ERROR_MESSAGE);
            System.exit(1);
            return;
        }
        SwingUtilities.invokeLater(() -> {
            Tema.instalar();
            VentanaPrincipal ventana = new VentanaPrincipal(servicios);
            if (!ventana.cargarInterfaz()) {
                // ACC-001 FE-1/FE-2 (S2 = a): sin los datos iniciales de la empresa no se muestran las opciones.
                System.exit(1);
                return;
            }
            ventana.setVisible(true);
        });
    }

    /** Servicios de la app sobre la base de datos de la aplicación. */
    public static ServiciosPresentacion componerServicios() {
        return componerServicios(UnidadPersistencia.crear(ESQUEMA, GENERACION_ESQUEMA));
    }

    /** Servicios de la app sobre la base de datos indicada (las pruebas usan un esquema propio). */
    public static ServiciosPresentacion componerServicios(EntityManagerFactory fabrica) {
        AlmacenDatos almacen = AlmacenDatos.get();
        new DatosInicialesDesdeGui(fabrica, almacen).cargar();
        RepositoriosAlmacenGui gui = new RepositoriosAlmacenGui(almacen);
        RepositoriosCatalogoJpa catalogosJpa = new RepositoriosCatalogoJpa(fabrica);
        CatalogosPerfil catalogos = new CatalogosPerfil(catalogosJpa.tiposIdentificacion(), catalogosJpa.franquicias(),
                catalogosJpa.areas(), catalogosJpa.niveles(), catalogosJpa.categorias(), catalogosJpa.planes(),
                catalogosJpa.periodos());
        IRepositorioPersonas personasJpa = new RepositorioPersonasJpa(fabrica);
        IRepositorioUsuarios usuariosJpa = new RepositorioUsuariosJpa(fabrica);
        new CopiaInicialEnLaGui(fabrica, almacen, usuariosJpa, personasJpa, gui.personas()).ejecutar();
        // Transición (Q1 = a): unicidad y cuentas miran PostgreSQL y lo que cambian las pantallas aún simuladas.
        IRepositorioPersonas personas = new PersonasConEspejoGui(personasJpa, gui.personas());
        UsuariosEnTransicion usuarios = new UsuariosEnTransicion(usuariosJpa, gui.usuarios(), almacen);
        gui.alCopiarCuenta(usuarios::tomarFoto);
        IRepositorioParametros parametros = new RepositorioParametrosJpa(fabrica);
        RelojDelSistema reloj = new RelojDelSistema();
        PasarelaPagoSimulada franquicia = new PasarelaPagoSimulada();
        VerificarTarjeta verificarTarjeta = new VerificarTarjeta(franquicia, reloj);

        // ACC-005 desde CLI-002, EMP-002/003 y DIST-002/003, que siguen simulados: valida contra la memoria de la GUI.
        ValidarDatos validarEnLaGui = new ValidarDatos(gui.catalogos(), gui.personas(), gui.usuarios(), verificarTarjeta);
        // ACC-005 incluido por ACC-004: valida contra PostgreSQL.
        ValidarDatos validarRegistro = new ValidarDatos(catalogos, personas, usuarios, verificarTarjeta);

        IniciarSesion iniciarSesion = new IniciarSesion(usuarios, personas, parametros, reloj);
        BandejaCorreoSimulada correo = new BandejaCorreoSimulada();
        EnviarCodigoVerificacion enviarCodigo = new EnviarCodigoVerificacion(parametros, reloj,
                new GeneradorCodigoAleatorio(), correo);
        VerificarCodigo verificarCodigo = new VerificarCodigo(parametros, reloj);
        PuertoBandejaCorreo bandeja = destinatario -> correo.ultimoPara(destinatario)
                .map(c -> new NotificadorCorreo.CorreoEnviado(c.destinatario(), c.asunto(), c.cuerpo()))
                .orElseThrow(() -> new IllegalStateException("No hay correo enviado a " + destinatario));
        VerificacionesRecientes verificaciones = new VerificacionesRecientes();

        CrearPerfilCliente crearPerfil = new CrearPerfilCliente(validarRegistro, catalogos,
                personas, new RepositorioRolesJpa(fabrica), parametros,
                new GeneradorSalAleatoria());
        ValidarRegistroCliente validarRegistroCliente = new ValidarRegistroCliente(validarRegistro);
        // ACC-003 (R2 = a): el enlace de recuperación se guarda en PostgreSQL con la cuenta.
        SolicitarRecuperacion solicitarRecuperacion = new SolicitarRecuperacion(usuarios, personas, parametros, reloj,
                new GeneradorEnlaceAleatorio(), correo);
        // CLI-003 / CLI-004 (U2 = a): solicitudes y clientes en PostgreSQL, con espejo en la GUI desde el controlador.
        var solicitudesJpa = new RepositorioSolicitudesEliminacionJpa(fabrica);
        ListarSolicitudesEliminacion listarSolicitudes = new ListarSolicitudesEliminacion(solicitudesJpa);
        OrdenarEliminacionPerfil ordenarEliminacion = new OrdenarEliminacionPerfil(usuariosJpa, personasJpa,
                solicitudesJpa, reloj, correo);
        EliminarPerfilCliente eliminarPerfil = new EliminarPerfilCliente(solicitudesJpa, reloj);
        EspejoSolicitudesGui espejoSolicitudes = new EspejoSolicitudesGui(almacen);
        // EMP-002/003/004 (V1–V4): crear guarda en PostgreSQL y en la GUI (Repository en transición); modificar y
        // eliminar trabajan sobre PostgreSQL y el controlador deja el cambio en la GUI.
        CrearPerfilEmpleado crearEmpleado = new CrearPerfilEmpleado(validarRegistro, catalogos, personas,
                new GeneradorSalAleatoria());
        ModificarPerfilEmpleado modificarEmpleado = new ModificarPerfilEmpleado(usuariosJpa, personasJpa, catalogos,
                validarRegistro, new GeneradorSalAleatoria());
        EliminarPerfilEmpleado eliminarEmpleado = new EliminarPerfilEmpleado(usuariosJpa, personasJpa);
        // DIST-002/003/004 (T1–T4): como EMP; el rol de la cuenta nueva sale del parámetro ROL_DISTRIBUIDOR.
        CrearPerfilDistribuidor crearDistribuidor = new CrearPerfilDistribuidor(validarRegistro, catalogos, personas,
                new RepositorioRolesJpa(fabrica), parametros, new GeneradorSalAleatoria());
        ModificarPerfilDistribuidor modificarDistribuidor = new ModificarPerfilDistribuidor(usuariosJpa, personasJpa,
                catalogos, validarRegistro, new GeneradorSalAleatoria());
        EliminarPerfilDistribuidor eliminarDistribuidor = new EliminarPerfilDistribuidor(usuariosJpa, personasJpa);
        // CONS-002/003/004 (R1–R4): Proxy de protección delante del servicio real; consultas en PostgreSQL.
        IServicioConsultas consultas = new ProxyAutorizacionConsultas(new ServicioConsultas(personasJpa), usuariosJpa,
                personasJpa);
        // CLI-002 (U1 = a, U2 = a): el cliente se guarda en PostgreSQL; ACC-005 valida contra PostgreSQL y la GUI.
        ModificarPerfilCliente modificarPerfil = new ModificarPerfilCliente(usuariosJpa, personasJpa, catalogos,
                validarRegistro, new GeneradorSalAleatoria());
        // DOM-002 (S1–S5): registrador externo por Adapter; solicitud y dominio en PostgreSQL, espejo en la GUI.
        SolicitarRegistroDominio solicitarDominio = new SolicitarRegistroDominio(usuariosJpa, personasJpa,
                new RepositorioSolicitudesDominioJpa(fabrica), new RegistradorDominiosSimulado(Math::random),
                new GeneradorXmlSolicitud(), reloj);
        // PAG-002 (G1–G5): cargo en PostgreSQL con la franquicia simulada (Adapter); espejo en la GUI.
        CargarPago cargarPago = new CargarPago(usuariosJpa, personasJpa, new RepositorioCargosJpa(fabrica),
                verificarTarjeta, franquicia, reloj);
        // TCK-002…005 (K1–K7): State del Ticket; tickets en PostgreSQL y lista de la GUI reconstruida desde ahí.
        RepositorioTicketsJpa ticketsJpa = new RepositorioTicketsJpa(fabrica);
        SoporteControlador soporte = new SoporteControlador(new SoporteControlador.CasosSoporte(
                new GenerarTicket(usuariosJpa, personasJpa, catalogosJpa.niveles(), ticketsJpa, reloj),
                new ConsultarTickets(usuariosJpa, personasJpa, ticketsJpa),
                new EscalarTicket(ticketsJpa, catalogosJpa.niveles()),
                new AtenderTicket(usuariosJpa, personasJpa, ticketsJpa),
                new ResolverTicket(ticketsJpa, reloj)), almacen);
        soporte.sincronizarGui();
        RestablecerCredencial restablecerCredencial = new RestablecerCredencial(usuarios, reloj, new GeneradorSalAleatoria());

        return new ServiciosConCasosDeUso(new ServiciosSimulados(), new ValidarDatosControlador(validarEnLaGui),
                new IniciarSesionControlador(iniciarSesion, new SesionSimulada()),
                destino -> {
                    VerificacionCorreoControlador controlador =
                            new VerificacionCorreoControlador(enviarCodigo, verificarCodigo, bandeja, destino);
                    verificaciones.registrar(controlador.verificacion());
                    return controlador;
                },
                () -> new CrearPerfilControlador(validarRegistroCliente, crearPerfil, verificaciones,
                        nombre -> almacen.buscarUsuario(nombre).map(u -> u.getPersona() instanceof Cliente c ? c : null)
                                .orElse(null)),
                () -> new RecuperarContrasenaControlador(solicitarRecuperacion, restablecerCredencial, bandeja),
                new CargarInterfazControlador(new CargarInterfaz(parametros, new RepositorioRolesJpa(fabrica))),
                () -> new OrdenarEliminacionControlador(ordenarEliminacion, listarSolicitudes, espejoSolicitudes),
                () -> new EliminarPerfilClienteControlador(listarSolicitudes, eliminarPerfil, espejoSolicitudes),
                validarEnPantalla -> new ModificarPerfilClienteControlador(modificarPerfil, validarEnPantalla,
                        new ServicioPerfiles()),
                new ServiciosConCasosDeUso.ControladoresEmpleados(
                        new CrearPerfilEmpleadoControlador(crearEmpleado, nombre -> almacen.buscarUsuario(nombre)
                                .map(u -> u.getPersona() instanceof Empleado e ? e : null)),
                        new ModificarPerfilEmpleadoControlador(modificarEmpleado, new ServicioPerfiles()),
                        new EliminarPerfilEmpleadoControlador(eliminarEmpleado, new ServicioPerfiles(), almacen)),
                new ServiciosConCasosDeUso.ControladoresDistribuidores(
                        new CrearPerfilDistribuidorControlador(crearDistribuidor, nombre -> almacen.buscarUsuario(nombre)
                                .map(u -> u.getPersona() instanceof Distribuidor d ? d : null)),
                        new ModificarPerfilDistribuidorControlador(modificarDistribuidor, new ServicioPerfiles()),
                        new EliminarPerfilDistribuidorControlador(eliminarDistribuidor, new ServicioPerfiles(), almacen)),
                () -> new ConsultasControlador(consultas, almacen),
                () -> new SolicitarRegistroDominioControlador(new ValidarSolicitudDominio(), solicitarDominio, almacen),
                () -> new CargarPagoControlador(new ListarPagadores(personasJpa), cargarPago, almacen,
                        new edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ServicioPagos()),
                soporte);
    }
}
