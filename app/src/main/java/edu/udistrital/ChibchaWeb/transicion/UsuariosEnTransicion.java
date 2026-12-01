package edu.udistrital.ChibchaWeb.transicion;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Usuario;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioUsuarios;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.AlmacenDatos;

import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Cuentas durante la transición (plan de ACC-004, Q1 = a). PostgreSQL guarda las cuentas de los CU migrados, pero
 * las pantallas aún simuladas crean, cambian la clave o eliminan cuentas en la memoria de la GUI. Al arrancar, toda
 * cuenta de PostgreSQL tiene copia en la GUI ({@link CopiaInicialEnLaGui}) y aquí se toma una foto del hash que tenía
 * cada cuenta de la GUI. La foto se guarda por objeto de cuenta (no por nombre), así un cambio de nombre de usuario de
 * CLI-002 no la pierde; y una cuenta creada después de arrancar (ACC-004) recibe su foto la primera vez que su hash de
 * la GUI coincide con el de PostgreSQL. Por eso:
 * <ul>
 *   <li>si la cuenta ya no está en la GUI, se eliminó en una pantalla simulada y no puede entrar;</li>
 *   <li>si no está en PostgreSQL, o su hash de la GUI cambió desde la foto (y no es el de PostgreSQL), una pantalla
 *   simulada la creó o le cambió la clave, y se usa la cuenta de la GUI;</li>
 *   <li>en otro caso se usa la cuenta de PostgreSQL.</li>
 * </ul>
 * Se retira cuando migren los CU que escriben cuentas (CLI, EMP, DIST). ACC-003 ya escribe la clave y sus enlaces
 * en PostgreSQL.
 *
 * @trace CU-ACC-002 CU-ACC-003 CU-ACC-004 CU-CLI-002
 */
public final class UsuariosEnTransicion implements IRepositorioUsuarios {
    private final IRepositorioUsuarios postgres;
    private final IRepositorioUsuarios gui;
    private final AlmacenDatos almacen;
    private final Set<String> desdePostgres = ConcurrentHashMap.newKeySet();
    /** Foto del hash de cada cuenta de la GUI, por identidad del objeto de cuenta. */
    private final Map<edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Usuario, String> hashAlArrancar =
            java.util.Collections.synchronizedMap(new java.util.IdentityHashMap<>());

    public UsuariosEnTransicion(IRepositorioUsuarios postgres, IRepositorioUsuarios gui, AlmacenDatos almacen) {
        this.postgres = Objects.requireNonNull(postgres, "postgres");
        this.gui = Objects.requireNonNull(gui, "gui");
        this.almacen = Objects.requireNonNull(almacen, "almacen");
        almacen.usuarios.forEach(u -> hashAlArrancar.put(u, u.getHashCredencial()));
    }

    /**
     * Foto del hash de una cuenta que el espejo acaba de copiar desde PostgreSQL (ACC-004, EMP-002): así, si después se
     * cambia la clave en PostgreSQL (CLI-002, EMP-003) antes del primer inicio de sesión, la cuenta se sigue
     * resolviendo por PostgreSQL.
     */
    public void tomarFoto(edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Usuario cuentaGui) {
        hashAlArrancar.putIfAbsent(cuentaGui, cuentaGui.getHashCredencial());
    }

    @Override
    public boolean existeNombreUsuario(String nombreUsuario) {
        return postgres.existeNombreUsuario(nombreUsuario) || gui.existeNombreUsuario(nombreUsuario);
    }

    @Override
    public Optional<Usuario> buscarPorNombreUsuario(String nombreUsuario) {
        String clave = clave(nombreUsuario);
        desdePostgres.remove(clave);
        var cuentaGui = almacen.usuarios.stream().filter(u -> u.getNombreUsuario().equalsIgnoreCase(nombreUsuario)).findFirst();
        if (cuentaGui.isEmpty()) {
            return Optional.empty();
        }
        Optional<Usuario> cuentaPostgres = postgres.buscarPorNombreUsuario(nombreUsuario);
        String hashGui = cuentaGui.get().getHashCredencial();
        boolean igualAPostgres = cuentaPostgres.map(c -> c.hashCredencial().equals(hashGui)).orElse(false);
        if (igualAPostgres) {
            hashAlArrancar.putIfAbsent(cuentaGui.get(), hashGui);
        }
        boolean sinCambiosEnLaGui = hashGui.equals(hashAlArrancar.get(cuentaGui.get())) || igualAPostgres;
        if (cuentaPostgres.isPresent() && sinCambiosEnLaGui) {
            desdePostgres.add(clave);
            return cuentaPostgres;
        }
        return gui.buscarPorNombreUsuario(nombreUsuario);
    }

    /** Por correo en los dos almacenes; la cuenta se resuelve con las mismas reglas que por nombre de usuario. */
    @Override
    public Optional<Usuario> buscarPorCorreo(String correo) {
        return postgres.buscarPorCorreo(correo).or(() -> gui.buscarPorCorreo(correo))
                .flatMap(c -> buscarPorNombreUsuario(c.nombreUsuario()));
    }

    /**
     * Cuenta de PostgreSQL: se guarda ahí (intentos, estado, acceso, credencial y tokens) y en la copia de la GUI solo
     * intentos, estado y acceso, para que las pantallas aún simuladas (consultas, detalle de persona) los vean al día
     * sin recibir un hash con sal que no saben comprobar. Cuenta de la GUI: se guarda entera en la GUI.
     */
    @Override
    public void guardar(Usuario usuario) {
        if (!desdePostgres.contains(clave(usuario.nombreUsuario()))) {
            gui.guardar(usuario);
            return;
        }
        postgres.guardar(usuario);
        gui.buscarPorNombreUsuario(usuario.nombreUsuario()).ifPresent(copia -> gui.guardar(new Usuario(
                copia.id().orElse(null), copia.nombreUsuario(), copia.hashCredencial(), copia.sal(),
                copia.rol().orElseThrow(), usuario.estadoCuenta(), usuario.intentosFallidos(),
                usuario.fechaUltimoAcceso().orElse(null))));
    }

    private static String clave(String nombreUsuario) {
        return nombreUsuario == null ? "" : nombreUsuario.trim().toLowerCase(Locale.ROOT);
    }
}
