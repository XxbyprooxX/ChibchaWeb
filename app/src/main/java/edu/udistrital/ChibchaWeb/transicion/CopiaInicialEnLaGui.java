package edu.udistrital.ChibchaWeb.transicion;

import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioPersonas;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioUsuarios;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.AlmacenDatos;
import jakarta.persistence.EntityManagerFactory;

import java.util.List;

/**
 * Al arrancar la app (transición de Q1 = a), copia en la memoria de la GUI las cuentas de PostgreSQL que no están ahí
 * (perfiles creados con ACC-004 en ejecuciones anteriores), para que vuelvan a aparecer en las pantallas simuladas.
 * Las cuentas que ya están en la GUI no se tocan: las pantallas simuladas siguen usando su propio hash.
 *
 * @trace CU-ACC-002 CU-ACC-004
 */
public final class CopiaInicialEnLaGui {
    private final EntityManagerFactory fabrica;
    private final AlmacenDatos almacen;
    private final IRepositorioUsuarios usuarios;
    private final IRepositorioPersonas personas;
    private final IRepositorioPersonas espejo;

    public CopiaInicialEnLaGui(EntityManagerFactory fabrica, AlmacenDatos almacen, IRepositorioUsuarios usuarios,
                               IRepositorioPersonas personas, IRepositorioPersonas espejo) {
        this.fabrica = fabrica;
        this.almacen = almacen;
        this.usuarios = usuarios;
        this.personas = personas;
        this.espejo = espejo;
    }

    public void ejecutar() {
        for (String nombre : cuentas()) {
            boolean enLaGui = almacen.usuarios.stream().anyMatch(u -> u.getNombreUsuario().equalsIgnoreCase(nombre));
            if (!enLaGui) {
                usuarios.buscarPorNombreUsuario(nombre).flatMap(personas::buscarPorCuenta).ifPresent(espejo::guardar);
            }
        }
    }

    private List<String> cuentas() {
        try (var em = fabrica.createEntityManager()) {
            return em.createQuery("select u.nombreUsuario from UsuarioJpa u", String.class).getResultList();
        }
    }
}
