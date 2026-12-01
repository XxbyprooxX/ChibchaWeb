package edu.udistrital.ChibchaWeb.modelo.persistencia;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Cliente;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.SolicitudDominio;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioSolicitudesDominio;
import edu.udistrital.ChibchaWeb.modelo.persistencia.entidades.ClienteJpa;
import edu.udistrital.ChibchaWeb.modelo.persistencia.entidades.DominioJpa;
import edu.udistrital.ChibchaWeb.modelo.persistencia.entidades.OpcionDominioJpa;
import edu.udistrital.ChibchaWeb.modelo.persistencia.entidades.SolicitudDominioJpa;
import jakarta.persistence.EntityManagerFactory;

/**
 * Implementación JPA del Repository de SolicitudDominio.
 *
 * @trace dominio:IRepositorioSolicitudesDominio CU-DOM-002
 */
public class RepositorioSolicitudesDominioJpa implements IRepositorioSolicitudesDominio {
    private final AccesoJpa acceso;

    public RepositorioSolicitudesDominioJpa(EntityManagerFactory fabrica) {
        this.acceso = new AccesoJpa(fabrica);
    }

    @Override
    public void guardar(SolicitudDominio solicitud) {
        acceso.escribir(em -> {
            SolicitudDominioJpa fila = new SolicitudDominioJpa();
            ClienteJpa cliente = em.getReference(ClienteJpa.class, idDe(solicitud));
            fila.solicitante = cliente;
            fila.tipo = solicitud.tipo().name();
            fila.fechaSolicitud = solicitud.fechaSolicitud();
            fila.identificacionPropietario = solicitud.identificacionPropietario();
            fila.estado = solicitud.estado().name();
            fila.contenidoXml = solicitud.contenidoXml().orElse(null);
            solicitud.opciones().forEach(o -> fila.opciones.add(opcion(fila, o)));
            em.persist(fila);
            solicitud.dominioRegistrado().ifPresent(d -> {
                DominioJpa dominio = new DominioJpa();
                dominio.cliente = cliente;
                dominio.url = d.url();
                dominio.fechaRegistro = d.fechaRegistro();
                dominio.fechaVencimiento = d.fechaVencimiento().orElse(null);
                dominio.origen = d.origen().name();
                em.persist(dominio);
            });
        });
    }

    private static OpcionDominioJpa opcion(SolicitudDominioJpa solicitud,
                                           edu.udistrital.ChibchaWeb.modelo.dominio.entities.OpcionDominio o) {
        OpcionDominioJpa fila = new OpcionDominioJpa();
        fila.solicitud = solicitud;
        fila.url = o.url();
        fila.prioridad = o.prioridad();
        fila.valida = o.valida().orElse(null);
        return fila;
    }

    private static Long idDe(SolicitudDominio solicitud) {
        return solicitud.solicitante().flatMap(Cliente::id)
                .orElseThrow(() -> new IllegalArgumentException("El solicitante no está guardado."));
    }
}
