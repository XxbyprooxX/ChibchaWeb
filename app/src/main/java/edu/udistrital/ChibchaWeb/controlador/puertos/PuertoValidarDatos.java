package edu.udistrital.ChibchaWeb.controlador.puertos;

import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.*;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionRed;

/**
 * Puerto de la interfaz gráfica: Validar los datos de un perfil según el rol.
 *
 * @trace CU-ACC-005 DS-ACC-005
 */
public interface PuertoValidarDatos {
    ResultadoValidacion validar(DatosPerfil datos, Rol rol, Persona excluir);
}
