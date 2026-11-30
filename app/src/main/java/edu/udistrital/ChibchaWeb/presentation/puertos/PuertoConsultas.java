package edu.udistrital.ChibchaWeb.presentation.puertos;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionRed;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ServicioConsultas.Criterio;
import java.util.List;

/**
 * Puerto de la interfaz gráfica: Consultas de clientes, distribuidores y empleados según el rol.
 *
 * @trace CU-CONS-001 CU-CONS-002 CU-CONS-003 CU-CONS-004
 */
public interface PuertoConsultas {
    boolean puedeConsultarTodosLosClientes();
    boolean puedeConsultarDistribuidores();
    boolean puedeConsultarEmpleados();
    boolean soloPropio(Class<? extends Persona> tipo);
    List<Cliente> consultarClientes(Criterio c, String valor) throws ExcepcionBaseDatos;
    List<Distribuidor> consultarDistribuidores(Criterio c, String valor) throws ExcepcionBaseDatos;
    List<Empleado> consultarEmpleados(Criterio c, String valor) throws ExcepcionBaseDatos;
}
