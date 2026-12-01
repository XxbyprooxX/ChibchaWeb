package edu.udistrital.ChibchaWeb.modelo.persistencia;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Cliente;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.EstadoSolicitudEliminacion;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.SolicitudEliminacion;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioSolicitudesEliminacion;
import edu.udistrital.ChibchaWeb.modelo.persistencia.entidades.ClienteJpa;
import edu.udistrital.ChibchaWeb.modelo.persistencia.entidades.SolicitudEliminacionJpa;
import jakarta.persistence.EntityManagerFactory;

import java.util.List;
import java.util.Optional;

/**
 * Implementación JPA del Repository de SolicitudEliminacion.
 *
 * @trace dominio:IRepositorioSolicitudesEliminacion CU-CLI-003 CU-CLI-004
 */
public class RepositorioSolicitudesEliminacionJpa implements IRepositorioSolicitudesEliminacion {
    private final AccesoJpa acceso;

    public RepositorioSolicitudesEliminacionJpa(EntityManagerFactory fabrica) {
        this.acceso = new AccesoJpa(fabrica);
    }

    @Override
    public Optional<SolicitudEliminacion> buscarPorId(Long id) {
        return acceso.leer(em -> Optional.ofNullable(em.find(SolicitudEliminacionJpa.class, id)).map(MapeadorJpa::solicitud));
    }

    @Override
    public List<SolicitudEliminacion> buscarPendientes() {
        return acceso.leer(em -> em.createQuery("select s from SolicitudEliminacionJpa s where s.estado = ?1"
                        + " order by s.fechaSolicitud desc, s.id desc", SolicitudEliminacionJpa.class)
                .setParameter(1, EstadoSolicitudEliminacion.PENDIENTE.name()).getResultStream()
                .map(MapeadorJpa::solicitud).toList());
    }

    @Override
    public void guardar(SolicitudEliminacion solicitud) {
        acceso.escribir(em -> {
            SolicitudEliminacionJpa fila = solicitud.id().map(id -> em.find(SolicitudEliminacionJpa.class, id))
                    .orElseGet(() -> nueva(em.getReference(ClienteJpa.class, idDe(solicitud.solicitante())), solicitud));
            fila.estado = solicitud.estado().name();
            fila.fechaAtencion = solicitud.fechaAtencion().orElse(null);
            if (fila.solicitante != null && fila.solicitante.cuenta != null) {
                // CLI-003 (U3 = a): la cuenta queda INACTIVA junto con la solicitud atendida.
                fila.solicitante.cuenta.estadoCuenta = solicitud.solicitante().cuenta().estadoCuenta().name();
            }
            if (fila.id == null) {
                em.persist(fila);
            }
        });
    }

    private static SolicitudEliminacionJpa nueva(ClienteJpa solicitante, SolicitudEliminacion solicitud) {
        SolicitudEliminacionJpa fila = new SolicitudEliminacionJpa();
        fila.solicitante = solicitante;
        fila.fechaSolicitud = solicitud.fechaSolicitud();
        fila.motivo = solicitud.motivo();
        return fila;
    }

    private static Long idDe(Cliente cliente) {
        return cliente.id().orElseThrow(() -> new IllegalArgumentException("El solicitante no está guardado."));
    }
}
