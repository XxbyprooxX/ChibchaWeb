package edu.udistrital.ChibchaWeb.controlador.puertos;

import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.*;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionRed;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ServicioConsultas.Criterio;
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

    /**
     * «Consultar datos detallados» (DA-CONS-00n, paso 19) antes de abrir la vista detallada.
     *
     * @throws ExcepcionNegocio si el rol no puede ver ese registro (Proxy de protección)
     */
    void verDetalle(Persona persona) throws ExcepcionBaseDatos, ExcepcionNegocio;
}
