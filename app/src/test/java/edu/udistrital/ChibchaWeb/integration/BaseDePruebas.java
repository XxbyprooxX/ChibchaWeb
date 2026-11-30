package edu.udistrital.ChibchaWeb.integration;

import edu.udistrital.ChibchaWeb.App;
import edu.udistrital.ChibchaWeb.infrastructure.config.UnidadPersistencia;
import edu.udistrital.ChibchaWeb.presentation.puertos.ServiciosPresentacion;
import jakarta.persistence.EntityManagerFactory;

import static org.junit.jupiter.api.Assumptions.assumeTrue;

/**
 * La app compuesta como en producción (Q1 = a del plan de ACC-004: PostgreSQL), pero en un esquema propio de cada
 * clase de prueba, que se crea vacío y se siembra con los datos iniciales. Sin PostgreSQL las pruebas se saltan.
 */
final class BaseDePruebas {
    private BaseDePruebas() {
    }

    static EntityManagerFactory fabrica(String esquema) {
        assumeTrue(DatosInicialesDesdeGuiTest.baseDisponible(), "PostgreSQL no está disponible: levante chibchaweb-db.");
        return UnidadPersistencia.crear(esquema, "drop-and-create");
    }

    static ServiciosPresentacion servicios(EntityManagerFactory fabrica) {
        return App.componerServicios(fabrica);
    }
}
