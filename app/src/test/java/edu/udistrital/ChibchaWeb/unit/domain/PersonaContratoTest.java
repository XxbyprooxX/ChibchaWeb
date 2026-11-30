package edu.udistrital.ChibchaWeb.unit.domain;

import edu.udistrital.ChibchaWeb.dobles.RepositoriosEnMemoria;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Cliente;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Distribuidor;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Empleado;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Persona;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.SitioWeb;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TarjetaCredito;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Usuario;
import edu.udistrital.ChibchaWeb.modelo.dominio.valueobjects.Direccion;
import edu.udistrital.ChibchaWeb.modelo.dominio.valueobjects.InformeEstructura;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.function.BiFunction;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Contrato de Persona (Template Method, CLAUDE.md 5.3 LSP): las mismas pruebas corren contra cada ConcreteClass.
 *
 * @trace dominio:Persona dominio:Cliente dominio:Empleado dominio:Distribuidor CU-ACC-005 DA-ACC-005
 */
class PersonaContratoTest {
    private static final RepositoriosEnMemoria R = RepositoriosEnMemoria.conCatalogos();

    /** Fábrica de un subtipo: (correo, código propio) → persona. */
    static Stream<BiFunction<String, String, Persona>> subtipos() {
        return Stream.of(PersonaContratoTest::cliente, PersonaContratoTest::empleado, PersonaContratoTest::distribuidor);
    }

    @Test
    void elMetodoPlantillaEsFinal() throws NoSuchMethodException {
        Method plantilla = Persona.class.getMethod("verificarEstructura", InformeEstructura.class);
        assertTrue(Modifier.isFinal(plantilla.getModifiers()), "los subtipos no pueden alterar el algoritmo");
    }

    @ParameterizedTest
    @MethodSource("subtipos")
    void unaPersonaCompletaTieneEstructuraValida(BiFunction<String, String, Persona> fabrica) {
        InformeEstructura informe = new InformeEstructura();
        assertTrue(fabrica.apply("ana@correo.co", null).verificarEstructura(informe), informe.errores().toString());
        assertTrue(informe.sinErrores());
    }

    @ParameterizedTest
    @MethodSource("subtipos")
    void losPasosComunesSeAplicanATodosLosSubtipos(BiFunction<String, String, Persona> fabrica) {
        InformeEstructura informe = new InformeEstructura();
        assertFalse(fabrica.apply("sin-arroba", null).verificarEstructura(informe));
        assertEquals(java.util.List.of(Persona.MENSAJE_CORREO), informe.errores());
    }

    @ParameterizedTest
    @MethodSource("subtipos")
    void elPasoEspecificoSeEvaluaSegunElSubtipo(BiFunction<String, String, Persona> fabrica) {
        InformeEstructura informe = new InformeEstructura();
        assertFalse(fabrica.apply("ana@correo.co", "MAL").verificarEstructura(informe));
        assertEquals(1, informe.errores().size(), informe.errores().toString());
    }

    @Test
    void elClienteExigeDireccionSitioYTarjeta() {
        Cliente c = new Cliente(null, R.tipos.get(0), "1012345678", "Ana Pérez", "ana@correo.co", "3001234567",
                new Direccion("", "", "", "", ""), new Usuario(null, "anaperez"));
        InformeEstructura informe = new InformeEstructura();
        assertFalse(c.verificarEstructura(informe));
        assertEquals(java.util.List.of(Cliente.MENSAJE_DIRECCION, Cliente.MENSAJE_SITIO, Cliente.MENSAJE_TARJETA), informe.errores());
    }

    @Test
    void soloElPersonalDeSoporteTieneNivel() {
        Empleado facturacion = new Empleado(null, R.tipos.get(0), "1012345678", "Ana Pérez", "ana@correo.co",
                "3001234567", null, null, "EMP-001", R.areas.get(0), R.niveles.get(0));
        InformeEstructura informe = new InformeEstructura();
        assertFalse(facturacion.verificarEstructura(informe));
        assertEquals(java.util.List.of(Empleado.MENSAJE_NIVEL), informe.errores());
    }

    // "MAL" en el código propio hace fallar solo el paso específico de cada subtipo.
    private static Persona cliente(String correo, String codigo) {
        Direccion direccion = "MAL".equals(codigo) ? new Direccion("", "", "", "", "")
                : new Direccion("Calle 1 # 2-3", "Bogotá", "Cundinamarca", "Colombia", "");
        Cliente c = new Cliente(null, R.tipos.get(0), "1012345678", "Ana Pérez", correo, "3001234567", direccion,
                new Usuario(null, "anaperez"));
        c.agregarSitio(new SitioWeb(null, "", R.planes.get(0), R.periodos.get(0), true));
        c.agregarTarjeta(new TarjetaCredito(null, "4111111111111111", "ANA", 12, 2030, R.franquicias.get(0)));
        return c;
    }

    private static Persona empleado(String correo, String codigo) {
        return new Empleado(null, R.tipos.get(0), "1012345678", "Ana Pérez", correo, "3001234567", null, null,
                codigo == null ? "EMP-001" : codigo, R.areas.get(1), R.niveles.get(0));
    }

    private static Persona distribuidor(String correo, String codigo) {
        return new Distribuidor(null, R.tipos.get(1), "900123456-7", "Redes S.A.S.", correo, "3001234567", null, null,
                codigo == null ? "DIS-001" : codigo, R.categorias.get(1));
    }
}
