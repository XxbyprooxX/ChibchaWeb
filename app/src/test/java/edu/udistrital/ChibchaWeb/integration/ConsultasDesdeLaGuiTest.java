package edu.udistrital.ChibchaWeb.integration;

import edu.udistrital.ChibchaWeb.controlador.puertos.PuertoConsultas;
import edu.udistrital.ChibchaWeb.controlador.puertos.ServiciosPresentacion;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Cliente;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Distribuidor;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Empleado;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.AlmacenDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ServicioConsultas.Criterio;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.Sesion;
import jakarta.persistence.EntityManagerFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * CONS-002/003/004 por el camino de la aplicación: ConsultaPersonasPanel → PuertoConsultas (ConsultasControlador) →
 * ProxyAutorizacionConsultas → ServicioConsultas → PostgreSQL, con las cuentas de demostración y la matriz de alcances
 * por rol sembrada en los datos iniciales (R1).
 *
 * @trace CU-CONS-002 CU-CONS-003 CU-CONS-004
 */
class ConsultasDesdeLaGuiTest {
    private static EntityManagerFactory fabrica;
    private static ServiciosPresentacion servicios;

    @BeforeAll
    static void preparar() {
        fabrica = BaseDePruebas.fabrica("pruebas_gui_cons");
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
        System.clearProperty("chibchaweb.simularErrorBD");
    }

    private static PuertoConsultas comoUsuario(String nombre) throws Exception {
        servicios.iniciarSesion().iniciarSesion(nombre, AlmacenDatos.CLAVE_DEMO.toCharArray());
        return servicios.consultas();
    }

    @Test
    void cuCons002_fp_elAdministradorConsultaTodosLosClientesYSuDetalle() throws Exception {
        PuertoConsultas consultas = comoUsuario("admin");

        assertTrue(consultas.puedeConsultarTodosLosClientes());
        List<Cliente> clientes = consultas.consultarClientes(Criterio.TODOS, "");
        assertTrue(clientes.size() >= 5, "los clientes de demostración");
        List<Cliente> laura = consultas.consultarClientes(Criterio.CORREO, "laura.gomez");
        assertEquals(1, laura.size());
        assertDoesNotThrow(() -> consultas.verDetalle(laura.getFirst()));
    }

    @Test
    void cuCons002_fa1_elClienteSoloSeVeASiMismo() throws Exception {
        PuertoConsultas consultas = comoUsuario("cliente");

        assertTrue(consultas.soloPropio(Cliente.class));
        List<Cliente> propios = consultas.consultarClientes(Criterio.TODOS, "");
        assertEquals(1, propios.size());
        assertEquals("cliente", propios.getFirst().getNombreUsuario());
        assertFalse(consultas.puedeConsultarEmpleados(), "un cliente no consulta empleados");
    }

    @Test
    void cuCons003_fa1_elDistribuidorSoloSeVeASiMismoYNoVeEmpleados() throws Exception {
        PuertoConsultas consultas = comoUsuario("distribuidor");

        assertTrue(consultas.soloPropio(Distribuidor.class));
        assertEquals(List.of("distribuidor"), consultas.consultarDistribuidores(Criterio.TODOS, "").stream()
                .map(Distribuidor::getNombreUsuario).toList());
        assertFalse(consultas.puedeConsultarEmpleados());
        assertTrue(consultas.consultarEmpleados(Criterio.TODOS, "").isEmpty());
    }

    @Test
    void cuCons004_fp_rrhhConsultaTodosLosEmpleados() throws Exception {
        PuertoConsultas consultas = comoUsuario("rrhh");

        assertFalse(consultas.soloPropio(Empleado.class));
        assertTrue(consultas.consultarEmpleados(Criterio.TODOS, "").size() >= 5);
    }

    @Test
    void cuCons004_fa1_elEmpleadoSoloSeVeASiMismo() throws Exception {
        PuertoConsultas consultas = comoUsuario("empleado");

        assertEquals(List.of("empleado"), consultas.consultarEmpleados(Criterio.TODOS, "").stream()
                .map(Empleado::getNombreUsuario).toList());
    }

    @Test
    void cuCons002_fe2_errorDeBaseDeDatos() throws Exception {
        PuertoConsultas consultas = comoUsuario("admin");
        System.setProperty("chibchaweb.simularErrorBD", "true");

        assertThrows(ExcepcionBaseDatos.class, () -> consultas.consultarClientes(Criterio.TODOS, ""));
    }
}
