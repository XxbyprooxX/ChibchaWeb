package edu.udistrital.ChibchaWeb.integration;

import edu.udistrital.ChibchaWeb.controlador.puertos.ServiciosPresentacion;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.DatosPerfil;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Empleado;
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
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * EMP-002, EMP-003 y EMP-004 por el camino de la aplicación: pantallas de empleados → puertos (controladores) → casos
 * de uso → ACC-005 → dominio → PostgreSQL, con el espejo en la GUI (V2 = a).
 *
 * @trace CU-EMP-002 CU-EMP-003 CU-EMP-004 DA-EMP-002 DA-EMP-003 DA-EMP-004
 */
class GestionEmpleadosDesdeLaGuiTest {
    private static final String CLAVE = "Clave#2026a";
    private static EntityManagerFactory fabrica;
    private static ServiciosPresentacion servicios;
    private final AlmacenDatos almacen = AlmacenDatos.get();

    @BeforeAll
    static void preparar() {
        fabrica = BaseDePruebas.fabrica("pruebas_gui_emp");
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

    /** Códigos EMP-95x: la GUI es compartida entre clases de prueba y TransicionGuiPostgreSQLTest usa EMP-9xx bajos. */
    private DatosPerfil empleado(String usuario, String codigo, String correo, String identificacion) {
        DatosPerfil d = new DatosPerfil();
        d.tipoIdentificacion = almacen.tiposIdentificacion.get(0);
        d.identificacion = identificacion;
        d.nombreCompleto = "Camila Torres";
        d.correo = correo;
        d.telefono = "3001234567";
        d.nombreUsuario = usuario;
        d.credencial = CLAVE;
        d.confirmacionCredencial = CLAVE;
        d.incluyeCredencial = true;
        d.codigoEmpleado = codigo;
        d.area = almacen.area("FAC");
        return d;
    }

    private Empleado crear(DatosPerfil d) throws Exception {
        assertTrue(servicios.validarDatos().validar(d, Rol.EMPLEADO, null).isValido());
        return servicios.crearPerfilEmpleado().crearEmpleado(d);
    }

    @Test
    void cuEmp002_fp_elEmpleadoNuevoQuedaEnPostgreSQLYEnLaGuiYPuedeEntrar() throws Exception {
        Empleado creado = crear(empleado("ctorres1", "EMP-951", "camila1@chibchaweb.co", "1077300001"));

        assertTrue(almacen.empleados.contains(creado));
        var cuenta = new RepositorioUsuariosJpa(fabrica).buscarPorNombreUsuario("ctorres1").orElseThrow();
        assertTrue(new RepositorioPersonasJpa(fabrica).buscarPorCuenta(cuenta).isPresent());
        assertEquals(Rol.EMPLEADO, servicios.iniciarSesion().iniciarSesion("ctorres1", CLAVE.toCharArray()).getRol());
    }

    @Test
    void cuEmp003_fa2_alPasarASoporteCambiaSuRolAlEntrar() throws Exception {
        Empleado e = crear(empleado("ctorres2", "EMP-952", "camila2@chibchaweb.co", "1077300002"));
        servicios.iniciarSesion().iniciarSesion("ctorres2", CLAVE.toCharArray());
        Sesion.cerrar();
        DatosPerfil d = empleado("ctorres2", "EMP-952", "camila2@chibchaweb.co", "1077300002");
        d.credencial = "";
        d.confirmacionCredencial = "";
        d.incluyeCredencial = false;
        d.area = almacen.area("SOP");
        d.nivelSoporte = almacen.nivel(2);

        assertTrue(servicios.validarDatos().validar(d, Rol.SOPORTE, e).isValido());
        servicios.modificarPerfilEmpleado().actualizarEmpleado(e, d);

        assertEquals(Rol.SOPORTE, servicios.iniciarSesion().iniciarSesion("ctorres2", CLAVE.toCharArray()).getRol());
        assertEquals(almacen.area("SOP"), e.getArea(), "la GUI ve el área nueva");
    }

    @Test
    void cuEmp003_fa1_unaClaveNuevaAntesDelPrimerIngresoSirve() throws Exception {
        Empleado e = crear(empleado("ctorres5", "EMP-955", "camila5@chibchaweb.co", "1077300005"));
        DatosPerfil d = empleado("ctorres5", "EMP-955", "camila5@chibchaweb.co", "1077300005");
        d.credencial = "Nueva#2026b";
        d.confirmacionCredencial = "Nueva#2026b";

        servicios.modificarPerfilEmpleado().actualizarEmpleado(e, d);

        assertEquals(Rol.EMPLEADO, servicios.iniciarSesion().iniciarSesion("ctorres5", "Nueva#2026b".toCharArray()).getRol());
        Sesion.cerrar();
        assertThrows(ExcepcionNegocio.class, () -> servicios.iniciarSesion().iniciarSesion("ctorres5", CLAVE.toCharArray()));
    }

    @Test
    void cuEmp004_fp_elEmpleadoEliminadoYaNoPuedeEntrar() throws Exception {
        Empleado e = crear(empleado("ctorres3", "EMP-953", "camila3@chibchaweb.co", "1077300003"));

        servicios.eliminarPerfilEmpleado().eliminarEmpleado(e);

        assertTrue(new RepositorioUsuariosJpa(fabrica).buscarPorNombreUsuario("ctorres3").isEmpty());
        assertTrue(!almacen.empleados.contains(e));
        assertThrows(ExcepcionNegocio.class,
                () -> servicios.iniciarSesion().iniciarSesion("ctorres3", CLAVE.toCharArray()));
    }

    @Test
    void cuEmp004_fe1_noSePuedeEliminarElPropioPerfil() throws Exception {
        Empleado e = crear(empleado("ctorres4", "EMP-954", "camila4@chibchaweb.co", "1077300004"));
        servicios.iniciarSesion().iniciarSesion("ctorres4", CLAVE.toCharArray());

        assertThrows(ExcepcionNegocio.class, () -> servicios.eliminarPerfilEmpleado().eliminarEmpleado(e));
        assertTrue(almacen.empleados.contains(e));
    }
}
