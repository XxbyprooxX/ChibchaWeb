package edu.udistrital.ChibchaWeb.unit.domain;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.AlcancePermiso;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.EstadoCuenta;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.GrupoPermisos;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.ModuloSistema;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.ParametroSistema;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Permiso;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.PermisoSimple;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Rol;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Usuario;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.CatalogoIncompleto;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Composite de permisos (Kuchana, Design Approach II) y reglas de la cuenta (RNF-07, intentos).
 *
 * @trace dominio:Permiso dominio:PermisoSimple dominio:GrupoPermisos dominio:Rol dominio:Usuario CU-ACC-002
 */
class PermisosYCuentaTest {
    private static final ModuloSistema CLIENTES = new ModuloSistema(1L, "CLIENTES", "Clientes", 1, "clientes", "CLI-001");
    private static final ModuloSistema EMPLEADOS = new ModuloSistema(2L, "EMPLEADOS", "Empleados", 2, "empleados", "EMP-001");

    static Stream<Permiso> permisos() {
        GrupoPermisos grupo = new GrupoPermisos(1L, "G", "Grupo", CLIENTES);
        grupo.agregar(new PermisoSimple(2L, "CLI-002", "Modificar", CLIENTES, "CLI-002"));
        return Stream.of(new PermisoSimple(3L, "CLI-002", "Modificar", CLIENTES, "CLI-002"), grupo);
    }

    /** Contrato común del Component, para el Leaf y para el Composite (LSP). */
    @ParameterizedTest
    @MethodSource("permisos")
    void todoPermisoResponde_otorga_operaciones_y_modulos(Permiso permiso) {
        assertTrue(permiso.otorga("cli-002"));
        assertFalse(permiso.otorga("EMP-002"));
        assertTrue(permiso.obtenerOperaciones().contains("CLI-002"));
        assertEquals("CLIENTES", permiso.obtenerModulos().get(0).codigo());
    }

    @Test
    void unGrupoAnidadoUneOperacionesYModulosDeSusHijos() {
        GrupoPermisos externo = new GrupoPermisos(1L, "ADMIN", "Administración", CLIENTES);
        GrupoPermisos interno = new GrupoPermisos(2L, "EMP", "Empleados", EMPLEADOS);
        interno.agregar(new PermisoSimple(3L, "EMP-002", "Crear", EMPLEADOS, "EMP-002"));
        externo.agregar(interno);

        assertTrue(externo.otorga("EMP-002"));
        assertEquals(List.of("EMP-002"), externo.obtenerOperaciones());
        assertEquals(List.of("CLIENTES", "EMPLEADOS"), externo.obtenerModulos().stream().map(ModuloSistema::codigo).toList());
        assertEquals(interno, externo.obtenerHijo(0));
        assertThrows(IllegalArgumentException.class, () -> interno.agregar(externo), "un grupo no admite ciclos");
    }

    @Test
    void unPermisoSimpleNoAdmiteHijos() {
        Permiso hoja = new PermisoSimple(1L, "CLI-002", "Modificar", CLIENTES, "CLI-002");
        assertThrows(UnsupportedOperationException.class, () -> hoja.agregar(hoja));
    }

    @Test
    void elRolDevuelveSusModulosSinRepetirYEnOrden() {
        Rol rol = new Rol(1L, "ADMINISTRADOR", "Administrador");
        rol.agregarPermiso(new PermisoSimple(1L, "EMP-002", "Crear", EMPLEADOS, "EMP-002"), AlcancePermiso.TODOS);
        rol.agregarPermiso(new PermisoSimple(2L, "CLI-003", "Eliminar", CLIENTES, "CLI-003"), AlcancePermiso.TODOS);
        rol.agregarPermiso(new PermisoSimple(3L, "CLI-002", "Modificar",
                new ModuloSistema(9L, "CLIENTES", "Clientes", 1, "clientes", "CLI-001"), "CLI-002"), AlcancePermiso.PROPIO);

        assertEquals(List.of("CLIENTES", "EMPLEADOS"), rol.obtenerModulosHabilitados().stream().map(ModuloSistema::codigo).toList());
        assertTrue(rol.tienePermiso("CLI-002"));
        assertEquals(AlcancePermiso.PROPIO, rol.obtenerAlcance("CLI-002").orElseThrow());
    }

    @Test
    void laCredencialSeVerificaConLaSalDeLaCuenta() {
        Rol rol = new Rol(1L, "CLIENTE", "Cliente");
        Usuario a = new Usuario(1L, "ana", Usuario.calcularHash("sal-a", "Clave#2026"), "sal-a", rol, EstadoCuenta.ACTIVA, 0, null);
        Usuario b = new Usuario(2L, "beto", Usuario.calcularHash("sal-b", "Clave#2026"), "sal-b", rol, EstadoCuenta.ACTIVA, 0, null);

        assertTrue(a.verificarCredencial("Clave#2026"));
        assertFalse(a.verificarCredencial("clave#2026"));
        assertFalse(a.mismoHashQue(b), "misma clave, sal distinta, hash distinto");
    }

    @Test
    void conSalVaciaElHashEsElSha256DeLaClave_compatibleConLaGui() throws Exception {
        byte[] sha = java.security.MessageDigest.getInstance("SHA-256")
                .digest("Chibcha2026*".getBytes(java.nio.charset.StandardCharsets.UTF_8));
        assertEquals(java.util.HexFormat.of().formatHex(sha), Usuario.calcularHash("", "Chibcha2026*"));
    }

    @Test
    void controlDeIntentosYBloqueo() {
        Usuario u = new Usuario(1L, "ana", Usuario.calcularHash("s", "x"), "s", new Rol(1L, "CLIENTE", "Cliente"),
                EstadoCuenta.ACTIVA, 0, null);
        for (int i = 0; i < 5; i++) {
            u.registrarIntentoFallido();
        }
        assertTrue(u.superaMaximoIntentos(5));
        assertEquals(0, u.intentosRestantes(5));
        u.bloquear();
        assertFalse(u.estaHabilitado());
        u.registrarAcceso(LocalDateTime.of(2026, 11, 30, 8, 0));
        assertEquals(0, u.intentosFallidos());
    }

    @Test
    void unParametroNoNumericoEsUnCatalogoIncompleto() {
        ParametroSistema maximo = new ParametroSistema(1L, ParametroSistema.MAX_INTENTOS_SESION, "Máximo", "cinco");
        assertThrows(CatalogoIncompleto.class, maximo::comoEntero);
    }
}
