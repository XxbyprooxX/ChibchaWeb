package edu.udistrital.ChibchaWeb.presentation.controllers;

import edu.udistrital.ChibchaWeb.application.dto.CodigoInicioSesion;
import edu.udistrital.ChibchaWeb.application.dto.ModuloHabilitado;
import edu.udistrital.ChibchaWeb.application.dto.ResultadoInicioSesion;
import edu.udistrital.ChibchaWeb.application.usecases.IniciarSesion;
import edu.udistrital.ChibchaWeb.presentation.puertos.PuertoIniciarSesion;
import edu.udistrital.ChibchaWeb.presentation.puertos.PuertoSesionGui;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Usuario;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionNegocio;

import java.util.Objects;

/**
 * Adaptador de entrada de la GUI para ACC-002: pasa las credenciales a la Capa de Servicios ({@link IniciarSesion}) y
 * traduce el resultado a lo que ya entiende la pantalla: la sesión abierta, un mensaje de credenciales (FE-1) o el
 * de base de datos (FE-2). La contraseña se convierte a texto solo para entregarla al servicio.
 *
 * @trace CU-ACC-002 DS-ACC-002
 */
public class IniciarSesionControlador implements PuertoIniciarSesion {
    private final IniciarSesion iniciarSesion;
    private final PuertoSesionGui sesionGui;

    public IniciarSesionControlador(IniciarSesion iniciarSesion, PuertoSesionGui sesionGui) {
        this.iniciarSesion = Objects.requireNonNull(iniciarSesion, "iniciarSesion");
        this.sesionGui = Objects.requireNonNull(sesionGui, "sesionGui");
    }

    @Override
    public Usuario iniciarSesion(String nombreUsuario, char[] clave) throws ExcepcionBaseDatos, ExcepcionNegocio {
        ResultadoInicioSesion r = iniciarSesion.ejecutar(nombreUsuario, new String(clave));
        if (r.exitoso()) {
            return sesionGui.abrir(r.sesion().nombreUsuario(), r.sesion().modulos().stream().map(ModuloHabilitado::codigo).toList());
        }
        if (r.codigo() == CodigoInicioSesion.ERROR_CONEXION_BD) {
            throw new ExcepcionBaseDatos(r.mensaje());
        }
        throw new ExcepcionNegocio(r.mensaje());
    }
}
