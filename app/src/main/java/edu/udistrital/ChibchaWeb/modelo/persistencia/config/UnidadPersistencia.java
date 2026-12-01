package edu.udistrital.ChibchaWeb.modelo.persistencia.config;

import edu.udistrital.ChibchaWeb.modelo.persistencia.entidades.*;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.PersistenceConfiguration;

import java.util.Map;
import java.util.Optional;

/**
 * Crea la EntityManagerFactory de JPA/Hibernate para PostgreSQL (ADR-001). La conexión se toma de variables de entorno
 * con los valores de desarrollo de {@code chibchaweb-db} por defecto, para no escribir credenciales en el código.
 *
 * @trace CU-ACC-005
 */
public final class UnidadPersistencia {
    public static final String URL = "CHIBCHAWEB_DB_URL";
    public static final String USUARIO = "CHIBCHAWEB_DB_USUARIO";
    public static final String CLAVE = "CHIBCHAWEB_DB_CLAVE";

    private static final String URL_DESARROLLO = "jdbc:postgresql://localhost:5432/chibchaweb";
    private static final String USUARIO_DESARROLLO = "chibcha";

    /**
     * Avisos de arranque de Hibernate (versión, «built-in connection pool», «No JTA platform»): son informativos, pero
     * NetBeans los muestra en rojo. Se silencian aquí, antes de crear cualquier EntityManagerFactory, para que no
     * dependa de por dónde se arranque la app. La referencia estática evita que JUL descarte el nivel.
     */
    private static final java.util.logging.Logger REGISTRO_HIBERNATE = java.util.logging.Logger.getLogger("org.hibernate");

    static {
        REGISTRO_HIBERNATE.setLevel(java.util.logging.Level.SEVERE);
    }

    private UnidadPersistencia() {
    }

    /**
     * @param esquema   esquema de PostgreSQL donde viven las tablas
     * @param generacion acción de generación del esquema de Jakarta Persistence ("none", "create", "drop-and-create"…)
     */
    public static EntityManagerFactory crear(String esquema, String generacion) {
        PersistenceConfiguration configuracion = new PersistenceConfiguration("chibchaweb")
                .managedClass(RolJpa.class).managedClass(TipoIdentificacionJpa.class)
                .managedClass(FranquiciaTarjetaJpa.class).managedClass(AreaEmpleadoJpa.class)
                .managedClass(NivelSoporteJpa.class).managedClass(CategoriaDistribuidorJpa.class)
                .managedClass(PlanHostingJpa.class).managedClass(PeriodoPagoJpa.class)
                .managedClass(UsuarioJpa.class).managedClass(PersonaJpa.class).managedClass(ClienteJpa.class)
                .managedClass(EmpleadoJpa.class).managedClass(DistribuidorJpa.class)
                .managedClass(TarjetaCreditoJpa.class).managedClass(SitioWebJpa.class)
                .managedClass(ModuloSistemaJpa.class).managedClass(PermisoJpa.class)
                .managedClass(AsignacionPermisoJpa.class).managedClass(ParametroSistemaJpa.class)
                .managedClass(TokenSeguridadJpa.class).managedClass(SolicitudEliminacionJpa.class)
                .managedClass(DominioJpa.class).managedClass(SolicitudDominioJpa.class)
                .managedClass(OpcionDominioJpa.class).managedClass(CargoJpa.class)
                .managedClass(TicketJpa.class)
                .property(PersistenceConfiguration.JDBC_URL, entorno(URL, URL_DESARROLLO))
                .property(PersistenceConfiguration.JDBC_USER, entorno(USUARIO, USUARIO_DESARROLLO))
                .property(PersistenceConfiguration.JDBC_PASSWORD, entorno(CLAVE, USUARIO_DESARROLLO))
                .property(PersistenceConfiguration.SCHEMAGEN_DATABASE_ACTION, generacion)
                .properties(Map.of("hibernate.default_schema", esquema,
                        "hibernate.hbm2ddl.create_namespaces", "true",
                        "hibernate.show_sql", "false"));
        return configuracion.createEntityManagerFactory();
    }

    private static String entorno(String variable, String porDefecto) {
        return Optional.ofNullable(System.getenv(variable)).filter(v -> !v.isBlank()).orElse(porDefecto);
    }
}
