package edu.udistrital.ChibchaWeb.integration;

import edu.udistrital.ChibchaWeb.App;
import edu.udistrital.ChibchaWeb.presentation.puertos.PuertoValidarDatos;
import edu.udistrital.ChibchaWeb.presentation.puertos.ServiciosPresentacion;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.CodigoResultadoValidacion;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.DatosPerfil;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Direccion;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Empleado;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.ResultadoValidacion;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Rol;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.AlmacenDatos;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * ACC-005 por el camino completo que usa la aplicación: puerto de la pantalla → controlador → Capa de Servicios →
 * dominio → Repository sobre el almacén de la GUI (puente transitorio), con los datos sembrados de la demostración.
 *
 * @trace CU-ACC-005 DS-ACC-005 DA-ACC-005
 */
class ValidarDatosDesdeLaGuiTest {
    private static jakarta.persistence.EntityManagerFactory fabrica;

    @org.junit.jupiter.api.BeforeAll
    static void abrirBase() {
        fabrica = BaseDePruebas.fabrica("pruebas_gui_acc005");
    }

    @org.junit.jupiter.api.AfterAll
    static void cerrarBase() {
        if (fabrica != null) {
            fabrica.close();
        }
    }

    private final AlmacenDatos almacen = AlmacenDatos.get();
    private final ServiciosPresentacion servicios = App.componerServicios(fabrica);
    private final PuertoValidarDatos validar = servicios.validarDatos();

    @AfterEach
    void restaurarConexion() {
        System.clearProperty("chibchaweb.simularErrorBD");
    }

    private DatosPerfil cliente() {
        DatosPerfil d = new DatosPerfil();
        d.tipoIdentificacion = almacen.tiposIdentificacion.get(0);
        d.identificacion = "1077000111";
        d.nombreCompleto = "Prueba Integración";
        d.correo = "integracion@correo.co";
        d.telefono = "3105550000";
        d.direccion = new Direccion("Calle 100 # 10-10", "Bogotá", "Cundinamarca", "Colombia", "");
        d.nombreUsuario = "pintegracion";
        d.credencial = "Clave#2026a";
        d.confirmacionCredencial = "Clave#2026a";
        d.incluyeCredencial = true;
        d.plan = almacen.planes.get(1);
        d.periodoPago = almacen.periodos.get(0);
        d.incluyeTarjeta = true;
        d.franquicia = almacen.franquicias.get(0);
        d.numeroTarjeta = "4111111111111111";
        d.nombreTitular = "PRUEBA";
        d.mesVencimiento = 12;
        d.anioVencimiento = 2030;
        d.codigoSeguridad = "123";
        return d;
    }

    @Test
    void cuAcc005_fp_clienteNuevoValido() {
        ResultadoValidacion r = validar.validar(cliente(), Rol.CLIENTE, null);
        assertEquals(CodigoResultadoValidacion.DATOS_VALIDOS, r.getCodigo(), r.getMensaje());
        assertTrue(r.isValido());
    }

    @Test
    void cuAcc005_fe2_correoDeUnPerfilSembrado() {
        DatosPerfil d = cliente();
        d.correo = almacen.clientes.get(0).getCorreo();
        ResultadoValidacion r = validar.validar(d, Rol.CLIENTE, null);
        assertEquals(CodigoResultadoValidacion.DATOS_YA_REGISTRADOS, r.getCodigo());
        assertEquals("Ya existe un perfil registrado con: correo electrónico.", r.getMensaje());
    }

    @Test
    void cuAcc005_fe2_alModificarUnEmpleadoSembradoNoSeCuentaASiMismo() {
        Empleado e = almacen.empleados.get(0);
        DatosPerfil d = new DatosPerfil();
        d.tipoIdentificacion = e.getTipoIdentificacion();
        d.identificacion = e.getIdentificacion();
        d.nombreCompleto = e.getNombreCompleto();
        d.correo = e.getCorreo();
        d.telefono = e.getTelefono();
        d.nombreUsuario = e.getNombreUsuario();
        d.codigoEmpleado = e.getCodigoEmpleado();
        d.area = e.getArea();
        d.nivelSoporte = e.getNivelSoporte();
        ResultadoValidacion r = validar.validar(d, e.getArea().getRolAsociado(), e);
        assertEquals(CodigoResultadoValidacion.DATOS_VALIDOS, r.getCodigo(), r.getMensaje());
    }

    /** Sin regresiones en CLI-002, EMP-003 y DIST-003: cada perfil sembrado, sin cambios, sigue siendo válido. */
    @Test
    void cuAcc005_todosLosPerfilesSembradosSonValidosAlModificarlosSinCambios() {
        java.util.List<String> fallas = new java.util.ArrayList<>();
        // Los perfiles que editan CLI-002, EMP-003 y DIST-003 (el admin sembrado no aparece en esas pantallas).
        java.util.List<edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Persona> editables = new java.util.ArrayList<>();
        editables.addAll(almacen.clientes);
        editables.addAll(almacen.empleados);
        editables.addAll(almacen.distribuidores);
        for (var p : editables) {
            DatosPerfil d = new DatosPerfil();
            d.tipoIdentificacion = p.getTipoIdentificacion();
            d.identificacion = p.getIdentificacion();
            d.nombreCompleto = p.getNombreCompleto();
            d.correo = p.getCorreo();
            d.telefono = p.getTelefono();
            d.nombreUsuario = p.getNombreUsuario();
            if (p.getDireccion() != null) {
                d.direccion = p.getDireccion().copia();
            }
            Rol rol = Rol.CLIENTE;
            if (p instanceof edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Cliente c) {
                d.plan = c.getPlan();
                d.periodoPago = c.getPeriodoPago();
            } else if (p instanceof Empleado e) {
                d.codigoEmpleado = e.getCodigoEmpleado();
                d.area = e.getArea();
                d.nivelSoporte = e.getNivelSoporte();
                rol = e.getArea().getRolAsociado();
            } else if (p instanceof edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Distribuidor ds) {
                d.codigoDistribuidor = ds.getCodigoDistribuidor();
                rol = Rol.DISTRIBUIDOR;
            }
            ResultadoValidacion r = validar.validar(d, rol, p);
            if (!r.isValido()) {
                fallas.add(p.getNombreUsuario() + " (" + rol + "): " + r.getCodigo() + " " + r.getMensaje());
            }
        }
        assertTrue(fallas.isEmpty(), String.join("\n", fallas));
    }

    @Test
    void cuAcc005_fe3_tarjetaVencidaDesdeElRegistroDeCliente() {
        DatosPerfil d = cliente();
        d.anioVencimiento = 2020;
        ResultadoValidacion r = servicios.crearPerfil().validar(d, Rol.CLIENTE, null);
        assertEquals(CodigoResultadoValidacion.TARJETA_NO_VALIDA, r.getCodigo());
        assertEquals("La tarjeta está vencida.", r.getMensaje());
    }

    @Test
    void cuAcc005_fe4_simulacionDeErrorDeBaseDeDatos() {
        System.setProperty("chibchaweb.simularErrorBD", "true");
        ResultadoValidacion r = validar.validar(cliente(), Rol.CLIENTE, null);
        assertEquals(CodigoResultadoValidacion.ERROR_CONEXION_BD, r.getCodigo());
    }
}
