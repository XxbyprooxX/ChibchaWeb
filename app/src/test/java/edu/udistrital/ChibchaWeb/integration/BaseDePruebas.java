package edu.udistrital.ChibchaWeb.integration;

import edu.udistrital.ChibchaWeb.App;
import edu.udistrital.ChibchaWeb.modelo.persistencia.config.UnidadPersistencia;
import edu.udistrital.ChibchaWeb.controlador.puertos.ServiciosPresentacion;
import jakarta.persistence.EntityManagerFactory;


/**
 * La app compuesta como en producción (Q1 = a del plan de ACC-004: PostgreSQL), pero en un esquema propio de cada
 * clase de prueba, que se crea vacío y se siembra con los datos iniciales. Sin PostgreSQL fallan (ver exigirBase).
 */
final class BaseDePruebas {
    private BaseDePruebas() {
    }

    static EntityManagerFactory fabrica(String esquema) {
        DatosInicialesDesdeGuiTest.exigirBase();
        return UnidadPersistencia.crear(esquema, "drop-and-create");
    }

    static ServiciosPresentacion servicios(EntityManagerFactory fabrica) {
        return App.componerServicios(fabrica);
    }
}
