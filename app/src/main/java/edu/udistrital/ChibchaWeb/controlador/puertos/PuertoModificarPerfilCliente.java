package edu.udistrital.ChibchaWeb.controlador.puertos;

import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.*;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionRed;

/**
 * Puerto de la interfaz gráfica: Modificar perfil de cliente (incluye ACC-005).
 *
 * @trace CU-CLI-002
 */
public interface PuertoModificarPerfilCliente extends PuertoValidarDatos {
    /** @throws ExcepcionNegocio si la Capa de Servicios rechaza los datos al guardarlos (ACC-005 contra la base) */
    void actualizarCliente(Cliente c, DatosPerfil d) throws ExcepcionBaseDatos, ExcepcionNegocio;
}
