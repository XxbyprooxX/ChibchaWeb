package edu.udistrital.ChibchaWeb.acceptance;

import edu.udistrital.ChibchaWeb.dobles.PasarelaPagoFalsa;
import edu.udistrital.ChibchaWeb.dobles.RelojAjustable;
import edu.udistrital.ChibchaWeb.dobles.RepositoriosEnMemoria;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Distribuidor;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.EstadoCuenta;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Usuario;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.DatosPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoModificacionPerfil.Codigo;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ModificarPerfilDistribuidor;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ServicioModificarPerfilDistribuidor;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ServicioValidarDatos;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ValidarDatos;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Pruebas de aceptación de CU-DIST-003 Modificar Perfil Distribuidor (incluye ACC-005): ramas de DA-DIST-003 y la
 * decisión T1 = a (se editan datos personales, usuario, contraseña y código; la categoría no).
 *
 * @trace CU-DIST-003 DA-DIST-003
 */
class CuDist003ModificarPerfilDistribuidorTest {
    private RepositoriosEnMemoria repositorios;
    private ModificarPerfilDistribuidor modificar;

    @BeforeEach
    void preparar() {
        repositorios = RepositoriosEnMemoria.conCatalogos();
        repositorios.registrarCuenta(9L, "redes", "Chibcha2026*", "DISTRIBUIDOR", EstadoCuenta.ACTIVA);
        repositorios.registrarDistribuidor(9L, "900111222-3", "ventas@redes.co", "redes", "DIS-009");
        repositorios.registrarDistribuidor(10L, "900333444-5", "otro@redes.co", "otrodist", "DIS-010");
        ValidarDatos validar = new ServicioValidarDatos(repositorios.catalogos(), repositorios.personas(), repositorios.usuarios(),
                new PasarelaPagoFalsa(), new RelojAjustable(LocalDateTime.of(2026, 12, 1, 10, 0)));
        modificar = new ServicioModificarPerfilDistribuidor(repositorios.usuarios(), repositorios.personas(),
                repositorios.catalogos(), validar, () -> "sal-nueva");
    }

    /** Datos actuales de «redes» en el formulario. */
    private static DatosPerfil datosActuales() {
        DatosPerfil d = new DatosPerfil();
        d.codigoTipoIdentificacion = "NIT";
        d.identificacion = "900111222-3";
        d.nombreCompleto = "Redes S.A.S.";
        d.correo = "ventas@redes.co";
        d.telefono = "3001112233";
        d.nombreUsuario = "redes";
        d.codigoDistribuidor = "DIS-009";
        return d;
    }

    private Distribuidor redes() {
        return (Distribuidor) repositorios.personasGuardadas().stream()
                .filter(p -> p.cuenta().nombreUsuario().equals("redes")).findFirst().orElseThrow();
    }

    @Test
    void cuDist003_fp_losDatosValidosQuedanActualizados() {
        String categoriaAntes = redes().categoria().codigo();
        DatosPerfil d = datosActuales();
        d.correo = "contacto@redes.co";
        d.telefono = "6017009988";

        assertEquals(Codigo.CAMBIOS_GUARDADOS, modificar.modificarPerfilDistribuidor("redes", d).codigo());

        assertEquals("contacto@redes.co", redes().correo());
        assertEquals("6017009988", redes().telefono());
        assertEquals(categoriaAntes, redes().categoria().codigo(), "la categoría no se edita (la decide DIST-007)");
    }

    @Test
    void cuDist003_fa1_codigoYContrasenaNuevosConSalNueva() {
        DatosPerfil d = datosActuales();
        d.codigoDistribuidor = "DIS-019";
        d.credencial = "Nueva#2026b";
        d.confirmacionCredencial = "Nueva#2026b";
        d.incluyeCredencial = true;

        assertEquals(Codigo.CAMBIOS_GUARDADOS, modificar.modificarPerfilDistribuidor("redes", d).codigo());

        assertEquals("DIS-019", redes().codigoDistribuidor());
        assertEquals(Usuario.calcularHash("sal-nueva", "Nueva#2026b"), redes().cuenta().hashCredencial());
    }

    @Test
    void cuDist003_fe1_datosNoValidosNoCambianNada() {
        DatosPerfil d = datosActuales();
        d.correo = "otro@redes.co";

        assertEquals(Codigo.DATOS_NO_VALIDOS, modificar.modificarPerfilDistribuidor("redes", d).codigo(), "el correo ya es de otro");
        assertEquals("ventas@redes.co", redes().correo());
    }

    @Test
    void cuDist003_fe2_errorAlConectarALaBaseDeDatos() {
        repositorios.simularFallaDeConexion();

        assertEquals(Codigo.ERROR_CONEXION_BD, modificar.modificarPerfilDistribuidor("redes", datosActuales()).codigo());
    }

    @Test
    void cuDist003_fe3_elDistribuidorDebeExistir() {
        assertEquals(Codigo.PERFIL_NO_ENCONTRADO, modificar.modificarPerfilDistribuidor("nadie", datosActuales()).codigo());
    }
}
