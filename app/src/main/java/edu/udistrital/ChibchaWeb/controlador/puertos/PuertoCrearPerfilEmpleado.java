package edu.udistrital.ChibchaWeb.controlador.puertos;

import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.*;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionRed;

/**
 * Puerto de la interfaz gráfica: Crear perfil de empleado.
 *
 * @trace CU-EMP-002
 */
public interface PuertoCrearPerfilEmpleado {
    /** @throws ExcepcionNegocio si la Capa de Servicios rechaza los datos (ACC-005 contra la base) */
    Empleado crearEmpleado(DatosPerfil d) throws ExcepcionBaseDatos, ExcepcionNegocio;
}
