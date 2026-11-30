package edu.udistrital.ChibchaWeb.presentation.puertos;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionRed;

/**
 * Puerto de la interfaz gráfica: Crear perfil de cliente (incluye ACC-005).
 *
 * @trace CU-ACC-004 DS-ACC-004
 */
public interface PuertoCrearPerfil extends PuertoValidarDatos {
    Cliente crearCliente(DatosPerfil d) throws ExcepcionBaseDatos, ExcepcionNegocio;

    /** Empieza un registro nuevo al mostrar el formulario (cuenta de rechazos en cero). */
    void nuevoRegistro();

    /** DA-ACC-004 «¿Intentos fallidos < 3?» = No: el registro se cierra y se vuelve al inicio. */
    boolean registroCerrado();
}
