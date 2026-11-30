package edu.udistrital.ChibchaWeb.infrastructure.persistence;

import edu.udistrital.ChibchaWeb.domain.exceptions.ErrorAccesoDatos;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

import java.util.function.Function;

/**
 * Ejecuta una lectura con un EntityManager propio y traduce cualquier falla de JPA o JDBC a {@link ErrorAccesoDatos},
 * que es lo que entiende el dominio ("Error al conectar a la base de datos").
 *
 * @trace CU-ACC-005/FE-4
 */
final class AccesoJpa {
    static final String MENSAJE_ERROR = "No fue posible establecer conexión con la base de datos.";

    private final EntityManagerFactory fabrica;

    AccesoJpa(EntityManagerFactory fabrica) {
        this.fabrica = fabrica;
    }

    <T> T leer(Function<EntityManager, T> consulta) {
        try (EntityManager em = fabrica.createEntityManager()) {
            return consulta.apply(em);
        } catch (RuntimeException e) {
            throw new ErrorAccesoDatos(MENSAJE_ERROR, e);
        }
    }

    static boolean existe(EntityManager em, String jpql, Object... parametros) {
        var consulta = em.createQuery(jpql, Long.class);
        for (int i = 0; i < parametros.length; i++) {
            consulta.setParameter(i + 1, parametros[i]);
        }
        return consulta.getSingleResult() > 0;
    }
}
