package edu.udistrital.ChibchaWeb.integration;

import edu.udistrital.ChibchaWeb.App;
import edu.udistrital.ChibchaWeb.infrastructure.config.UnidadPersistencia;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Rol;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.AlmacenDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.Sesion;
import jakarta.persistence.EntityManagerFactory;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.sql.DriverManager;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assumptions.assumeTrue;

/**
 * Arranque de la app como en producción (Q1 = a): el esquema se crea o se actualiza ({@code update}) y los datos
 * iniciales se cargan sin duplicarse. Dos arranques seguidos simulan dos ejecuciones de {@code gradlew run}.
 *
 * @trace CU-ACC-004 CU-ACC-002
 */
class AppConPostgreSQLTest {
    private static final String ESQUEMA = "pruebas_app_arranque";

    @AfterEach
    void cerrarSesion() {
        Sesion.cerrar();
    }

    @Test
    void dosArranquesSeguidosDejanLaAppLista() throws Exception {
        assumeTrue(DatosInicialesDesdeGuiTest.baseDisponible(), "PostgreSQL no está disponible: levante chibchaweb-db.");
        borrarEsquema();
        for (int arranque = 1; arranque <= 2; arranque++) {
            EntityManagerFactory fabrica = UnidadPersistencia.crear(ESQUEMA, "update");
            try {
                var admin = App.componerServicios(fabrica).iniciarSesion()
                        .iniciarSesion("admin", AlmacenDatos.CLAVE_DEMO.toCharArray());
                assertEquals(Rol.ADMINISTRADOR, admin.getRol(), "arranque " + arranque);
                Sesion.cerrar();
            } finally {
                fabrica.close();
            }
        }
    }

    private static void borrarEsquema() throws Exception {
        try (var conexion = DriverManager.getConnection("jdbc:postgresql://localhost:5432/chibchaweb", "chibcha", "chibcha");
             var sentencia = conexion.createStatement()) {
            sentencia.execute("drop schema if exists " + ESQUEMA + " cascade");
        }
    }
}
