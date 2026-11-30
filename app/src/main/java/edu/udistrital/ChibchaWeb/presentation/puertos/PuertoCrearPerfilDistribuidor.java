package edu.udistrital.ChibchaWeb.presentation.puertos;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionRed;

/**
 * Puerto de la interfaz gráfica: Crear perfil de distribuidor.
 *
 * @trace CU-DIST-002
 */
public interface PuertoCrearPerfilDistribuidor {
    Distribuidor crearDistribuidor(DatosPerfil d) throws ExcepcionBaseDatos;
}
