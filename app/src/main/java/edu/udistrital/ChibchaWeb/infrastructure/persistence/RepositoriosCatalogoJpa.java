package edu.udistrital.ChibchaWeb.infrastructure.persistence;

import edu.udistrital.ChibchaWeb.domain.repositories.*;
import edu.udistrital.ChibchaWeb.infrastructure.persistence.entidades.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

import java.util.Optional;
import java.util.function.Function;

/**
 * Implementaciones JPA de los Repository de catálogos que usa la Capa de Servicios (solo valores activos).
 *
 * @trace dominio:IRepositorioTiposIdentificacion dominio:IRepositorioFranquicias dominio:IRepositorioAreasEmpleado
 *        dominio:IRepositorioNivelesSoporte dominio:IRepositorioCategoriasDistribuidor dominio:IRepositorioPlanesHosting
 *        dominio:IRepositorioPeriodosPago CU-ACC-005
 */
public class RepositoriosCatalogoJpa {
    private final AccesoJpa acceso;

    public RepositoriosCatalogoJpa(EntityManagerFactory fabrica) {
        this.acceso = new AccesoJpa(fabrica);
    }

    public IRepositorioTiposIdentificacion tiposIdentificacion() {
        return c -> porCodigo(TipoIdentificacionJpa.class, c, MapeadorJpa::tipo);
    }

    public IRepositorioFranquicias franquicias() {
        return c -> porCodigo(FranquiciaTarjetaJpa.class, c, MapeadorJpa::franquicia);
    }

    public IRepositorioAreasEmpleado areas() {
        return c -> porCodigo(AreaEmpleadoJpa.class, c, MapeadorJpa::area);
    }

    public IRepositorioNivelesSoporte niveles() {
        return n -> acceso.leer(em -> em.createQuery("select n from NivelSoporteJpa n where n.numero = ?1 and n.activo = true",
                NivelSoporteJpa.class).setParameter(1, n).getResultStream().findFirst().map(MapeadorJpa::nivel));
    }

    public IRepositorioCategoriasDistribuidor categorias() {
        return () -> acceso.leer(em -> em.createQuery("select c from CategoriaDistribuidorJpa c where c.activo = true order by c.id",
                CategoriaDistribuidorJpa.class).getResultStream().map(MapeadorJpa::categoria).toList());
    }

    public IRepositorioPlanesHosting planes() {
        return c -> porCodigo(PlanHostingJpa.class, c, MapeadorJpa::plan);
    }

    public IRepositorioPeriodosPago periodos() {
        return c -> porCodigo(PeriodoPagoJpa.class, c, MapeadorJpa::periodo);
    }

    private <J, D> Optional<D> porCodigo(Class<J> clase, String codigo, Function<J, D> mapear) {
        return acceso.leer(em -> consulta(em, clase, codigo).map(mapear));
    }

    private static <J> Optional<J> consulta(EntityManager em, Class<J> clase, String codigo) {
        return em.createQuery("select x from " + clase.getSimpleName() + " x where upper(x.codigo) = upper(?1) and x.activo = true", clase)
                .setParameter(1, codigo).getResultStream().findFirst();
    }
}
