package edu.udistrital.ChibchaWeb.acceptance;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Conformidad de las pruebas con los diagramas de actividades de la v16 (exportados en
 * {@code docs/modelo-v16/modelo/actividades}): cada camino principal, cada rama de cada decisión y cada evento de
 * interrupción de los 31 CU del alcance está cubierto en {@code trazabilidad/ramas-da.tsv} por pruebas que existen,
 * y la tabla no tiene ramas que ya no estén en el modelo.
 *
 * @trace CLAUDE.md §6.2 (cada rama de un diagrama de actividades tiene test)
 */
class ConformidadDiagramasActividadesTest {
    private static final Set<String> FUERA_DE_ALCANCE = Set.of("DA-DIST-005", "DA-DIST-006", "DA-DIST-007",
            "DA-DOM-003");
    private static final Pattern DECISION = Pattern.compile("^- \\*\\*(\\d+)\\. .*\\*\\*$");
    private static final Pattern GUARDA = Pattern.compile("^ {2}- \\[(.*)] → .*$");
    private static final Pattern EVENTO = Pattern.compile("^\\| (\\d+) \\| Event \\| (.*) \\| .* \\|$");
    private static final String GUI = "GUI:";

    private static final Set<String> ramasDelModelo = new TreeSet<>();
    private static final Set<String> diagramas = new TreeSet<>();
    private static final Map<String, List<String>> cobertura = new HashMap<>();
    private static final List<String> claves = new ArrayList<>();

    @BeforeAll
    static void cargar() throws IOException {
        try (Stream<Path> archivos = Files.list(carpetaActividades())) {
            for (Path archivo : archivos.filter(p -> p.getFileName().toString().startsWith("DA-")).sorted().toList()) {
                String da = archivo.getFileName().toString().replaceAll("^(DA-[A-Z]+-\\d+).*$", "$1");
                if (!FUERA_DE_ALCANCE.contains(da)) {
                    diagramas.add(da);
                    leerDiagrama(da, Files.readAllLines(archivo, StandardCharsets.UTF_8));
                }
            }
        }
        try (InputStream entrada = ConformidadDiagramasActividadesTest.class
                .getResourceAsStream("/trazabilidad/ramas-da.tsv")) {
            String texto = new String(entrada.readAllBytes(), StandardCharsets.UTF_8);
            for (String linea : texto.split("\n")) {
                if (linea.isBlank() || linea.startsWith("#")) {
                    continue;
                }
                String[] c = linea.split("\t");
                String clave = clave(c[0], c[1], c[2], c[3]);
                claves.add(clave);
                cobertura.put(clave, Arrays.stream(c[4].split(",")).map(String::strip).toList());
            }
        }
    }

    private static void leerDiagrama(String da, List<String> lineas) {
        String decision = null;
        boolean enDecisiones = false;
        for (String linea : lineas) {
            if (linea.startsWith("## ")) {
                enDecisiones = linea.equals("## Decisiones");
                continue;
            }
            Matcher m = EVENTO.matcher(linea);
            if (m.matches()) {
                ramasDelModelo.add(clave(da, "EVENTO", m.group(1), m.group(2)));
            }
            if (!enDecisiones) {
                continue;
            }
            Matcher d = DECISION.matcher(linea);
            Matcher g = GUARDA.matcher(linea);
            if (d.matches()) {
                decision = d.group(1);
            } else if (g.matches() && decision != null) {
                ramasDelModelo.add(clave(da, "DECISION", decision, g.group(1)));
            }
        }
    }

    private static String clave(String da, String tipo, String nodo, String rama) {
        return da + " " + tipo + " " + nodo + " [" + rama + "]";
    }

    private static Path carpetaActividades() {
        for (Path p : List.of(Path.of("docs/modelo-v16/modelo/actividades"),
                Path.of("../docs/modelo-v16/modelo/actividades"))) {
            if (Files.isDirectory(p)) {
                return p;
            }
        }
        throw new IllegalStateException("Falta docs/modelo-v16/modelo/actividades (scripts/ea_export.py)");
    }

    @Test
    void losDiagramasDelAlcanceSonLos31CasosDeUso() {
        assertEquals(31, diagramas.size(), "Diagramas de actividades del alcance: " + diagramas);
    }

    @Test
    void cadaDiagramaTieneSuCaminoPrincipalCubierto() {
        List<String> sinCamino = diagramas.stream().filter(da -> !cobertura.containsKey(clave(da, "CAMINO", "0", "FP")))
                .toList();
        assertTrue(sinCamino.isEmpty(), "Diagramas sin prueba de su flujo principal: " + sinCamino);
    }

    @Test
    void cadaRamaYEventoDelModeloTieneCobertura() {
        List<String> faltan = ramasDelModelo.stream().filter(r -> !cobertura.containsKey(r)).toList();
        assertTrue(faltan.isEmpty(), "Ramas o eventos de los DA sin prueba en ramas-da.tsv: " + faltan);
    }

    @Test
    void laTablaNoTieneRamasQueYaNoEstanEnElModelo() {
        List<String> sobran = claves.stream().filter(c -> !c.contains(" CAMINO ") && !ramasDelModelo.contains(c))
                .toList();
        List<String> repetidas = claves.stream().filter(c -> claves.indexOf(c) != claves.lastIndexOf(c)).distinct()
                .toList();
        assertTrue(sobran.isEmpty(), "Filas de ramas-da.tsv que no están en los DA v16: " + sobran);
        assertTrue(repetidas.isEmpty(), "Filas repetidas en ramas-da.tsv: " + repetidas);
    }

    @Test
    void cadaPruebaReferenciadaExisteYEsUnTest() throws Exception {
        List<String> invalidas = new ArrayList<>();
        for (List<String> refs : cobertura.values()) {
            for (String ref : refs) {
                if (!ref.startsWith(GUI) && !esPrueba(ref)) {
                    invalidas.add(ref);
                }
            }
        }
        assertTrue(invalidas.isEmpty(), "Referencias a pruebas que no existen o no son @Test: " + invalidas);
    }

    @Test
    void cadaReferenciaDeInterfazExisteEnLaVista() throws Exception {
        List<String> invalidas = new ArrayList<>();
        for (List<String> refs : cobertura.values()) {
            for (String ref : refs) {
                if (ref.startsWith(GUI) && !existeEnVista(ref.substring(GUI.length()))) {
                    invalidas.add(ref);
                }
            }
        }
        assertTrue(invalidas.isEmpty(), "Referencias a la interfaz que no existen: " + invalidas);
    }

    @Test
    void cadaRamaTieneAlMenosUnaPruebaOUnManejadorDeLaInterfaz() {
        List<String> vacias = cobertura.entrySet().stream()
                .filter(e -> e.getValue().stream().allMatch(String::isBlank)).map(Map.Entry::getKey).toList();
        assertTrue(vacias.isEmpty(), "Ramas sin cobertura: " + vacias);
    }

    private static boolean esPrueba(String ref) throws Exception {
        String[] partes = ref.split("#");
        Optional<Class<?>> clase = buscarClase(raiz("test"), partes[0]);
        return partes.length == 2 && clase.isPresent() && Arrays.stream(clase.get().getDeclaredMethods())
                .anyMatch(m -> m.getName().equals(partes[1]) && m.isAnnotationPresent(Test.class));
    }

    private static boolean existeEnVista(String ref) throws Exception {
        String[] partes = ref.split("#");
        Optional<Class<?>> clase = buscarClase(raiz("main").resolve("edu/udistrital/ChibchaWeb/vista"), partes[0]);
        if (clase.isEmpty()) {
            return false;
        }
        if (partes.length == 1) {
            return true;
        }
        for (Class<?> c = clase.get(); c != null; c = c.getSuperclass()) {
            for (Method m : c.getDeclaredMethods()) {
                if (m.getName().equals(partes[1])) {
                    return true;
                }
            }
        }
        return false;
    }

    private static Path raiz(String conjunto) throws URISyntaxException {
        Path pruebas = Path.of(ConformidadDiagramasActividadesTest.class.getProtectionDomain().getCodeSource()
                .getLocation().toURI());
        return conjunto.equals("test") ? pruebas : pruebas.resolveSibling(conjunto);
    }

    private static Optional<Class<?>> buscarClase(Path carpeta, String nombreSimple) throws Exception {
        Path base = raizDeClases(carpeta);
        try (Stream<Path> archivos = Files.walk(carpeta)) {
            Optional<Path> archivo = archivos.filter(p -> p.getFileName().toString().equals(nombreSimple + ".class"))
                    .findFirst();
            if (archivo.isEmpty()) {
                return Optional.empty();
            }
            String nombre = base.relativize(archivo.get()).toString().replace(".class", "").replace('/', '.')
                    .replace('\\', '.');
            return Optional.of(Class.forName(nombre, false, ConformidadDiagramasActividadesTest.class.getClassLoader()));
        }
    }

    private static Path raizDeClases(Path carpeta) throws URISyntaxException {
        Path test = raiz("test");
        return carpeta.startsWith(test) ? test : raiz("main");
    }
}
