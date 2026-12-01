package edu.udistrital.ChibchaWeb.modelo.persistencia;

import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.ErrorAccesoDatos;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.PersistenceException;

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

    /**
     * Solo las fallas de JPA/JDBC (y una fábrica cerrada) son "sin conexión"; un error de mapeo o de datos es un defecto
     * y se deja pasar para no esconderlo detrás del mensaje de base de datos.
     */
    <T> T leer(Function<EntityManager, T> consulta) {
        EntityManager em = abrir();
        try (em) {
            return consulta.apply(em);
        } catch (PersistenceException e) {
            throw new ErrorAccesoDatos(MENSAJE_ERROR, e);
        }
    }

    /** Ejecuta una escritura dentro de una transacción; si falla la deshace. */
    void escribir(java.util.function.Consumer<EntityManager> escritura) {
        EntityManager em = abrir();
        try (em) {
            var transaccion = em.getTransaction();
            transaccion.begin();
            try {
                escritura.accept(em);
                transaccion.commit();
            } catch (RuntimeException e) {
                deshacer(transaccion, e);
                throw e;
            }
        } catch (PersistenceException e) {
            throw new ErrorAccesoDatos(MENSAJE_ERROR, e);
        }
    }

    /** Deshace la transacción sin ocultar la falla original si el rollback también falla (conexión perdida). */
    private static void deshacer(jakarta.persistence.EntityTransaction transaccion, RuntimeException original) {
        try {
            if (transaccion.isActive()) {
                transaccion.rollback();
            }
        } catch (RuntimeException e) {
            original.addSuppressed(e);
        }
    }

    /**
     * La GUI presentada podía simular una caída de la base con {@code -Dchibchaweb.simularErrorBD=true} para mostrar los
     * flujos de error; con PostgreSQL se conserva ese interruptor de demostración.
     */
    private EntityManager abrir() {
        if (Boolean.getBoolean("chibchaweb.simularErrorBD")) {
            throw new ErrorAccesoDatos(MENSAJE_ERROR);
        }
        try {
            return fabrica.createEntityManager();
        } catch (PersistenceException | IllegalStateException e) {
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
