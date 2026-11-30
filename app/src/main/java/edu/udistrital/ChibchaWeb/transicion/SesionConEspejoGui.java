package edu.udistrital.ChibchaWeb.transicion;

import edu.udistrital.ChibchaWeb.domain.repositories.IRepositorioPersonas;
import edu.udistrital.ChibchaWeb.domain.repositories.IRepositorioUsuarios;
import edu.udistrital.ChibchaWeb.presentation.puertos.PuertoSesionGui;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Usuario;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.AlmacenDatos;

import java.util.List;
import java.util.Objects;

/**
 * Sesión de la GUI en la transición (plan de ACC-004, Q1 = a). Si una cuenta creada en una ejecución anterior solo
 * está en PostgreSQL, primero la copia en la memoria de la GUI y después abre la sesión simulada, porque las
 * pantallas aún simuladas leen al usuario en sesión de esa memoria.
 *
 * @trace CU-ACC-002 CU-ACC-004
 */
public final class SesionConEspejoGui implements PuertoSesionGui {
    private final PuertoSesionGui sesion;
    private final AlmacenDatos almacen;
    private final IRepositorioUsuarios usuarios;
    private final IRepositorioPersonas personas;
    private final IRepositorioPersonas espejo;

    public SesionConEspejoGui(PuertoSesionGui sesion, AlmacenDatos almacen, IRepositorioUsuarios usuarios,
                              IRepositorioPersonas personas, IRepositorioPersonas espejo) {
        this.sesion = Objects.requireNonNull(sesion, "sesion");
        this.almacen = Objects.requireNonNull(almacen, "almacen");
        this.usuarios = Objects.requireNonNull(usuarios, "usuarios");
        this.personas = Objects.requireNonNull(personas, "personas");
        this.espejo = Objects.requireNonNull(espejo, "espejo");
    }

    @Override
    public Usuario abrir(String nombreUsuario, List<String> modulosHabilitados) {
        boolean enLaGui = almacen.usuarios.stream().anyMatch(u -> u.getNombreUsuario().equalsIgnoreCase(nombreUsuario));
        if (!enLaGui) {
            usuarios.buscarPorNombreUsuario(nombreUsuario).flatMap(personas::buscarPorCuenta).ifPresent(espejo::guardar);
        }
        return sesion.abrir(nombreUsuario, modulosHabilitados);
    }
}
