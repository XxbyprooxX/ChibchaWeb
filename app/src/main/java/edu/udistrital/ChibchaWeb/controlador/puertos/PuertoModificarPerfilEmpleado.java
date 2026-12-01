package edu.udistrital.ChibchaWeb.controlador.puertos;

import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.*;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionRed;

/**
 * Puerto de la interfaz gráfica: Modificar perfil de empleado.
 *
 * @trace CU-EMP-003
 */
public interface PuertoModificarPerfilEmpleado extends PuertoListaEmpleados {
    /** @throws ExcepcionNegocio si la Capa de Servicios rechaza los datos (ACC-005 contra la base) */
    void actualizarEmpleado(Empleado e, DatosPerfil d) throws ExcepcionBaseDatos, ExcepcionNegocio;
}
