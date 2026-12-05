package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.servicios.dto.AlcanceConsulta;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CriterioBusqueda;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResumenPersona;

import java.util.List;

/**
 * Interfaz de la Capa de Servicios del caso de uso CU-CONS-004 Consultar Empleado y Subject del Proxy de protección (Kuchana, cap. 39
 * «Object Authenticator»; plan v16, punto 1, decisión D3). La implementan {@link ProxyAutorizacionConsultas} (Proxy,
 * el que usa el controlador) y {@link ServicioConsultas} (RealSubject). La sesión llega como el nombre de usuario de
 * quien consulta. El Proxy lanza {@link edu.udistrital.ChibchaWeb.modelo.servicios.dto.ConsultaRechazada} si el rol
 * no tiene el permiso o si falla la base de datos.
 *
 * @trace CU-CONS-004 DA-CONS-004
 */
public interface ConsultarEmpleado {
    /** Qué puede consultar la sesión (para que la pantalla ofrezca la búsqueda o solo los datos propios). */
    AlcanceConsulta alcanceEmpleados(String sesion);

    /** «Consultar empleados según los criterios»: la lista puede quedar vacía. */
    List<ResumenPersona> consultarEmpleados(String sesion, CriterioBusqueda criterio);

    /** «Consultar datos detallados». */
    ResumenPersona consultarDetalleEmpleado(String sesion, Long idEmpleado);
}
