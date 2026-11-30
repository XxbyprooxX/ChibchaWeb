package edu.udistrital.ChibchaWeb;

import edu.udistrital.ChibchaWeb.application.usecases.EnviarCodigoVerificacion;
import edu.udistrital.ChibchaWeb.application.usecases.IniciarSesion;
import edu.udistrital.ChibchaWeb.application.usecases.VerificarCodigo;
import edu.udistrital.ChibchaWeb.infrastructure.external.BandejaCorreoSimulada;
import edu.udistrital.ChibchaWeb.infrastructure.external.GeneradorCodigoAleatorio;
import edu.udistrital.ChibchaWeb.application.usecases.ValidarDatos;
import edu.udistrital.ChibchaWeb.application.usecases.VerificarTarjeta;
import edu.udistrital.ChibchaWeb.infrastructure.external.PasarelaPagoSimulada;
import edu.udistrital.ChibchaWeb.infrastructure.external.RelojDelSistema;
import edu.udistrital.ChibchaWeb.presentation.controllers.IniciarSesionControlador;
import edu.udistrital.ChibchaWeb.presentation.controllers.ServiciosConCasosDeUso;
import edu.udistrital.ChibchaWeb.presentation.controllers.VerificacionCorreoControlador;
import edu.udistrital.ChibchaWeb.presentation.puertos.PuertoBandejaCorreo;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.NotificadorCorreo;
import edu.udistrital.ChibchaWeb.presentation.controllers.ValidarDatosControlador;
import edu.udistrital.ChibchaWeb.presentation.principal.VentanaPrincipal;
import edu.udistrital.ChibchaWeb.presentation.puertos.ServiciosPresentacion;
import edu.udistrital.ChibchaWeb.presentation.simulado.ServiciosSimulados;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.AlmacenDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.SesionSimulada;
import edu.udistrital.ChibchaWeb.presentation.tema.Tema;
import edu.udistrital.ChibchaWeb.transicion.RepositoriosAlmacenGui;

import javax.swing.SwingUtilities;

/**
 * Composition root de ChibchaWeb: crea las implementaciones concretas y las inyecta por constructor (CLAUDE.md 5.5).
 * Arma la cadena GUI → Capa de Servicios → Modelo de dominio → Base de datos (ADR-005). Mientras dura la migración
 * (ADR-003), los CU no migrados usan los servicios simulados y los Repository se apoyan en el almacén de la GUI
 * ({@link RepositoriosAlmacenGui}); cuando migren los CU que guardan perfiles, aquí se cambian por los JPA.
 */
public final class App {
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

    /** Ensambla los CU migrados sobre los servicios simulados de la GUI. */
    public static ServiciosPresentacion componerServicios() {
        RepositoriosAlmacenGui repositorios = new RepositoriosAlmacenGui(AlmacenDatos.get());
        VerificarTarjeta verificarTarjeta = new VerificarTarjeta(new PasarelaPagoSimulada(), new RelojDelSistema());
        ValidarDatos validarDatos = new ValidarDatos(repositorios.catalogos(), repositorios.personas(),
                repositorios.usuarios(), verificarTarjeta);
        IniciarSesion iniciarSesion = new IniciarSesion(repositorios.usuarios(), repositorios.personas(),
                repositorios.parametros(), new RelojDelSistema());
        BandejaCorreoSimulada correo = new BandejaCorreoSimulada();
        EnviarCodigoVerificacion enviarCodigo = new EnviarCodigoVerificacion(repositorios.parametros(),
                new RelojDelSistema(), new GeneradorCodigoAleatorio(), correo);
        VerificarCodigo verificarCodigo = new VerificarCodigo(repositorios.parametros(), new RelojDelSistema());
        PuertoBandejaCorreo bandeja = destinatario -> correo.ultimoPara(destinatario)
                .map(c -> new NotificadorCorreo.CorreoEnviado(c.destinatario(), c.asunto(), c.cuerpo()))
                .orElseThrow(() -> new IllegalStateException("No hay correo enviado a " + destinatario));
        return new ServiciosConCasosDeUso(new ServiciosSimulados(), new ValidarDatosControlador(validarDatos),
                new IniciarSesionControlador(iniciarSesion, new SesionSimulada()),
                destino -> new VerificacionCorreoControlador(enviarCodigo, verificarCodigo, bandeja, destino));
    }
}
