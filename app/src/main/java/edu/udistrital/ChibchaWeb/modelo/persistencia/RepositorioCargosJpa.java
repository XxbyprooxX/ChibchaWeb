package edu.udistrital.ChibchaWeb.modelo.persistencia;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Cargo;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.EntidadBase;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioCargos;
import edu.udistrital.ChibchaWeb.modelo.persistencia.entidades.CargoJpa;
import edu.udistrital.ChibchaWeb.modelo.persistencia.entidades.PersonaJpa;
import edu.udistrital.ChibchaWeb.modelo.persistencia.entidades.TarjetaCreditoJpa;
import jakarta.persistence.EntityManagerFactory;

/**
 * Implementación JPA del Repository de Cargo: el cargo y el cupo de la tarjeta en una transacción (G3).
 *
 * @trace dominio:IRepositorioCargos CU-PAG-002
 */
public class RepositorioCargosJpa implements IRepositorioCargos {
    private final AccesoJpa acceso;

    public RepositorioCargosJpa(EntityManagerFactory fabrica) {
        this.acceso = new AccesoJpa(fabrica);
    }

    @Override
    public void guardar(Cargo cargo) {
        acceso.escribir(em -> {
            TarjetaCreditoJpa tarjeta = em.find(TarjetaCreditoJpa.class, idDe(cargo.tarjeta()));
            tarjeta.cupoDisponible = cargo.tarjeta().cupoDisponible();
            CargoJpa fila = new CargoJpa();
            fila.fecha = cargo.fecha();
            fila.monto = cargo.monto();
            fila.motivo = cargo.motivo();
            fila.estado = cargo.estado().name();
            fila.codigoAutorizacion = cargo.codigoAutorizacion().orElse(null);
            fila.pagador = em.getReference(PersonaJpa.class, idDe(cargo.pagador()));
            fila.tarjeta = tarjeta;
            fila.cobrador = em.getReference(PersonaJpa.class, idDe(cargo.cobrador()));
            em.persist(fila);
        });
    }

    private static Long idDe(EntidadBase entidad) {
        return entidad.id().orElseThrow(() -> new IllegalArgumentException("El cargo refiere a algo no guardado."));
    }
}
