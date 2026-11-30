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
    Cliente crearCliente(DatosPerfil d) throws ExcepcionBaseDatos;
}
