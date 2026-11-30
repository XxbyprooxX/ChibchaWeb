package edu.udistrital.ChibchaWeb.dobles;

import edu.udistrital.ChibchaWeb.application.usecases.CatalogosPerfil;
import edu.udistrital.ChibchaWeb.domain.entities.AreaEmpleado;
import edu.udistrital.ChibchaWeb.domain.entities.CategoriaDistribuidor;
import edu.udistrital.ChibchaWeb.domain.entities.Cliente;
import edu.udistrital.ChibchaWeb.domain.entities.Distribuidor;
import edu.udistrital.ChibchaWeb.domain.entities.Empleado;
import edu.udistrital.ChibchaWeb.domain.entities.FranquiciaTarjeta;
import edu.udistrital.ChibchaWeb.domain.entities.NivelSoporte;
import edu.udistrital.ChibchaWeb.domain.entities.PeriodoPago;
import edu.udistrital.ChibchaWeb.domain.entities.Persona;
import edu.udistrital.ChibchaWeb.domain.entities.PlanHosting;
import edu.udistrital.ChibchaWeb.domain.entities.Rol;
import edu.udistrital.ChibchaWeb.domain.entities.SitioWeb;
import edu.udistrital.ChibchaWeb.domain.entities.TarjetaCredito;
import edu.udistrital.ChibchaWeb.domain.entities.TipoIdentificacion;
import edu.udistrital.ChibchaWeb.domain.entities.Usuario;
import edu.udistrital.ChibchaWeb.domain.exceptions.ErrorAccesoDatos;
import edu.udistrital.ChibchaWeb.domain.repositories.IRepositorioPersonas;
import edu.udistrital.ChibchaWeb.domain.repositories.IRepositorioUsuarios;
import edu.udistrital.ChibchaWeb.domain.valueobjects.Direccion;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/** Dobles en memoria de los Repository del dominio, con los catálogos de la GUI de demostración. */
public final class RepositoriosEnMemoria {
    public final List<TipoIdentificacion> tipos = List.of(
            new TipoIdentificacion(1L, "CC", "Cédula de ciudadanía", "\\d+", 6, 10),
            new TipoIdentificacion(2L, "NIT", "NIT", "\\d{9}(-\\d)?", 9, 11),
            new TipoIdentificacion(3L, "CE", "Cédula de extranjería", "[A-Za-z0-9]+", 6, 12));
    public final List<FranquiciaTarjeta> franquicias = List.of(
            new FranquiciaTarjeta(1L, "VISA", "VISA", List.of(13, 16, 19), 3, List.of("4")),
            new FranquiciaTarjeta(2L, "MASTERCARD", "MASTERCARD", List.of(16), 3, List.of("51", "52", "53", "54", "55")),
            new FranquiciaTarjeta(3L, "DINERS", "DINERS", List.of(14), 3, List.of("300", "36", "38")));
    public final List<AreaEmpleado> areas = List.of(
            new AreaEmpleado(1L, "FAC", "Facturación y Pagos", new Rol(1L, "EMPLEADO", "Empleado")),
            new AreaEmpleado(2L, "SOP", "Soporte Técnico", new Rol(2L, "SOPORTE", "Soporte")));
    public final List<NivelSoporte> niveles = List.of(new NivelSoporte(1L, "NIVEL_1", "Nivel 1", 1),
            new NivelSoporte(2L, "NIVEL_2", "Nivel 2", 2));
    public final List<CategoriaDistribuidor> categorias = List.of(
            new CategoriaDistribuidor(2L, "PREMIUM", "Premium", new BigDecimal("15"), 101, null),
            new CategoriaDistribuidor(1L, "BASICO", "Básico", new BigDecimal("10"), 0, 100));
    public final List<PlanHosting> planes = List.of(new PlanHosting(1L, "ORO", "Oro", new BigDecimal("45000")));
    public final List<PeriodoPago> periodos = List.of(new PeriodoPago(1L, "ANU", "Anual", 12, new BigDecimal("15")));

    private final List<Persona> personasGuardadas = new ArrayList<>();
    private boolean sinConexion;

    private RepositoriosEnMemoria() {
    }

    public static RepositoriosEnMemoria conCatalogos() {
        return new RepositoriosEnMemoria();
    }

    public void simularFallaDeConexion() {
        sinConexion = true;
    }

    /** Guarda un cliente completo (dirección, sitio y tarjeta) con su cuenta. */
    public Cliente registrarCliente(Long id, String codigoTipo, String identificacion, String correo, String usuario) {
        Cliente c = new Cliente(id, porCodigo(tipos, codigoTipo).orElseThrow(), identificacion, "Ana Pérez", correo,
                "3001112233", new Direccion("Cra 7 # 40-62", "Bogotá", "Cundinamarca", "Colombia", ""),
                new Usuario(id, usuario));
        c.agregarSitio(new SitioWeb(id, "ana.co", planes.get(0), periodos.get(0), true));
        c.agregarTarjeta(new TarjetaCredito(id, "4111111111111111", "ANA PEREZ", 12, 2029, franquicias.get(0)));
        personasGuardadas.add(c);
        return c;
    }

    public Empleado registrarEmpleado(Long id, String identificacion, String correo, String usuario, String codigo) {
        Empleado e = new Empleado(id, tipos.get(0), identificacion, "Pedro Ruiz", correo, "3001112233", null,
                new Usuario(id, usuario), codigo, areas.get(0), null);
        personasGuardadas.add(e);
        return e;
    }

    public Distribuidor registrarDistribuidor(Long id, String nit, String correo, String usuario, String codigo) {
        Distribuidor d = new Distribuidor(id, tipos.get(1), nit, "Redes S.A.S.", correo, "3001112233", null,
                new Usuario(id, usuario), codigo, categorias.get(1));
        personasGuardadas.add(d);
        return d;
    }

    /** Catálogos sin categorías de distribuidor activas (configuración incompleta). */
    public CatalogosPerfil catalogosSinCategorias() {
        CatalogosPerfil c = catalogos();
        return new CatalogosPerfil(c.tiposIdentificacion(), c.franquicias(), c.areas(), c.niveles(), List::of,
                c.planes(), c.periodos());
    }

    public CatalogosPerfil catalogos() {
        return new CatalogosPerfil(c -> porCodigo(tipos, c), c -> porCodigo(franquicias, c), c -> porCodigo(areas, c),
                n -> niveles.stream().filter(x -> x.numero() == n).findFirst(), () -> categorias,
                c -> porCodigo(planes, c), c -> porCodigo(periodos, c));
    }

    public IRepositorioPersonas personas() {
        return new IRepositorioPersonas() {
            @Override
            public Optional<Persona> buscarPorId(Long id) {
                conectar();
                return personasGuardadas.stream().filter(p -> p.id().filter(id::equals).isPresent()).findFirst();
            }

            @Override
            public boolean existeIdentificacion(String codigoTipo, String identificacion) {
                conectar();
                return personasGuardadas.stream().anyMatch(p -> p.tieneIdentificacion(codigoTipo, identificacion));
            }

            @Override
            public boolean existeCorreo(String correo) {
                conectar();
                return personasGuardadas.stream().anyMatch(p -> p.tieneCorreo(correo));
            }

            @Override
            public boolean existeCodigoEmpleado(String codigo) {
                conectar();
                return personasGuardadas.stream().anyMatch(p -> p instanceof Empleado e && e.tieneCodigoEmpleado(codigo));
            }

            @Override
            public boolean existeCodigoDistribuidor(String codigo) {
                conectar();
                return personasGuardadas.stream().anyMatch(p -> p instanceof Distribuidor d && d.tieneCodigoDistribuidor(codigo));
            }
        };
    }

    public IRepositorioUsuarios usuarios() {
        return nombre -> {
            conectar();
            return personasGuardadas.stream().anyMatch(p -> p.tieneNombreUsuario(nombre));
        };
    }

    private void conectar() {
        if (sinConexion) {
            throw new ErrorAccesoDatos("No fue posible establecer conexión con la base de datos.");
        }
    }

    private static <T extends edu.udistrital.ChibchaWeb.domain.entities.CatalogoBase> Optional<T> porCodigo(List<T> lista, String codigo) {
        return lista.stream().filter(x -> x.tieneCodigo(codigo)).findFirst();
    }
}
