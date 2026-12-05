package edu.udistrital.ChibchaWeb.controlador;

import edu.udistrital.ChibchaWeb.controlador.puertos.PuertoConsultas;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Cliente;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Distribuidor;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Empleado;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Persona;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.AlmacenDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ServicioConsultas.Criterio;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.Sesion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.AlcanceConsulta;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ConsultaRechazada;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CriterioBusqueda;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResumenPersona;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.TipoConsulta;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ConsultarCliente;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ConsultarDistribuidor;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ConsultarEmpleado;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;

/**
 * Controlador de CONS-002, CONS-003 y CONS-004 ({@code ConsultaPersonasPanel}). Pide las consultas a
 * las interfaces {@link ConsultarCliente}, {@link ConsultarDistribuidor} y {@link ConsultarEmpleado}, que en la app son
 * el Proxy de protección, con la cuenta en sesión. La pantalla recibe la
 * copia de la GUI de cada resultado, buscada por nombre de usuario, porque la tabla y la vista detallada usan los
 * modelos de pantalla. Un acceso negado o un error de base de datos se traducen a lo que la pantalla ya muestra.
 *
 * @trace CU-CONS-001 CU-CONS-002 CU-CONS-003 CU-CONS-004
 */
public class ConsultasControlador implements PuertoConsultas {
    private final ConsultarCliente clientes;
    private final ConsultarDistribuidor distribuidores;
    private final ConsultarEmpleado empleados;
    private final AlmacenDatos almacen;
    /** Id de PostgreSQL de cada persona listada, para «Consultar datos detallados». */
    private final Map<String, Long> idPorUsuario = new ConcurrentHashMap<>();

    public ConsultasControlador(ConsultarCliente clientes, ConsultarDistribuidor distribuidores,
                                ConsultarEmpleado empleados, AlmacenDatos almacen) {
        this.clientes = Objects.requireNonNull(clientes, "clientes");
        this.distribuidores = Objects.requireNonNull(distribuidores, "distribuidores");
        this.empleados = Objects.requireNonNull(empleados, "empleados");
        this.almacen = Objects.requireNonNull(almacen, "almacen");
    }

    @Override
    public boolean puedeConsultarTodosLosClientes() {
        return alcance(TipoConsulta.CLIENTES) == AlcanceConsulta.TODOS;
    }

    @Override
    public boolean puedeConsultarDistribuidores() {
        return alcance(TipoConsulta.DISTRIBUIDORES) != AlcanceConsulta.NINGUNO;
    }

    @Override
    public boolean puedeConsultarEmpleados() {
        return alcance(TipoConsulta.EMPLEADOS) != AlcanceConsulta.NINGUNO;
    }

    @Override
    public boolean soloPropio(Class<? extends Persona> tipo) {
        return alcance(tipo(tipo)) == AlcanceConsulta.PROPIO;
    }

    @Override
    public List<Cliente> consultarClientes(Criterio c, String valor) throws ExcepcionBaseDatos {
        return enLaGui(Cliente.class, () -> clientes.consultarClientes(sesion(), criterio(c, valor)));
    }

    @Override
    public List<Distribuidor> consultarDistribuidores(Criterio c, String valor) throws ExcepcionBaseDatos {
        return enLaGui(Distribuidor.class, () -> distribuidores.consultarDistribuidores(sesion(), criterio(c, valor)));
    }

    @Override
    public List<Empleado> consultarEmpleados(Criterio c, String valor) throws ExcepcionBaseDatos {
        return enLaGui(Empleado.class, () -> empleados.consultarEmpleados(sesion(), criterio(c, valor)));
    }

    @Override
    public void verDetalle(Persona persona) throws ExcepcionBaseDatos, ExcepcionNegocio {
        Long id = idPorUsuario.get(persona.getNombreUsuario().toLowerCase());
        if (id == null) {
            throw new ExcepcionNegocio("Busque de nuevo: el registro no está en la lista de resultados.");
        }
        try {
            switch (tipo(persona.getClass())) {
                case CLIENTES -> clientes.consultarDetalleCliente(sesion(), id);
                case DISTRIBUIDORES -> distribuidores.consultarDetalleDistribuidor(sesion(), id);
                case EMPLEADOS -> empleados.consultarDetalleEmpleado(sesion(), id);
            }
        } catch (ConsultaRechazada e) {
            if (e.motivo() == ConsultaRechazada.Motivo.ERROR_CONEXION_BD) {
                throw new ExcepcionBaseDatos(e.getMessage());
            }
            throw new ExcepcionNegocio(e.getMessage());
        }
    }

    // ------------------------------------------------------------ apoyo
    private AlcanceConsulta alcance(TipoConsulta tipo) {
        try {
            return switch (tipo) {
                case CLIENTES -> clientes.alcanceClientes(sesion());
                case DISTRIBUIDORES -> distribuidores.alcanceDistribuidores(sesion());
                case EMPLEADOS -> empleados.alcanceEmpleados(sesion());
            };
        } catch (ConsultaRechazada e) {
            return AlcanceConsulta.NINGUNO;
        }
    }

    /** Sin permiso la lista queda vacía (la pantalla no ofrece la consulta); un error de base de datos se informa. */
    private <T extends Persona> List<T> enLaGui(Class<T> tipo, Supplier<List<ResumenPersona>> consulta)
            throws ExcepcionBaseDatos {
        List<ResumenPersona> resultados;
        try {
            resultados = consulta.get();
        } catch (ConsultaRechazada e) {
            if (e.motivo() == ConsultaRechazada.Motivo.ERROR_CONEXION_BD) {
                throw new ExcepcionBaseDatos(e.getMessage());
            }
            return List.of(); // Sin permiso: la pantalla no ofrece esa consulta.
        }
        resultados.forEach(r -> idPorUsuario.put(r.nombreUsuario().toLowerCase(), r.id()));
        return resultados.stream().map(r -> copiaEnLaGui(tipo, r.nombreUsuario())).flatMap(Optional::stream).toList();
    }

    private <T extends Persona> Optional<T> copiaEnLaGui(Class<T> tipo, String nombreUsuario) {
        return almacen.buscarUsuario(nombreUsuario).map(u -> u.getPersona()).filter(tipo::isInstance).map(tipo::cast);
    }

    private static CriterioBusqueda criterio(Criterio c, String valor) {
        return new CriterioBusqueda(CriterioBusqueda.Campo.valueOf(c.name()), valor);
    }

    private static TipoConsulta tipo(Class<?> tipo) {
        if (Distribuidor.class.isAssignableFrom(tipo)) {
            return TipoConsulta.DISTRIBUIDORES;
        }
        return Empleado.class.isAssignableFrom(tipo) ? TipoConsulta.EMPLEADOS : TipoConsulta.CLIENTES;
    }

    private static String sesion() {
        return Sesion.activa() ? Sesion.usuario().getNombreUsuario() : "";
    }
}
