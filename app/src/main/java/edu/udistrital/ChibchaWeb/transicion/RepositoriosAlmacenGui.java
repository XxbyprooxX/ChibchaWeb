package edu.udistrital.ChibchaWeb.transicion;

import edu.udistrital.ChibchaWeb.application.usecases.CatalogosPerfil;
import edu.udistrital.ChibchaWeb.domain.entities.AreaEmpleado;
import edu.udistrital.ChibchaWeb.domain.entities.CategoriaDistribuidor;
import edu.udistrital.ChibchaWeb.domain.entities.Cliente;
import edu.udistrital.ChibchaWeb.domain.entities.Distribuidor;
import edu.udistrital.ChibchaWeb.domain.entities.Empleado;
import edu.udistrital.ChibchaWeb.domain.entities.FranquiciaTarjeta;
import edu.udistrital.ChibchaWeb.domain.entities.NivelSoporte;
import edu.udistrital.ChibchaWeb.domain.entities.Pagador;
import edu.udistrital.ChibchaWeb.domain.entities.PeriodoPago;
import edu.udistrital.ChibchaWeb.domain.entities.Persona;
import edu.udistrital.ChibchaWeb.domain.entities.PlanHosting;
import edu.udistrital.ChibchaWeb.domain.entities.Rol;
import edu.udistrital.ChibchaWeb.domain.entities.TarjetaCredito;
import edu.udistrital.ChibchaWeb.domain.entities.TipoIdentificacion;
import edu.udistrital.ChibchaWeb.domain.entities.Usuario;
import edu.udistrital.ChibchaWeb.domain.exceptions.ErrorAccesoDatos;
import edu.udistrital.ChibchaWeb.domain.repositories.IRepositorioPersonas;
import edu.udistrital.ChibchaWeb.domain.repositories.IRepositorioUsuarios;
import edu.udistrital.ChibchaWeb.domain.valueobjects.Direccion;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.AlmacenDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionBaseDatos;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

/**
 * PUENTE TRANSITORIO (ADR-003, decisión 1 del plan de CU-ACC-005): implementa los Repository del dominio sobre el
 * almacén en memoria de la GUI heredada, que mientras dura la migración hace el papel de la base de datos. Así el
 * orden de capas ya es el definitivo (ADR-005) y los perfiles que todavía crean los servicios simulados se ven al
 * buscar duplicados. Vive junto al composition root porque necesita ver el almacén de la GUI y el dominio; se elimina
 * cuando migren ACC-004, EMP-002 y DIST-002 y {@code App} pase a los repositorios JPA.
 *
 * @trace CU-ACC-005
 */
public final class RepositoriosAlmacenGui {
    private final AlmacenDatos almacen;

    public RepositoriosAlmacenGui(AlmacenDatos almacen) {
        this.almacen = almacen;
    }

    public CatalogosPerfil catalogos() {
        return new CatalogosPerfil(
                c -> conectado(() -> almacen.tiposIdentificacion.stream().filter(t -> t.getCodigo().equalsIgnoreCase(c)).findFirst().map(this::tipo)),
                c -> conectado(() -> almacen.franquicias.stream().filter(f -> f.getCodigo().equalsIgnoreCase(c)).findFirst().map(this::franquicia)),
                c -> conectado(() -> almacen.areas.stream().filter(a -> a.getCodigo().equalsIgnoreCase(c)).findFirst().map(this::area)),
                n -> conectado(() -> almacen.niveles.stream().filter(x -> x.getNumero() == n).findFirst().map(this::nivel)),
                () -> conectado(() -> almacen.categorias.stream().map(this::categoria).toList()),
                c -> conectado(() -> almacen.planes.stream().filter(p -> p.getCodigo().equalsIgnoreCase(c)).findFirst()
                        .map(p -> new PlanHosting(null, p.getCodigo(), p.getNombre(), p.getPrecioMensual()))),
                c -> conectado(() -> almacen.periodos.stream().filter(p -> p.getCodigo().equalsIgnoreCase(c)).findFirst()
                        .map(p -> new PeriodoPago(null, p.getCodigo(), p.getNombre(), p.getNumeroMeses(), p.getPorcentajeDescuento()))));
    }

    public IRepositorioPersonas personas() {
        return new IRepositorioPersonas() {
            @Override
            public Optional<Persona> buscarPorId(Long id) {
                return conectado(() -> almacen.todasLasPersonas().stream().filter(p -> p.getId() == id).findFirst()
                        .map(RepositoriosAlmacenGui.this::persona));
            }

            @Override
            public boolean existeIdentificacion(String codigoTipo, String identificacion) {
                return conectado(() -> almacen.todasLasPersonas().stream().anyMatch(p ->
                        p.getTipoIdentificacion().getCodigo().equalsIgnoreCase(codigoTipo)
                                && p.getIdentificacion().equalsIgnoreCase(identificacion)));
            }

            @Override
            public boolean existeCorreo(String correo) {
                return conectado(() -> almacen.todasLasPersonas().stream().anyMatch(p -> p.getCorreo().equalsIgnoreCase(correo)));
            }

            @Override
            public boolean existeCodigoEmpleado(String codigo) {
                return conectado(() -> almacen.empleados.stream().anyMatch(e -> e.getCodigoEmpleado().equalsIgnoreCase(codigo)));
            }

            @Override
            public boolean existeCodigoDistribuidor(String codigo) {
                return conectado(() -> almacen.distribuidores.stream().anyMatch(d -> d.getCodigoDistribuidor().equalsIgnoreCase(codigo)));
            }
        };
    }

    public IRepositorioUsuarios usuarios() {
        return nombre -> conectado(() -> almacen.usuarios.stream().anyMatch(u -> u.getNombreUsuario().equalsIgnoreCase(nombre)));
    }

    // ------------------------------------------------------------ conversión GUI → dominio
    private Persona persona(edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Persona p) {
        TipoIdentificacion tipo = tipo(p.getTipoIdentificacion());
        Usuario cuenta = new Usuario(p.getId(), p.getNombreUsuario());
        var d = p.getDireccion();
        Direccion direccion = d == null ? null
                : new Direccion(d.getLinea(), d.getCiudad(), d.getDepartamento(), d.getPais(), d.getCodigoPostal());
        Persona resultado = switch (p) {
            case edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Cliente c -> new Cliente(c.getId(), tipo,
                    c.getIdentificacion(), c.getNombreCompleto(), c.getCorreo(), c.getTelefono(), direccion, cuenta);
            case edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Empleado e -> new Empleado(e.getId(), tipo,
                    e.getIdentificacion(), e.getNombreCompleto(), e.getCorreo(), e.getTelefono(), direccion, cuenta,
                    e.getCodigoEmpleado(), area(e.getArea()), e.getNivelSoporte() == null ? null : nivel(e.getNivelSoporte()));
            case edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Distribuidor ds -> new Distribuidor(ds.getId(), tipo,
                    ds.getIdentificacion(), ds.getNombreCompleto(), ds.getCorreo(), ds.getTelefono(), direccion, cuenta,
                    ds.getCodigoDistribuidor(), categoria(ds.getCategoria()));
            default -> throw new IllegalStateException("Tipo de persona desconocido: " + p.getClass());
        };
        if (resultado instanceof Pagador pagador && p instanceof edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Pagador origen) {
            origen.getTarjetas().forEach(t -> pagador.restaurarTarjeta(new TarjetaCredito(t.getId(), t.getNumero(),
                    t.getNombreTitular(), t.getMesVencimiento(), t.getAnioVencimiento(), franquicia(t.getFranquicia()),
                    t.isPredeterminada())));
        }
        return resultado;
    }

    private TipoIdentificacion tipo(edu.udistrital.ChibchaWeb.presentation.simulado.modelo.TipoIdentificacion t) {
        return new TipoIdentificacion(null, t.getCodigo(), t.getNombre(), t.getPatronFormato(), t.getLongitudMinima(), t.getLongitudMaxima());
    }

    private FranquiciaTarjeta franquicia(edu.udistrital.ChibchaWeb.presentation.simulado.modelo.FranquiciaTarjeta f) {
        return new FranquiciaTarjeta(null, f.getCodigo(), f.getNombre(), Arrays.stream(f.getLongitudesNumero()).boxed().toList(),
                f.getLongitudCodigoSeguridad(), List.of(f.getPrefijos()));
    }

    private AreaEmpleado area(edu.udistrital.ChibchaWeb.presentation.simulado.modelo.AreaEmpleado a) {
        return new AreaEmpleado(null, a.getCodigo(), a.getNombre(), new Rol(null, a.getRolAsociado().name(), a.getRolAsociado().getEtiqueta()));
    }

    private NivelSoporte nivel(edu.udistrital.ChibchaWeb.presentation.simulado.modelo.NivelSoporte n) {
        return new NivelSoporte(null, n.getCodigo(), n.getNombre(), n.getNumero());
    }

    private CategoriaDistribuidor categoria(edu.udistrital.ChibchaWeb.presentation.simulado.modelo.CategoriaDistribuidor c) {
        Integer maximo = c.getVentasActivasMaximas() == Integer.MAX_VALUE ? null : c.getVentasActivasMaximas();
        return new CategoriaDistribuidor(null, c.getCodigo(), c.getNombre(), c.getPorcentajeComision(), c.getVentasActivasMinimas(), maximo);
    }

    /** Toda lectura pasa por la "conexión" del almacén, que la GUI puede hacer fallar (-Dchibchaweb.simularErrorBD). */
    private <T> T conectado(java.util.function.Supplier<T> lectura) {
        try {
            almacen.verificarConexion();
        } catch (ExcepcionBaseDatos e) {
            throw new ErrorAccesoDatos(e.getMessage(), e);
        }
        return lectura.get();
    }
}
