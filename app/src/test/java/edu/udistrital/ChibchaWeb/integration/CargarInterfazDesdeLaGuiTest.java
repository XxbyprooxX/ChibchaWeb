package edu.udistrital.ChibchaWeb.integration;

import edu.udistrital.ChibchaWeb.controlador.CargarInterfazControlador;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.modelo.persistencia.RepositorioParametrosJpa;
import edu.udistrital.ChibchaWeb.modelo.persistencia.RepositorioRolesJpa;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.CargarInterfaz;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ServicioCargarInterfaz;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * ACC-001 por el camino de la aplicación: VentanaPrincipal → PuertoCargarInterfaz (CargarInterfazControlador) →
 * CargarInterfaz → IRepositorioParametros → PostgreSQL, con los datos iniciales que carga la app al arrancar.
 *
 * @trace CU-ACC-001 DA-ACC-001
 */
class CargarInterfazDesdeLaGuiTest {
    private static EntityManagerFactory fabrica;

    @BeforeAll
    static void preparar() {
        fabrica = BaseDePruebas.fabrica("pruebas_gui_acc001");
    }

    @AfterAll
    static void cerrar() {
        if (fabrica != null) {
            fabrica.close();
        }
    }

    @Test
    void cuAcc001_fp_conLosDatosInicialesDePostgreSQLLaInterfazCarga() {
        assertDoesNotThrow(() -> BaseDePruebas.servicios(fabrica).cargarInterfaz().cargarInterfaz());
    }

    @Test
    void cuAcc001_fe1_siFaltaUnParametroEnLaBaseSeInforma() {
        BaseDePruebas.servicios(fabrica);
        try (EntityManager em = fabrica.createEntityManager()) {
            em.getTransaction().begin();
            em.createQuery("update ParametroSistemaJpa p set p.activo = false where p.codigo = 'MAX_INTENTOS_SESION'")
                    .executeUpdate();
            em.getTransaction().commit();
        }
        try {
            CargarInterfazControlador controlador =
                    new CargarInterfazControlador(new ServicioCargarInterfaz(new RepositorioParametrosJpa(fabrica),
                            new RepositorioRolesJpa(fabrica)));

            ExcepcionNegocio e = assertThrows(ExcepcionNegocio.class, controlador::cargarInterfaz);
            assertTrue(e.getMessage().contains("MAX_INTENTOS_SESION"), e.getMessage());
        } finally {
            try (EntityManager em = fabrica.createEntityManager()) {
                em.getTransaction().begin();
                em.createQuery("update ParametroSistemaJpa p set p.activo = true where p.codigo = 'MAX_INTENTOS_SESION'")
                        .executeUpdate();
                em.getTransaction().commit();
            }
        }
    }

    @Test
    void cuAcc001_fe2_sinBaseDeDatosSeInformaElError() {
        EntityManagerFactory cerrada = BaseDePruebas.fabrica("pruebas_gui_acc001_cerrada");
        cerrada.close();
        CargarInterfazControlador controlador =
                new CargarInterfazControlador(new ServicioCargarInterfaz(new RepositorioParametrosJpa(cerrada),
                        new RepositorioRolesJpa(cerrada)));

        assertThrows(ExcepcionBaseDatos.class, controlador::cargarInterfaz);
    }
}
