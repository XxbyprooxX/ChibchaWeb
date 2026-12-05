package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.AlcancePermiso;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Usuario;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.AccesoDenegado;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.ErrorAccesoDatos;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioPersonas;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioUsuarios;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.AlcanceConsulta;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ConsultaRechazada;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CriterioBusqueda;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResumenPersona;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.TipoConsulta;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;

/**
 * Proxy de protección de las consultas ({@code ProxyAutorizacionConsultas} del modelo v15; Kuchana, cap. 39). Antes de
 * delegar en {@link ServicioConsultas} hace {@code verificarAcceso}: el Rol de la sesión debe tener el permiso
 * {@code CONS-00n}. Si su alcance es PROPIO, la búsqueda se limita a la persona en sesión y el detalle solo se entrega
 * si es el de ella. La matriz de alcances por rol viene de la GUI presentada (decisión R1). Implementa las mismas tres
 * interfaces que el RealSubject ({@link ConsultarCliente}, {@link ConsultarDistribuidor} y {@link ConsultarEmpleado}).
 *
 * @trace CU-CONS-002 CU-CONS-003 CU-CONS-004 dominio:Rol
 */
public class ProxyAutorizacionConsultas implements ConsultarCliente, ConsultarDistribuidor, ConsultarEmpleado {
    static final String MENSAJE_SIN_PERMISO = "Su rol no tiene permiso para esta consulta.";
    static final String MENSAJE_PROPIO = "Solo puede consultar sus propios datos.";

    private final ServicioConsultas servicioReal;
    private final IRepositorioUsuarios usuarios;
    private final IRepositorioPersonas personas;

    public ProxyAutorizacionConsultas(ServicioConsultas servicioReal, IRepositorioUsuarios usuarios,
                                      IRepositorioPersonas personas) {
        this.servicioReal = Objects.requireNonNull(servicioReal, "servicioReal");
        this.usuarios = Objects.requireNonNull(usuarios, "usuarios");
        this.personas = Objects.requireNonNull(personas, "personas");
    }

    @Override
    public AlcanceConsulta alcanceClientes(String sesion) {
        return alcance(sesion, TipoConsulta.CLIENTES);
    }

    @Override
    public AlcanceConsulta alcanceDistribuidores(String sesion) {
        return alcance(sesion, TipoConsulta.DISTRIBUIDORES);
    }

    @Override
    public AlcanceConsulta alcanceEmpleados(String sesion) {
        return alcance(sesion, TipoConsulta.EMPLEADOS);
    }

    private AlcanceConsulta alcance(String sesion, TipoConsulta tipo) {
        return protegido(() -> alcancePermiso(sesion, tipo).map(a -> a == AlcancePermiso.TODOS ? AlcanceConsulta.TODOS : AlcanceConsulta.PROPIO)
                .orElse(AlcanceConsulta.NINGUNO));
    }

    /** Traduce las fallas del dominio a {@link ConsultaRechazada}, que el controlador sí conoce (ADR-007). */
    private static <R> R protegido(Supplier<R> consulta) {
        try {
            return consulta.get();
        } catch (AccesoDenegado e) {
            throw new ConsultaRechazada(ConsultaRechazada.Motivo.SIN_PERMISO, e.getMessage());
        } catch (ErrorAccesoDatos e) {
            // @trace CU-CONS-00n/FE-2: «Error al conectar a la base de datos».
            throw new ConsultaRechazada(ConsultaRechazada.Motivo.ERROR_CONEXION_BD, e.getMessage());
        }
    }

    @Override
    public List<ResumenPersona> consultarClientes(String sesion, CriterioBusqueda criterio) {
        return protegido(() -> servicioReal.consultarClientes(sesion, limitar(sesion, TipoConsulta.CLIENTES, criterio)));
    }

    @Override
    public ResumenPersona consultarDetalleCliente(String sesion, Long idCliente) {
        return protegido(() -> {
            verificarAcceso(sesion, TipoConsulta.CLIENTES, idCliente);
            return servicioReal.consultarDetalleCliente(sesion, idCliente);
        });
    }

    @Override
    public List<ResumenPersona> consultarDistribuidores(String sesion, CriterioBusqueda criterio) {
        return protegido(() -> servicioReal.consultarDistribuidores(sesion,
                limitar(sesion, TipoConsulta.DISTRIBUIDORES, criterio)));
    }

    @Override
    public ResumenPersona consultarDetalleDistribuidor(String sesion, Long idDistribuidor) {
        return protegido(() -> {
            verificarAcceso(sesion, TipoConsulta.DISTRIBUIDORES, idDistribuidor);
            return servicioReal.consultarDetalleDistribuidor(sesion, idDistribuidor);
        });
    }

    @Override
    public List<ResumenPersona> consultarEmpleados(String sesion, CriterioBusqueda criterio) {
        return protegido(() -> servicioReal.consultarEmpleados(sesion, limitar(sesion, TipoConsulta.EMPLEADOS, criterio)));
    }

    @Override
    public ResumenPersona consultarDetalleEmpleado(String sesion, Long idEmpleado) {
        return protegido(() -> {
            verificarAcceso(sesion, TipoConsulta.EMPLEADOS, idEmpleado);
            return servicioReal.consultarDetalleEmpleado(sesion, idEmpleado);
        });
    }

    /** {@code verificarAcceso(sesion, codigo, null)} y, con alcance PROPIO, {@code criterio.setIdPropietario(...)}. */
    private CriterioBusqueda limitar(String sesion, TipoConsulta tipo, CriterioBusqueda criterio) {
        AlcancePermiso alcance = exigirPermiso(sesion, tipo);
        // @trace CU-CONS-00n/FA-1: alcance PROPIO → únicamente sus propios datos.
        return alcance == AlcancePermiso.PROPIO ? criterio.conPropietario(idEnSesion(sesion)) : criterio;
    }

    /** {@code verificarAcceso(sesion, codigo, id)}: con alcance PROPIO el registro debe ser el de la persona en sesión. */
    private void verificarAcceso(String sesion, TipoConsulta tipo, Long id) {
        if (exigirPermiso(sesion, tipo) == AlcancePermiso.PROPIO && !idEnSesion(sesion).equals(id)) {
            throw new AccesoDenegado(MENSAJE_PROPIO);
        }
    }

    private AlcancePermiso exigirPermiso(String sesion, TipoConsulta tipo) {
        return alcancePermiso(sesion, tipo).orElseThrow(() -> new AccesoDenegado(MENSAJE_SIN_PERMISO));
    }

    private Optional<AlcancePermiso> alcancePermiso(String sesion, TipoConsulta tipo) {
        return usuarios.buscarPorNombreUsuario(Objects.requireNonNullElse(sesion, ""))
                .flatMap(Usuario::rol).flatMap(r -> r.obtenerAlcance(tipo.codigoOperacion()));
    }

    private Long idEnSesion(String sesion) {
        return usuarios.buscarPorNombreUsuario(sesion).flatMap(personas::buscarPorCuenta).flatMap(p -> p.id())
                .orElseThrow(() -> new AccesoDenegado(MENSAJE_PROPIO));
    }
}
