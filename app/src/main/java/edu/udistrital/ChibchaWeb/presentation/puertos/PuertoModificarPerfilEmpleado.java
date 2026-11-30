package edu.udistrital.ChibchaWeb.presentation.puertos;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionRed;

/**
 * Puerto de la interfaz gráfica: Modificar perfil de empleado.
 *
 * @trace CU-EMP-003
 */
public interface PuertoModificarPerfilEmpleado extends PuertoListaEmpleados {
    void actualizarEmpleado(Empleado e, DatosPerfil d) throws ExcepcionBaseDatos;
}
