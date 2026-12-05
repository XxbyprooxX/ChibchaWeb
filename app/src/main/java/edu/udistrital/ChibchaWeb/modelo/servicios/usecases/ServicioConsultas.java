package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Cliente;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Distribuidor;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Empleado;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Persona;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.AccesoDenegado;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioPersonas;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.AlcanceConsulta;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CriterioBusqueda;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResumenPersona;

import java.util.List;
import java.util.Locale;
import java.util.Objects;

/**
 * RealSubject del Proxy de protección ({@code ServicioConsultas} del modelo v15). Sigue DA-CONS-002, 003 y 004:
 * «Ejecutar consulta» → «Recuperar lista de resultados», y «Consultar datos detallados». No tiene lógica de
 * autorización: recibe el criterio ya limitado por {@link ProxyAutorizacionConsultas}. Implementa las tres interfaces
 * de consulta ({@link ConsultarCliente}, {@link ConsultarDistribuidor} y {@link ConsultarEmpleado}, decisión D3).
 *
 * @trace CU-CONS-002 CU-CONS-003 CU-CONS-004 DA-CONS-002 DA-CONS-003 DA-CONS-004
 */
public class ServicioConsultas implements ConsultarCliente, ConsultarDistribuidor, ConsultarEmpleado {
    static final String MENSAJE_SIN_REGISTRO = "No se encontró el registro seleccionado.";

    private final IRepositorioPersonas personas;

    public ServicioConsultas(IRepositorioPersonas personas) {
        this.personas = Objects.requireNonNull(personas, "personas");
    }

    /** El servicio real no autoriza: el alcance lo decide el Proxy. */
    @Override
    public AlcanceConsulta alcanceClientes(String sesion) {
        return AlcanceConsulta.TODOS;
    }

    /** El servicio real no autoriza: el alcance lo decide el Proxy. */
    @Override
    public AlcanceConsulta alcanceDistribuidores(String sesion) {
        return AlcanceConsulta.TODOS;
    }

    /** El servicio real no autoriza: el alcance lo decide el Proxy. */
    @Override
    public AlcanceConsulta alcanceEmpleados(String sesion) {
        return AlcanceConsulta.TODOS;
    }

    @Override
    public List<ResumenPersona> consultarClientes(String sesion, CriterioBusqueda criterio) {
        return buscar(Cliente.class, criterio);
    }

    @Override
    public ResumenPersona consultarDetalleCliente(String sesion, Long idCliente) {
        return detalle(Cliente.class, idCliente);
    }

    @Override
    public List<ResumenPersona> consultarDistribuidores(String sesion, CriterioBusqueda criterio) {
        return buscar(Distribuidor.class, criterio);
    }

    @Override
    public ResumenPersona consultarDetalleDistribuidor(String sesion, Long idDistribuidor) {
        return detalle(Distribuidor.class, idDistribuidor);
    }

    @Override
    public List<ResumenPersona> consultarEmpleados(String sesion, CriterioBusqueda criterio) {
        return buscar(Empleado.class, criterio);
    }

    @Override
    public ResumenPersona consultarDetalleEmpleado(String sesion, Long idEmpleado) {
        return detalle(Empleado.class, idEmpleado);
    }

    /** «Ejecutar consulta» → «Recuperar lista de resultados» (la lista puede quedar vacía: «¿Hay algún elemento?»). */
    private <T extends Persona> List<ResumenPersona> buscar(Class<T> tipo, CriterioBusqueda criterio) {
        return personas.listarPorTipo(tipo).stream()
                .filter(p -> criterio.idPropietario() == null || p.id().filter(criterio.idPropietario()::equals).isPresent())
                .filter(p -> cumple(p, criterio))
                .map(ServicioConsultas::resumen).toList();
    }

    /** «Consultar datos detallados». */
    private <T extends Persona> ResumenPersona detalle(Class<T> tipo, Long id) {
        return personas.buscarPorId(id).filter(tipo::isInstance).map(ServicioConsultas::resumen)
                .orElseThrow(() -> new AccesoDenegado(MENSAJE_SIN_REGISTRO));
    }

    private static boolean cumple(Persona p, CriterioBusqueda criterio) {
        if (criterio.valor().isEmpty()) {
            return true;
        }
        String texto = switch (criterio.campo()) {
            case IDENTIFICACION -> p.identificacion();
            case USUARIO -> p.cuenta().nombreUsuario();
            case CORREO -> p.correo();
            case TELEFONO -> p.telefono();
            case NOMBRE -> p.nombreCompleto();
            case TODOS -> String.join(" ", p.identificacion(), p.cuenta().nombreUsuario(), p.correo(), p.telefono(),
                    p.nombreCompleto());
        };
        return texto != null && texto.toLowerCase(Locale.ROOT).contains(criterio.valor());
    }

    private static ResumenPersona resumen(Persona p) {
        return new ResumenPersona(p.id().orElse(null), p.cuenta().nombreUsuario(), p.nombreCompleto(), p.identificacion(),
                p.correo(), p.telefono());
    }
}
