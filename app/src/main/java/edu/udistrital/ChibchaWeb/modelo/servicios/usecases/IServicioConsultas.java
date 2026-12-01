package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.servicios.dto.AlcanceConsulta;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CriterioBusqueda;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResumenPersona;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.TipoConsulta;

import java.util.List;

/**
 * Subject del Proxy de protección de las consultas (Kuchana, cap. 39 «Object Authenticator»; modelo v15). Lo
 * implementan {@link ProxyAutorizacionConsultas} (Proxy, el que usa el controlador) y {@link ServicioConsultas}
 * (RealSubject). La sesión llega como el nombre de usuario de quien consulta. El Proxy lanza
 * {@link edu.udistrital.ChibchaWeb.modelo.servicios.dto.ConsultaRechazada} si el rol no tiene el permiso o si falla la
 * base de datos.
 *
 * @trace CU-CONS-001 CU-CONS-002 CU-CONS-003 CU-CONS-004
 */
public interface IServicioConsultas {
    /** Qué puede consultar la sesión en ese tipo (para que la pantalla ofrezca la búsqueda o solo los datos propios). */
    AlcanceConsulta alcance(String sesion, TipoConsulta tipo);

    List<ResumenPersona> consultarClientes(String sesion, CriterioBusqueda criterio);

    ResumenPersona consultarDetalleCliente(String sesion, Long idCliente);

    List<ResumenPersona> consultarDistribuidores(String sesion, CriterioBusqueda criterio);

    ResumenPersona consultarDetalleDistribuidor(String sesion, Long idDistribuidor);

    List<ResumenPersona> consultarEmpleados(String sesion, CriterioBusqueda criterio);

    ResumenPersona consultarDetalleEmpleado(String sesion, Long idEmpleado);
}
