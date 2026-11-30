package edu.udistrital.ChibchaWeb.presentation.puertos;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionRed;

/**
 * Puerto de la interfaz gráfica: Eliminar perfil de empleado.
 *
 * @trace CU-EMP-004
 */
public interface PuertoEliminarPerfilEmpleado extends PuertoListaEmpleados {
    void eliminarEmpleado(Empleado e) throws ExcepcionBaseDatos, ExcepcionNegocio;
}
