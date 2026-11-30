package edu.udistrital.ChibchaWeb.presentation.vistas.acceso;

import edu.udistrital.ChibchaWeb.presentation.puertos.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ServicioAutenticacion;
import edu.udistrital.ChibchaWeb.presentation.componentes.Boton;
import edu.udistrital.ChibchaWeb.presentation.componentes.CampoClave;
import edu.udistrital.ChibchaWeb.presentation.componentes.CampoTexto;
import edu.udistrital.ChibchaWeb.presentation.componentes.Componentes;
import edu.udistrital.ChibchaWeb.presentation.componentes.FormularioBuilder;
import edu.udistrital.ChibchaWeb.presentation.componentes.Mensajes;
import edu.udistrital.ChibchaWeb.presentation.principal.PanelAcceso;
import edu.udistrital.ChibchaWeb.presentation.tema.Tema;

import javax.swing.JCheckBox;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.FlowLayout;

/** ACC-002 Iniciar Sesión: pantalla con opciones Ingresar y Cancelar. */
public class IniciarSesionPanel extends MarcoAcceso {
    private final PanelAcceso acceso;
    private final PuertoIniciarSesion servicio;
    private final CampoTexto usuario = new CampoTexto("Usuario o correo electrónico");
    private final CampoClave clave = new CampoClave("Contraseña");
    private final JCheckBox mostrar = new JCheckBox("Mostrar contraseña");

    public IniciarSesionPanel(PanelAcceso acceso) {
        super("ACC-002 · INICIAR SESIÓN", "Ingrese a su cuenta",
                "Use su usuario (o correo) y contraseña. Tras 5 intentos fallidos la cuenta se bloquea.", 440);
        this.servicio = acceso.servicios().iniciarSesion();
        this.acceso = acceso;
        mostrar.setOpaque(false);
        mostrar.setFont(Tema.pequena());
        mostrar.addActionListener(e -> clave.mostrar(mostrar.isSelected()));
        FormularioBuilder f = new FormularioBuilder(1);
        f.obligatorio("Usuario", usuario);
        f.obligatorio("Contraseña", clave);
        f.componente(mostrar);
        setCuerpo(f.construir());

        Boton ingresar = new Boton("Ingresar", Boton.Variante.PRIMARIO, e -> ingresar());
        Boton cancelar = new Boton("Cancelar", Boton.Variante.SECUNDARIO, e -> acceso.mostrar(PanelAcceso.INICIO));
        Boton olvido = new Boton("¿Olvidó su contraseña?", Boton.Variante.FANTASMA, e -> acceso.mostrar(PanelAcceso.RECUPERAR));
        JPanel pie = new JPanel(new BorderLayout());
        pie.setOpaque(false);
        pie.add(olvido, BorderLayout.WEST);
        pie.add(Componentes.filaBotones(FlowLayout.RIGHT, cancelar, ingresar), BorderLayout.EAST);
        setPie(pie);
        clave.addActionListener(e -> ingresar());
        usuario.addActionListener(e -> clave.requestFocusInWindow());
    }

    public void alMostrar() {
        usuario.setText("");
        clave.setText("");
        mostrar.setSelected(false);
        clave.mostrar(false);
        usuario.requestFocusInWindow();
    }

    private void ingresar() {
        boolean faltaUsuario = usuario.valor().isEmpty();
        boolean faltaClave = clave.getPassword().length == 0;
        usuario.marcarError(faltaUsuario);
        clave.marcarError(faltaClave);
        if (faltaUsuario || faltaClave) {
            Mensajes.error(this, "Datos incompletos", "Ingrese el usuario y la contraseña.");
            return;
        }
        try {
            servicio.iniciarSesion(usuario.valor(), clave.getPassword());
            acceso.getVentana().alIniciarSesion();
        } catch (ExcepcionNegocio ex) {
            clave.setText("");
            clave.marcarError(true);
            Mensajes.error(this, "Credenciales inválidas", ex.getMessage());
        } catch (ExcepcionBaseDatos ex) {
            Mensajes.errorBaseDatos(this, ex.getMessage());
        }
    }
}
