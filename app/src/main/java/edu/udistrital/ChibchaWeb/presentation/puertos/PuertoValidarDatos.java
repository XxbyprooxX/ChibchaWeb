package edu.udistrital.ChibchaWeb.presentation.puertos;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionRed;

/**
 * Puerto de la interfaz gráfica: Validar los datos de un perfil según el rol.
 *
 * @trace CU-ACC-005 DS-ACC-005
 */
public interface PuertoValidarDatos {
    ResultadoValidacion validar(DatosPerfil datos, Rol rol, Persona excluir);
}
