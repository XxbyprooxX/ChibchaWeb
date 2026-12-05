package edu.udistrital.ChibchaWeb.acceptance;

import edu.udistrital.ChibchaWeb.dobles.PasarelaPagoFalsa;
import edu.udistrital.ChibchaWeb.dobles.RelojAjustable;
import edu.udistrital.ChibchaWeb.dobles.RepositoriosEnMemoria;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Distribuidor;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.EstadoCuenta;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Usuario;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CodigoCrearPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.DatosPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoCrearPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.CrearPerfilDistribuidor;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ServicioCrearPerfilDistribuidor;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ServicioValidarDatos;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ValidarDatos;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Pruebas de aceptación de CU-DIST-002 Crear Perfil Distribuidor (incluye ACC-005): ramas de DA-DIST-002.
 * Sin DS: trazabilidad CU → DA → dominio → código → test (ADR-006).
 *
 * @trace CU-DIST-002 DA-DIST-002
 */
class CuDist002CrearPerfilDistribuidorTest {
    private RepositoriosEnMemoria repositorios;
    private CrearPerfilDistribuidor crear;

    @BeforeEach
    void preparar() {
        repositorios = RepositoriosEnMemoria.conCatalogos();
        ValidarDatos validar = new ServicioValidarDatos(repositorios.catalogos(), repositorios.personas(), repositorios.usuarios(),
                new PasarelaPagoFalsa(), new RelojAjustable(LocalDateTime.of(2026, 12, 1, 10, 0)));
        crear = new ServicioCrearPerfilDistribuidor(validar, repositorios.catalogos(), repositorios.personas(),
                repositorios.roles(), repositorios.parametros(), () -> "sal-dist");
    }

    static DatosPerfil distribuidor(String usuario, String codigo, String correo, String nit) {
        DatosPerfil d = new DatosPerfil();
        d.codigoTipoIdentificacion = "NIT";
        d.identificacion = nit;
        d.nombreCompleto = "Redes Andinas S.A.S.";
        d.correo = correo;
        d.telefono = "6017001234";
        d.nombreUsuario = usuario;
        d.credencial = "Clave#2026a";
        d.confirmacionCredencial = "Clave#2026a";
        d.incluyeCredencial = true;
        d.codigoDistribuidor = codigo;
        return d;
    }

    @Test
    void cuDist002_fp_seGuardanLaCuentaYElDistribuidorConCategoriaInicialYRolDistribuidor() {
        ResultadoCrearPerfil r = crear.crearPerfilDistribuidor(distribuidor("randinas", "DIS-099", "ventas@andinas.co", "900111222-3"));

        assertEquals(CodigoCrearPerfil.PERFIL_CREADO, r.codigo(), r.mensaje());
        Distribuidor guardado = (Distribuidor) repositorios.personasGuardadas().getFirst();
        assertEquals("DIS-099", guardado.codigoDistribuidor());
        assertEquals("BASICO", guardado.categoria().codigo(), "categoría inicial: la de menor umbral de ventas");
        Usuario cuenta = guardado.cuenta();
        assertEquals("DISTRIBUIDOR", cuenta.rol().orElseThrow().codigo(), "rol del parámetro ROL_DISTRIBUIDOR");
        assertEquals(EstadoCuenta.ACTIVA, cuenta.estadoCuenta());
        assertEquals(Usuario.calcularHash("sal-dist", "Clave#2026a"), cuenta.hashCredencial());
    }

    @Test
    void cuDist002_fe1_datosNoValidosNoSeGuardan() {
        ResultadoCrearPerfil r = crear.crearPerfilDistribuidor(distribuidor("randinas", "D-1", "ventas@andinas.co", "900111222-3"));

        assertEquals(CodigoCrearPerfil.DATOS_NO_VALIDOS, r.codigo());
        assertTrue(repositorios.personasGuardadas().isEmpty());
    }

    @Test
    void cuDist002_fe1_unCodigoDeDistribuidorRepetidoSeRechaza() {
        repositorios.registrarDistribuidor(7L, "900333444-5", "otro@redes.co", "otrodist", "DIS-099");

        assertEquals(CodigoCrearPerfil.DATOS_NO_VALIDOS,
                crear.crearPerfilDistribuidor(distribuidor("randinas", "DIS-099", "ventas@andinas.co", "900111222-3")).codigo());
    }

    @Test
    void cuDist002_fe2_errorAlConectarALaBaseDeDatos() {
        repositorios.simularFallaDeConexion();

        assertEquals(CodigoCrearPerfil.ERROR_CONEXION_BD,
                crear.crearPerfilDistribuidor(distribuidor("randinas", "DIS-099", "ventas@andinas.co", "900111222-3")).codigo());
    }

    @Test
    void cuDist002_fe2_siFallaAlGuardarNoQuedaNada() {
        repositorios.simularFallaAlGuardar();

        assertEquals(CodigoCrearPerfil.ERROR_CONEXION_BD,
                crear.crearPerfilDistribuidor(distribuidor("randinas", "DIS-099", "ventas@andinas.co", "900111222-3")).codigo());
        assertTrue(repositorios.personasGuardadas().isEmpty());
    }
}
