package edu.udistrital.ChibchaWeb.integration;

import edu.udistrital.ChibchaWeb.controlador.puertos.PuertoCargarPago;
import edu.udistrital.ChibchaWeb.controlador.puertos.ServiciosPresentacion;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Cargo;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.EstadoCargo;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Pagador;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.AlmacenDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.Sesion;
import edu.udistrital.ChibchaWeb.dobles.PasarelaPagoFalsa;
import edu.udistrital.ChibchaWeb.dobles.RelojFijo;
import edu.udistrital.ChibchaWeb.modelo.persistencia.RepositorioCargosJpa;
import edu.udistrital.ChibchaWeb.modelo.servicios.integracion.AdaptadorFranquiciaSimulada;
import edu.udistrital.ChibchaWeb.modelo.servicios.integracion.SimuladorFranquicia;
import edu.udistrital.ChibchaWeb.modelo.persistencia.RepositoriosCatalogoJpa;
import edu.udistrital.ChibchaWeb.modelo.persistencia.RepositorioPersonasJpa;
import edu.udistrital.ChibchaWeb.modelo.persistencia.RepositorioUsuariosJpa;
import edu.udistrital.ChibchaWeb.modelo.persistencia.entidades.CargoJpa;
import edu.udistrital.ChibchaWeb.modelo.persistencia.entidades.TarjetaCreditoJpa;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoCargo;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.CargarPagoATarjetaDeCredito;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.CatalogosPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ServicioCargarPago;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ServicioValidarDatos;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ValidarDatos;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.IPasarelaPago;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.Reloj;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * PAG-002 por el camino de la aplicación: CargarPagoPanel / FormularioCobroDialog → PuertoCargarPago
 * (CargarPagoControlador) → ListarPagadores / CargarPago → PostgreSQL, con la copia de la GUI que usa el historial de
 * cobros (G4, G5).
 *
 * @trace CU-PAG-002 DA-PAG-002
 */
class PagosDesdeLaGuiTest {
    private static EntityManagerFactory fabrica;
    private static ServiciosPresentacion servicios;

    @BeforeAll
    static void preparar() {
        fabrica = BaseDePruebas.fabrica("pruebas_gui_pag");
        servicios = BaseDePruebas.servicios(fabrica);
    }

    @AfterAll
    static void cerrar() {
        if (fabrica != null) {
            fabrica.close();
        }
    }

    @AfterEach
    void limpiar() {
        Sesion.cerrar();
        System.clearProperty("chibchaweb.simularErrorBD");
    }

    private static PuertoCargarPago comoEmpleado() throws Exception {
        servicios.iniciarSesion().iniciarSesion("empleado", AlmacenDatos.CLAVE_DEMO.toCharArray());
        return servicios.cargarPago();
    }

    private static Pagador pagador(PuertoCargarPago puerto, String nombreUsuario) throws Exception {
        return puerto.pagadores().stream().filter(p -> p.getNombreUsuario().equals(nombreUsuario)).findFirst()
                .orElseThrow();
    }

    private static <T> List<T> filas(Class<T> tipo, String jpql) {
        EntityManager em = fabrica.createEntityManager();
        try {
            return em.createQuery(jpql, tipo).getResultList();
        } finally {
            em.close();
        }
    }

    @Test
    void cuPag002_fp_elListadoTraeClientesYDistribuidoresDePostgreSQL() throws Exception {
        List<String> nombres = comoEmpleado().pagadores().stream().map(Pagador::getNombreUsuario).toList();

        assertTrue(nombres.containsAll(List.of("cliente", "jrodriguez", "distribuidor", "redsur")), nombres.toString());
        assertTrue(nombres.stream().noneMatch(n -> n.equals("empleado")), nombres.toString());
    }

    @Test
    void cuPag002_fp_elCargoQuedaEnPostgreSQLYEnElHistorialConElMismoResultado() throws Exception {
        PuertoCargarPago puerto = comoEmpleado();
        Pagador cliente = pagador(puerto, "cliente");

        Cargo cargo = puerto.cargarPago(cliente, cliente.getTarjetaPredeterminada(), new BigDecimal("459000"),
                "Hosting anual", "Carlos Herrera");

        assertTrue(AlmacenDatos.get().cargos.contains(cargo));
        CargoJpa fila = filas(CargoJpa.class, "select c from CargoJpa c order by c.id desc").getFirst();
        assertEquals(cargo.getEstado().name(), fila.estado);
        assertEquals(0, new BigDecimal("459000").compareTo(fila.monto));
        assertEquals(cargo.getCodigoAutorizacion(), fila.codigoAutorizacion == null ? "" : fila.codigoAutorizacion);
    }

    @Test
    void cuPag002_fp_unCargoAprobadoDescuentaElCupoGuardado() {
        RepositorioUsuariosJpa usuarios = new RepositorioUsuariosJpa(fabrica);
        RepositorioPersonasJpa personas = new RepositorioPersonasJpa(fabrica);
        PasarelaPagoFalsa franquicia = new PasarelaPagoFalsa();
        RelojFijo reloj = new RelojFijo(LocalDateTime.of(2026, 12, 1, 9, 0));
        CargarPagoATarjetaDeCredito caso = new ServicioCargarPago(usuarios, personas, new RepositorioCargosJpa(fabrica),
                validarDatos(franquicia, reloj), franquicia, reloj);
        BigDecimal antes = cupoDe("5500000000000004");

        ResultadoCargo r = caso.cargarPago(new CargarPagoATarjetaDeCredito.Solicitud("jrodriguez", "empleado", "", "Hosting",
                new BigDecimal("100000")));

        assertEquals(ResultadoCargo.Codigo.PAGO_APROBADO, r.codigo());
        assertEquals(0, antes.subtract(new BigDecimal("100000")).compareTo(cupoDe("5500000000000004")));
    }

    @Test
    void cuPag002_fa1_unCargoRechazadoNoTocaElCupoGuardado() {
        RelojFijo reloj = new RelojFijo(LocalDateTime.of(2026, 12, 1, 9, 0));
        AdaptadorFranquiciaSimulada franquicia = new AdaptadorFranquiciaSimulada(new SimuladorFranquicia(() -> 0.05));
        CargarPagoATarjetaDeCredito caso = new ServicioCargarPago(new RepositorioUsuariosJpa(fabrica),
                new RepositorioPersonasJpa(fabrica), new RepositorioCargosJpa(fabrica), validarDatos(franquicia, reloj),
                franquicia, reloj);
        BigDecimal antes = cupoDe("5500000000000004");

        ResultadoCargo r = caso.cargarPago(new CargarPagoATarjetaDeCredito.Solicitud("jrodriguez", "empleado", "", "Hosting",
                new BigDecimal("100000")));

        assertEquals(ResultadoCargo.Codigo.PAGO_RECHAZADO, r.codigo());
        assertEquals(0, antes.compareTo(cupoDe("5500000000000004")));
        assertEquals("RECHAZADO", filas(CargoJpa.class, "select c from CargoJpa c order by c.id desc").getFirst().estado);
    }

    @Test
    void cuPag002_fp_laGuiMuestraElCupoDePostgreSQL() throws Exception {
        PuertoCargarPago puerto = comoEmpleado();

        Pagador cliente = pagador(puerto, "jrodriguez");

        assertEquals(0, cupoDe("5500000000000004").compareTo(cliente.getTarjetaPredeterminada().getCupoDisponible()));
    }

    private static BigDecimal cupoDe(String numero) {
        return filas(TarjetaCreditoJpa.class, "select t from TarjetaCreditoJpa t").stream()
                .filter(t -> t.numero.equals(numero)).findFirst().orElseThrow().cupoDisponible;
    }

    @Test
    void cuPag002_fe1_montoNoValidoLlegaALaPantalla() throws Exception {
        PuertoCargarPago puerto = comoEmpleado();
        Pagador cliente = pagador(puerto, "cliente");

        assertThrows(ExcepcionNegocio.class, () -> puerto.cargarPago(cliente, cliente.getTarjetaPredeterminada(),
                BigDecimal.ZERO, "Hosting", "Carlos Herrera"));
    }

    @Test
    void cuPag002_fe2_errorDeBaseDeDatosLlegaALaPantalla() throws Exception {
        PuertoCargarPago puerto = comoEmpleado();
        System.setProperty("chibchaweb.simularErrorBD", "true");

        assertThrows(ExcepcionBaseDatos.class, puerto::pagadores);
    }

    @Test
    void cuPag002_fa1_elEstadoDeLaGuiCoincideConElDePostgreSQL() throws Exception {
        PuertoCargarPago puerto = comoEmpleado();
        Pagador distribuidor = pagador(puerto, "distribuidor");

        Cargo cargo = puerto.cargarPago(distribuidor, distribuidor.getTarjetaPredeterminada(),
                new BigDecimal("150000"), "Cobro mensual", "Carlos Herrera");

        assertTrue(cargo.getEstado() == EstadoCargo.APROBADO || cargo.getEstado() == EstadoCargo.RECHAZADO);
        assertEquals(cargo.getEstado().name(),
                filas(CargoJpa.class, "select c from CargoJpa c order by c.id desc").getFirst().estado);
    }

    /** ACC-005 sobre PostgreSQL: PAG-002 usa su verificación de la tarjeta. */
    private static ValidarDatos validarDatos(IPasarelaPago franquicia, Reloj reloj) {
        RepositoriosCatalogoJpa c = new RepositoriosCatalogoJpa(fabrica);
        CatalogosPerfil catalogos = new CatalogosPerfil(c.tiposIdentificacion(), c.franquicias(), c.areas(), c.niveles(),
                c.categorias(), c.planes(), c.periodos());
        return new ServicioValidarDatos(catalogos, new RepositorioPersonasJpa(fabrica), new RepositorioUsuariosJpa(fabrica),
                franquicia, reloj);
    }
}
