package edu.udistrital.ChibchaWeb;

import edu.udistrital.ChibchaWeb.application.usecases.CatalogosPerfil;
import edu.udistrital.ChibchaWeb.application.usecases.CrearPerfilCliente;
import edu.udistrital.ChibchaWeb.application.usecases.EnviarCodigoVerificacion;
import edu.udistrital.ChibchaWeb.application.usecases.IniciarSesion;
import edu.udistrital.ChibchaWeb.application.usecases.ValidarDatos;
import edu.udistrital.ChibchaWeb.application.usecases.ValidarRegistroCliente;
import edu.udistrital.ChibchaWeb.application.usecases.VerificarCodigo;
import edu.udistrital.ChibchaWeb.application.usecases.VerificarTarjeta;
import edu.udistrital.ChibchaWeb.domain.repositories.IRepositorioParametros;
import edu.udistrital.ChibchaWeb.domain.repositories.IRepositorioPersonas;
import edu.udistrital.ChibchaWeb.domain.repositories.IRepositorioUsuarios;
import edu.udistrital.ChibchaWeb.infrastructure.config.UnidadPersistencia;
import edu.udistrital.ChibchaWeb.infrastructure.external.BandejaCorreoSimulada;
import edu.udistrital.ChibchaWeb.infrastructure.external.GeneradorCodigoAleatorio;
import edu.udistrital.ChibchaWeb.infrastructure.external.GeneradorSalAleatoria;
import edu.udistrital.ChibchaWeb.infrastructure.external.PasarelaPagoSimulada;
import edu.udistrital.ChibchaWeb.infrastructure.external.RelojDelSistema;
import edu.udistrital.ChibchaWeb.infrastructure.persistence.RepositorioParametrosJpa;
import edu.udistrital.ChibchaWeb.infrastructure.persistence.RepositorioPersonasJpa;
import edu.udistrital.ChibchaWeb.infrastructure.persistence.RepositorioRolesJpa;
import edu.udistrital.ChibchaWeb.infrastructure.persistence.RepositorioUsuariosJpa;
import edu.udistrital.ChibchaWeb.infrastructure.persistence.RepositoriosCatalogoJpa;
import edu.udistrital.ChibchaWeb.presentation.controllers.CrearPerfilControlador;
import edu.udistrital.ChibchaWeb.presentation.controllers.IniciarSesionControlador;
import edu.udistrital.ChibchaWeb.presentation.controllers.ServiciosConCasosDeUso;
import edu.udistrital.ChibchaWeb.presentation.controllers.ValidarDatosControlador;
import edu.udistrital.ChibchaWeb.presentation.controllers.VerificacionCorreoControlador;
import edu.udistrital.ChibchaWeb.presentation.controllers.VerificacionesRecientes;
import edu.udistrital.ChibchaWeb.presentation.principal.VentanaPrincipal;
import edu.udistrital.ChibchaWeb.presentation.puertos.PuertoBandejaCorreo;
import edu.udistrital.ChibchaWeb.presentation.puertos.ServiciosPresentacion;
import edu.udistrital.ChibchaWeb.presentation.simulado.ServiciosSimulados;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Cliente;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.AlmacenDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.NotificadorCorreo;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.SesionSimulada;
import edu.udistrital.ChibchaWeb.presentation.tema.Tema;
import edu.udistrital.ChibchaWeb.transicion.DatosInicialesDesdeGui;
import edu.udistrital.ChibchaWeb.transicion.PersonasConEspejoGui;
import edu.udistrital.ChibchaWeb.transicion.RepositoriosAlmacenGui;
import edu.udistrital.ChibchaWeb.transicion.SesionConEspejoGui;
import jakarta.persistence.EntityManagerFactory;

import javax.swing.SwingUtilities;

/**
 * Composition root de ChibchaWeb: crea las implementaciones concretas y las inyecta por constructor (CLAUDE.md 5.5).
 * Arma la cadena GUI → Capa de Servicios → Modelo de dominio → Base de datos (ADR-005).
 *
 * <p>Desde ACC-004 (decisión Q1 = a) los CU migrados (ACC-002, ACC-004, ACC-005 al registrar, ACC-006) usan
 * PostgreSQL. Al arrancar se cargan los datos iniciales si faltan. Los CU aún simulados siguen con la memoria de la
 * GUI ({@link RepositoriosAlmacenGui}); los perfiles nuevos se copian ahí para que esas pantallas los vean (ADR-003).
 */
public final class App {
    /** Esquema de PostgreSQL de la aplicación (BD {@code chibchaweb} del contenedor {@code chibchaweb-db}). */
    static final String ESQUEMA = "chibchaweb";
    /** Hibernate crea las tablas que falten y conserva los datos entre ejecuciones. */
    private static final String GENERACION_ESQUEMA = "update";

    private App() {
    }

    public static void main(String[] args) {
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");
        ServiciosPresentacion servicios = componerServicios();
        SwingUtilities.invokeLater(() -> {
            Tema.instalar();
            VentanaPrincipal ventana = new VentanaPrincipal(servicios);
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
        IRepositorioPersonas personas = new RepositorioPersonasJpa(fabrica);
        IRepositorioUsuarios usuarios = new RepositorioUsuariosJpa(fabrica);
        IRepositorioParametros parametros = new RepositorioParametrosJpa(fabrica);
        RelojDelSistema reloj = new RelojDelSistema();
        VerificarTarjeta verificarTarjeta = new VerificarTarjeta(new PasarelaPagoSimulada(), reloj);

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
                new PersonasConEspejoGui(personas, gui.personas()), new RepositorioRolesJpa(fabrica), parametros,
                new GeneradorSalAleatoria());
        ValidarRegistroCliente validarRegistroCliente = new ValidarRegistroCliente(validarRegistro);

        return new ServiciosConCasosDeUso(new ServiciosSimulados(), new ValidarDatosControlador(validarEnLaGui),
                new IniciarSesionControlador(iniciarSesion,
                        new SesionConEspejoGui(new SesionSimulada(), almacen, usuarios, personas, gui.personas())),
                destino -> {
                    VerificacionCorreoControlador controlador =
                            new VerificacionCorreoControlador(enviarCodigo, verificarCodigo, bandeja, destino);
                    verificaciones.registrar(controlador.verificacion());
                    return controlador;
                },
                () -> new CrearPerfilControlador(validarRegistroCliente, crearPerfil, verificaciones,
                        nombre -> almacen.buscarUsuario(nombre).map(u -> (Cliente) u.getPersona()).orElse(null)));
    }
}
