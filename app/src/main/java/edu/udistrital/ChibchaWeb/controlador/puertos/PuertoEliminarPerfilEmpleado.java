package edu.udistrital.ChibchaWeb.controlador.puertos;

import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.*;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionRed;

/**
 * Puerto de la interfaz gráfica: Eliminar perfil de empleado.
 *
 * @trace CU-EMP-004
 */
public interface PuertoEliminarPerfilEmpleado extends PuertoListaEmpleados {
    void eliminarEmpleado(Empleado e) throws ExcepcionBaseDatos, ExcepcionNegocio;
}
