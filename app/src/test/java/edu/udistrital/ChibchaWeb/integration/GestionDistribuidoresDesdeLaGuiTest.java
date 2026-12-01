package edu.udistrital.ChibchaWeb.integration;

import edu.udistrital.ChibchaWeb.controlador.puertos.ServiciosPresentacion;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.DatosPerfil;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Direccion;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Distribuidor;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Rol;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.AlmacenDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.Sesion;
import edu.udistrital.ChibchaWeb.modelo.persistencia.RepositorioPersonasJpa;
import edu.udistrital.ChibchaWeb.modelo.persistencia.RepositorioUsuariosJpa;
import jakarta.persistence.EntityManagerFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * DIST-002/003/004 por el camino de la aplicación: paneles de distribuidores → puertos (controladores) → casos de uso
 * → dominio → PostgreSQL, con el espejo en la memoria de la GUI (T3 = a).
 *
 * @trace CU-DIST-002 CU-DIST-003 CU-DIST-004
 */
class GestionDistribuidoresDesdeLaGuiTest {
    private static final String CLAVE = "Clave#2026a";
    private static EntityManagerFactory fabrica;
    private static ServiciosPresentacion servicios;
    private final AlmacenDatos almacen = AlmacenDatos.get();

    @BeforeAll
    static void preparar() {
        fabrica = BaseDePruebas.fabrica("pruebas_gui_dist");
        servicios = BaseDePruebas.servicios(fabrica);
    }

    @AfterAll
    static void cerrar() {
        if (fabrica != null) {
            fabrica.close();
        }
    }

    @AfterEach
    void cerrarSesion() {
        Sesion.cerrar();
    }

    /** Códigos DIS-95x para no chocar con otras clases de prueba (la GUI es compartida). */
    private DatosPerfil distribuidor(String usuario, String codigo, String correo, String nit) {
        DatosPerfil d = new DatosPerfil();
        d.tipoIdentificacion = almacen.tiposIdentificacion.stream().filter(t -> t.getCodigo().equals("NIT")).findFirst()
                .orElseThrow();
        d.identificacion = nit;
        d.nombreCompleto = "Redes Andinas S.A.S.";
        d.correo = correo;
        d.telefono = "6017001234";
        d.direccion = new Direccion("Avenida 68 # 13-40", "Bogotá", "Cundinamarca", "Colombia", "");
        d.nombreUsuario = usuario;
        d.credencial = CLAVE;
        d.confirmacionCredencial = CLAVE;
        d.incluyeCredencial = true;
        d.codigoDistribuidor = codigo;
        return d;
    }

    private Distribuidor crear(DatosPerfil d) throws Exception {
        assertTrue(servicios.validarDatos().validar(d, Rol.DISTRIBUIDOR, null).isValido());
        return servicios.crearPerfilDistribuidor().crearDistribuidor(d);
    }

    @Test
    void cuDist002_fp_elDistribuidorNuevoQuedaEnPostgreSQLYEnLaGuiYPuedeEntrar() throws Exception {
        Distribuidor creado = crear(distribuidor("randinas1", "DIS-951", "ventas1@andinas.co", "900951001-1"));

        assertTrue(almacen.distribuidores.contains(creado));
        assertEquals("BASICO", creado.getCategoria().getCodigo(), "categoría inicial");
        var cuenta = new RepositorioUsuariosJpa(fabrica).buscarPorNombreUsuario("randinas1").orElseThrow();
        assertTrue(new RepositorioPersonasJpa(fabrica).buscarPorCuenta(cuenta).isPresent());
        assertEquals(Rol.DISTRIBUIDOR,
                servicios.iniciarSesion().iniciarSesion("randinas1", CLAVE.toCharArray()).getRol());
    }

    @Test
    void cuDist002_fe1_elServicioRechazaUnCodigoQueYaTieneOtroDistribuidor() throws Exception {
        crear(distribuidor("randinas2", "DIS-952", "ventas2@andinas.co", "900951002-2"));

        assertThrows(ExcepcionNegocio.class, () -> servicios.crearPerfilDistribuidor()
                .crearDistribuidor(distribuidor("randinas3", "DIS-952", "ventas3@andinas.co", "900951003-3")));
        assertFalse(new RepositorioUsuariosJpa(fabrica).existeNombreUsuario("randinas3"));
    }

    @Test
    void cuDist003_fp_elCambioQuedaEnPostgreSQLYEnLaGui() throws Exception {
        Distribuidor ds = crear(distribuidor("randinas4", "DIS-954", "ventas4@andinas.co", "900951004-4"));
        DatosPerfil d = distribuidor("randinas4", "DIS-964", "contacto4@andinas.co", "900951004-4");
        d.credencial = "Nueva#2026b";
        d.confirmacionCredencial = "Nueva#2026b";

        servicios.modificarPerfilDistribuidor().actualizarDistribuidor(ds, d);

        assertEquals("contacto4@andinas.co", ds.getCorreo(), "la GUI ve el correo nuevo");
        assertEquals("DIS-964", ds.getCodigoDistribuidor());
        assertTrue(new RepositorioPersonasJpa(fabrica).existeCodigoDistribuidor("DIS-964"));
        assertEquals("randinas4",
                servicios.iniciarSesion().iniciarSesion("randinas4", "Nueva#2026b".toCharArray()).getNombreUsuario());
    }

    @Test
    void cuDist004_fp_elDistribuidorEliminadoYaNoPuedeEntrar() throws Exception {
        Distribuidor ds = crear(distribuidor("randinas5", "DIS-955", "ventas5@andinas.co", "900951005-5"));

        servicios.eliminarPerfilDistribuidor().eliminarDistribuidor(ds);

        assertTrue(new RepositorioUsuariosJpa(fabrica).buscarPorNombreUsuario("randinas5").isEmpty());
        assertFalse(almacen.distribuidores.contains(ds));
        assertThrows(ExcepcionNegocio.class,
                () -> servicios.iniciarSesion().iniciarSesion("randinas5", CLAVE.toCharArray()));
    }
}
