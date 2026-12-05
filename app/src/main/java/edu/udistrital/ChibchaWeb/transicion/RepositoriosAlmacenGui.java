package edu.udistrital.ChibchaWeb.transicion;

import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.CatalogosPerfil;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.AreaEmpleado;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.CategoriaDistribuidor;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Cliente;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Distribuidor;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Empleado;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.FranquiciaTarjeta;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.NivelSoporte;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Pagador;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.PeriodoPago;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Persona;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.PlanHosting;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Rol;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TarjetaCredito;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TipoIdentificacion;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TokenSeguridad;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Usuario;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.ErrorAccesoDatos;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.AlcancePermiso;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.EstadoCuenta;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.ModuloSistema;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.ParametroSistema;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.PermisoSimple;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioParametros;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioPersonas;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioUsuarios;
import edu.udistrital.ChibchaWeb.modelo.dominio.valueobjects.Direccion;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.AlmacenDatos;
import edu.udistrital.ChibchaWeb.vista.navegacion.Rutas;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Modulo;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ServicioAutenticacion;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ServicioVerificacionCorreo;

import java.util.Arrays;
import java.util.Map;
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
    /**
     * Clave que ACC-003 dejó en una cuenta de la GUI, con su sal (la GUI no tiene campo sal; sus hashes son sin sal).
     * La sal solo vale mientras la GUI conserve ese mismo hash: si una pantalla simulada vuelve a cambiar la clave, se
     * usa sal vacía otra vez.
     */
    private final Map<String, ClaveConSal> clavesNuevas = new java.util.concurrent.ConcurrentHashMap<>();
    /** Tokens de las cuentas que solo están en la GUI (la GUI no los guarda): enlaces de ACC-003. */
    private final Map<String, List<TokenSeguridad>> tokensGui = new java.util.concurrent.ConcurrentHashMap<>();

    private record ClaveConSal(String hash, String sal) {
    }

    /** Se avisa cuando el espejo crea en la GUI la copia de una cuenta guardada en PostgreSQL (ACC-004, EMP-002). */
    private java.util.function.Consumer<edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Usuario> alCopiarCuenta =
            u -> { };

    public RepositoriosAlmacenGui(AlmacenDatos almacen) {
        this.almacen = almacen;
    }

    public void alCopiarCuenta(java.util.function.Consumer<edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Usuario> aviso) {
        this.alCopiarCuenta = java.util.Objects.requireNonNull(aviso, "aviso");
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
            public Optional<Persona> buscarPorCuenta(Usuario usuario) {
                // El admin sembrado es un Empleado sin área (discrepancia "Administrador"): el dominio exige área [1]
                // y no se puede reconstruir; se devuelve vacío y el servicio usa el nombre de usuario.
                return conectado(() -> almacen.todasLasPersonas().stream()
                        .filter(p -> p.getNombreUsuario().equalsIgnoreCase(usuario.nombreUsuario()))
                        .filter(p -> !(p instanceof edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Empleado e && e.getArea() == null))
                        .findFirst().map(RepositoriosAlmacenGui.this::persona));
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

            @Override
            public <T extends Persona> List<T> listarPorTipo(Class<T> tipo) {
                return conectado(() -> almacen.todasLasPersonas().stream()
                        .filter(p -> !(p instanceof edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Empleado e && e.getArea() == null))
                        .map(RepositoriosAlmacenGui.this::persona).filter(tipo::isInstance).map(tipo::cast).toList());
            }

            /** Quita de la GUI la persona dueña de esa cuenta y su cuenta (EMP-004). */
            @Override
            public void eliminar(Persona persona) {
                conectado(() -> {
                    cuentaGui(persona.cuenta().nombreUsuario()).ifPresent(u -> {
                        almacen.empleados.remove(u.getPersona());
                        almacen.clientes.remove(u.getPersona());
                        almacen.distribuidores.remove(u.getPersona());
                        almacen.usuarios.remove(u);
                    });
                    return null;
                });
            }

            /**
             * Espejo de transición (plan de ACC-004): copia en la memoria de la GUI la persona que ya se guardó en
             * PostgreSQL, para que las pantallas aún simuladas y la sesión de la GUI la vean. Avisa de la cuenta copiada
             * para que la transición le tome la foto de su hash ({@link #alCopiarCuenta}).
             */
            @Override
            public void guardar(Persona persona) {
                conectado(() -> {
                    if (cuentaGui(persona.cuenta().nombreUsuario()).isEmpty()) {
                        new EspejoPersonaGui(almacen).copiar(persona);
                        cuentaGui(persona.cuenta().nombreUsuario()).ifPresent(alCopiarCuenta);
                    }
                    return null;
                });
            }
        };
    }

    public IRepositorioUsuarios usuarios() {
        return new IRepositorioUsuarios() {
            @Override
            public boolean existeNombreUsuario(String nombre) {
                return conectado(() -> cuentaGui(nombre).isPresent());
            }

            /** La GUI guarda SHA-256 de la clave sin sal: con sal vacía el hash del dominio coincide (plan ACC-002). */
            @Override
            public Optional<Usuario> buscarPorNombreUsuario(String nombre) {
                return conectado(() -> cuentaGui(nombre).map(u -> {
                    String clave = u.getNombreUsuario().toLowerCase();
                    Usuario cuenta = new Usuario(u.getId(), u.getNombreUsuario(), u.getHashCredencial(),
                            salDe(clave, u.getHashCredencial()), rol(u.getRol()),
                            EstadoCuenta.valueOf(u.getEstadoCuenta().name()), u.getIntentosFallidos(),
                            u.getFechaUltimoAcceso());
                    tokensGui.getOrDefault(clave, List.of()).forEach(cuenta::restaurarToken);
                    return cuenta;
                }));
            }

            private String salDe(String clave, String hashGui) {
                ClaveConSal nueva = clavesNuevas.get(clave);
                return nueva != null && nueva.hash().equals(hashGui) ? nueva.sal() : "";
            }

            /** Cuenta de la persona de la GUI con ese correo (ACC-003). */
            @Override
            public Optional<Usuario> buscarPorCorreo(String correo) {
                return conectado(() -> almacen.todasLasPersonas().stream()
                        .filter(p -> p.getCorreo() != null && p.getCorreo().equalsIgnoreCase(correo))
                        .map(p -> p.getNombreUsuario()).findFirst())
                        .flatMap(this::buscarPorNombreUsuario);
            }

            /** Escribe en la cuenta de la GUI los intentos, el estado, el último acceso, la clave y sus tokens. */
            @Override
            public void guardar(Usuario usuario) {
                conectado(() -> {
                    cuentaGui(usuario.nombreUsuario()).ifPresent(u -> {
                        String clave = usuario.nombreUsuario().toLowerCase();
                        if (!usuario.hashCredencial().equals(u.getHashCredencial())) {
                            // ACC-003 cambió la clave: hash y sal nuevos.
                            u.setHashCredencial(usuario.hashCredencial());
                            clavesNuevas.put(clave, new ClaveConSal(usuario.hashCredencial(), usuario.sal()));
                        }
                        tokensGui.put(clave, usuario.tokens());
                        u.setIntentosFallidos(usuario.intentosFallidos());
                        u.setEstadoCuenta(edu.udistrital.ChibchaWeb.controlador.simulado.modelo.EstadoCuenta
                                .valueOf(usuario.estadoCuenta().name()));
                        usuario.fechaUltimoAcceso().ifPresent(u::setFechaUltimoAcceso);
                    });
                    return null;
                });
            }
        };
    }

    /** Vigencia del código que anunciaba la GUI presentada ("Vence en 10 minutos"). */
    private static final int VIGENCIA_CODIGO_GUI_MINUTOS = 10;

    /** Algoritmo inicial del archivo de contingencia de ACC-004 (plan v16, punto 4.2). */
    static final String ALGORITMO_CONTINGENCIA_INICIAL = "AES_GCM";

    /** Umbrales de la empresa con los valores de la GUI presentada (ACC-002 y ACC-006) y el algoritmo de contingencia. */
    static final java.util.Map<String, String> PARAMETROS_GUI = java.util.Map.of(
            ParametroSistema.MAX_INTENTOS_SESION, String.valueOf(ServicioAutenticacion.MAX_INTENTOS),
            ParametroSistema.MAX_ENVIOS_CODIGO, String.valueOf(ServicioVerificacionCorreo.MAX_ENVIOS),
            ParametroSistema.MAX_INTENTOS_CODIGO, String.valueOf(ServicioVerificacionCorreo.MAX_INTENTOS),
            ParametroSistema.VIGENCIA_TOKEN_MINUTOS, String.valueOf(VIGENCIA_CODIGO_GUI_MINUTOS),
            ParametroSistema.ROL_CLIENTE, edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Rol.CLIENTE.name(),
            ParametroSistema.ROL_DISTRIBUIDOR, edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Rol.DISTRIBUIDOR.name(),
            ParametroSistema.ALGORITMO_CONTINGENCIA, ALGORITMO_CONTINGENCIA_INICIAL);

    /** Parámetros de la empresa; el máximo de intentos es el mismo de la GUI heredada. */
    public IRepositorioParametros parametros() {
        return codigo -> conectado(() -> Optional.ofNullable(PARAMETROS_GUI.get(codigo))
                .map(valor -> new ParametroSistema(null, codigo, codigo, valor)));
    }

    /** Cuenta exacta por nombre de usuario (el modelo busca por Usuario/Nickname, no por correo). */
    private Optional<edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Usuario> cuentaGui(String nombre) {
        return almacen.usuarios.stream().filter(u -> u.getNombreUsuario().equalsIgnoreCase(nombre)).findFirst();
    }

    /** Caso de uso "Gestionar ..." que agrupa cada módulo (casoDeUsoGestion del modelo). */
    static final Map<Modulo, String> GESTION = Map.of(Modulo.CLIENTES, "CLI-001", Modulo.EMPLEADOS, "EMP-001",
            Modulo.DISTRIBUIDORES, "DIST-001", Modulo.CONSULTAS, "CONS-001", Modulo.PAGOS, "PAG-001",
            Modulo.DOMINIOS, "DOM-001", Modulo.SOPORTE, "TCK-001", Modulo.MIGRACION, "MIG-001");

    /**
     * Rol del dominio con sus permisos sembrados desde la tabla rol → módulos de la GUI (Modulo.permite), para que
     * cada usuario vea lo mismo que antes. Inicio no es un módulo del modelo: la GUI lo muestra siempre.
     */
    private edu.udistrital.ChibchaWeb.modelo.dominio.entities.Rol rol(edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Rol r) {
        var rol = new edu.udistrital.ChibchaWeb.modelo.dominio.entities.Rol(null, r.name(), r.getEtiqueta());
        for (Modulo m : Modulo.values()) {
            if (m != Modulo.INICIO && m.permite(r)) {
                ModuloSistema modulo = new ModuloSistema(null, m.name(), m.getTitulo(), m.ordinal(), Rutas.rutaDe(m), GESTION.get(m));
                rol.agregarPermiso(new PermisoSimple(null, "GESTIONAR_" + m.name(), m.getTitulo(), modulo, GESTION.get(m)),
                        AlcancePermiso.TODOS);
            }
        }
        return rol;
    }

    // ------------------------------------------------------------ conversión GUI → dominio
    private Persona persona(edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Persona p) {
        TipoIdentificacion tipo = tipo(p.getTipoIdentificacion());
        Usuario cuenta = new Usuario(p.getId(), p.getNombreUsuario());
        var d = p.getDireccion();
        Direccion direccion = d == null ? null
                : new Direccion(d.getLinea(), d.getCiudad(), d.getDepartamento(), d.getPais(), d.getCodigoPostal());
        Persona resultado = switch (p) {
            case edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Cliente c -> new Cliente(c.getId(), tipo,
                    c.getIdentificacion(), c.getNombreCompleto(), c.getCorreo(), c.getTelefono(), direccion, cuenta);
            case edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Empleado e -> new Empleado(e.getId(), tipo,
                    e.getIdentificacion(), e.getNombreCompleto(), e.getCorreo(), e.getTelefono(), direccion, cuenta,
                    e.getCodigoEmpleado(), area(e.getArea()), e.getNivelSoporte() == null ? null : nivel(e.getNivelSoporte()));
            case edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Distribuidor ds -> new Distribuidor(ds.getId(), tipo,
                    ds.getIdentificacion(), ds.getNombreCompleto(), ds.getCorreo(), ds.getTelefono(), direccion, cuenta,
                    ds.getCodigoDistribuidor(), categoria(ds.getCategoria()));
            default -> throw new IllegalStateException("Tipo de persona desconocido: " + p.getClass());
        };
        if (resultado instanceof Pagador pagador && p instanceof edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Pagador origen) {
            origen.getTarjetas().forEach(t -> pagador.restaurarTarjeta(new TarjetaCredito(t.getId(), t.getNumero(),
                    t.getNombreTitular(), t.getMesVencimiento(), t.getAnioVencimiento(), franquicia(t.getFranquicia()),
                    t.isPredeterminada())));
        }
        return resultado;
    }

    private TipoIdentificacion tipo(edu.udistrital.ChibchaWeb.controlador.simulado.modelo.TipoIdentificacion t) {
        return new TipoIdentificacion(null, t.getCodigo(), t.getNombre(), t.getPatronFormato(), t.getLongitudMinima(), t.getLongitudMaxima());
    }

    private FranquiciaTarjeta franquicia(edu.udistrital.ChibchaWeb.controlador.simulado.modelo.FranquiciaTarjeta f) {
        return new FranquiciaTarjeta(null, f.getCodigo(), f.getNombre(), Arrays.stream(f.getLongitudesNumero()).boxed().toList(),
                f.getLongitudCodigoSeguridad(), List.of(f.getPrefijos()));
    }

    private AreaEmpleado area(edu.udistrital.ChibchaWeb.controlador.simulado.modelo.AreaEmpleado a) {
        return new AreaEmpleado(null, a.getCodigo(), a.getNombre(), new Rol(null, a.getRolAsociado().name(), a.getRolAsociado().getEtiqueta()));
    }

    private NivelSoporte nivel(edu.udistrital.ChibchaWeb.controlador.simulado.modelo.NivelSoporte n) {
        return new NivelSoporte(null, n.getCodigo(), n.getNombre(), n.getNumero());
    }

    private CategoriaDistribuidor categoria(edu.udistrital.ChibchaWeb.controlador.simulado.modelo.CategoriaDistribuidor c) {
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
