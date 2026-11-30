package edu.udistrital.ChibchaWeb.presentation.puertos;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionRed;

/**
 * Puerto de la interfaz gráfica: Modificar perfil de cliente (incluye ACC-005).
 *
 * @trace CU-CLI-002
 */
public interface PuertoModificarPerfilCliente extends PuertoValidarDatos {
    void actualizarCliente(Cliente c, DatosPerfil d) throws ExcepcionBaseDatos;
}
