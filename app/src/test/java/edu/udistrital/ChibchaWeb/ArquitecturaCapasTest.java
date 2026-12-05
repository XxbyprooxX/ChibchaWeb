package edu.udistrital.ChibchaWeb;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Verifica el orden estricto de capas (ADR-005) con la estructura MVC de ADR-007 y las tres capas de Fowler dentro
 * del modelo (ADR-008): vista → controlador → modelo.servicios (Service Layer, con sus Gateway de integración en
 * modelo.servicios.integracion) → modelo.dominio (Domain Model) ← modelo.persistencia (Data Source Layer). Revisa los
 * imports y los nombres completamente calificados de cada fuente de {@code src/main/java}. El composition root
 * ({@code App}) y el puente transitorio ({@code transicion}, ADR-003) pueden ver todas las capas.
 */
class ArquitecturaCapasTest {
    private static final String BASE = "edu.udistrital.ChibchaWeb.";
    private static final Path FUENTES = Path.of("src/main/java/edu/udistrital/ChibchaWeb");
    private static final Pattern REFERENCIA = Pattern.compile(
            "\\b(edu\\.udistrital\\.ChibchaWeb\\.(vista|controlador|modelo\\.servicios\\.integracion|modelo\\.servicios"
                    + "|modelo\\.dominio|modelo\\.persistencia|transicion)|jakarta\\.persistence|org\\.hibernate)\\b");
    private static final String JPA = "jakarta.persistence";
    private static final String HIBERNATE = "org.hibernate";
    private static final String INTEGRACION = "modelo.servicios.integracion";

    /** Una capa (carpeta), las capas que no puede usar y las subcarpetas que tienen su propia regla. */
    private record Regla(String capa, List<String> prohibidas, List<String> subcapasAparte) {
        Regla(String capa, List<String> prohibidas) {
            this(capa, prohibidas, List.of());
        }
    }

    private static final List<Regla> REGLAS = List.of(
            // La vista solo usa el controlador (sus puertos y los modelos de pantalla).
            new Regla("vista", List.of("modelo.servicios", "modelo.dominio", "modelo.persistencia", "transicion", JPA,
                    HIBERNATE)),
            // El controlador solo usa la Capa de Servicios.
            new Regla("controlador", List.of("vista", INTEGRACION, "modelo.dominio", "modelo.persistencia",
                    "transicion", JPA, HIBERNATE)),
            // La Capa de Servicios usa el dominio y define puertos; no conoce sus adaptadores de integración.
            new Regla("modelo/servicios", List.of("vista", "controlador", INTEGRACION, "modelo.persistencia",
                    "transicion", JPA, HIBERNATE), List.of("integracion")),
            // Los Gateway/Adapter del borde de la Capa de Servicios implementan sus puertos.
            new Regla("modelo/servicios/integracion", List.of("vista", "controlador", "modelo.persistencia",
                    "transicion", JPA, HIBERNATE)),
            new Regla("modelo/dominio", List.of("vista", "controlador", "modelo.servicios", "modelo.persistencia",
                    "transicion", JPA, HIBERNATE)),
            // La persistencia implementa los Repository del dominio y depende solo de él (y de JPA).
            new Regla("modelo/persistencia", List.of("vista", "controlador", "modelo.servicios", "transicion")));

    @Test
    void ningunaCapaImportaUnaCapaQueNoLeCorresponde() throws IOException {
        List<String> violaciones = new ArrayList<>();
        for (Regla regla : REGLAS) {
            Path carpeta = FUENTES.resolve(regla.capa());
            if (!Files.isDirectory(carpeta)) {
                continue;
            }
            List<Path> aparte = regla.subcapasAparte().stream().map(carpeta::resolve).toList();
            try (Stream<Path> archivos = Files.walk(carpeta)) {
                for (Path archivo : archivos.filter(p -> p.toString().endsWith(".java"))
                        .filter(p -> aparte.stream().noneMatch(p::startsWith)).toList()) {
                    violaciones.addAll(revisar(archivo, regla));
                }
            }
        }
        assertTrue(violaciones.isEmpty(), "Dependencias que saltan el orden de capas (ADR-005):\n"
                + String.join("\n", violaciones));
    }

    @Test
    void laPruebaDetectaUnaDependenciaProhibida() {
        String fuente = "package edu.udistrital.ChibchaWeb.vista.x;\nimport edu.udistrital.ChibchaWeb.modelo.dominio.entities.Persona;\n";
        assertTrue(!referencias(fuente).stream().filter(r -> r.startsWith("modelo.dominio")).toList().isEmpty(),
                "el detector debe reconocer un import del dominio");
    }

    @Test
    void laPruebaDistingueLaIntegracionDelRestoDeLaCapaDeServicios() {
        String fuente = "package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;\n"
                + "import edu.udistrital.ChibchaWeb.modelo.servicios.integracion.RelojDelSistema;\n";
        assertTrue(referencias(fuente).contains(INTEGRACION),
                "el detector debe reconocer un import de un Gateway de integración");
    }

    private static List<String> revisar(Path archivo, Regla regla) throws IOException {
        List<String> violaciones = new ArrayList<>();
        String fuente = Files.readString(archivo, StandardCharsets.UTF_8);
        for (String referencia : referencias(fuente)) {
            for (String prohibida : regla.prohibidas()) {
                if (referencia.equals(prohibida) || referencia.startsWith(prohibida + ".")) {
                    violaciones.add("  " + FUENTES.relativize(archivo) + " (" + regla.capa() + ") usa " + referencia);
                }
            }
        }
        return violaciones;
    }

    /** Capas o librerías a las que se refiere la fuente, sin contar comentarios ni la línea package. */
    private static List<String> referencias(String fuente) {
        String sinComentarios = fuente.replaceAll("(?s)/\\*.*?\\*/", "").replaceAll("//[^\\n]*", "")
                .replaceFirst("(?m)^package [^;]+;", "");
        List<String> encontradas = new ArrayList<>();
        Matcher m = REFERENCIA.matcher(sinComentarios);
        while (m.find()) {
            String r = m.group(1);
            encontradas.add(r.startsWith(BASE) ? r.substring(BASE.length()) : r);
        }
        return encontradas;
    }
}
