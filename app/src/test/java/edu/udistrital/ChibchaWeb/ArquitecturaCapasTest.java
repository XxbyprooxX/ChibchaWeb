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
 * Verifica el orden estricto de capas (ADR-005, CLAUDE.md 4.1 y 4.1.1):
 * GUI (presentation) → Capa de Servicios (application) → Modelo de dominio (domain) → Base de datos (infrastructure).
 * Revisa los imports y los nombres completamente calificados de cada fuente de {@code src/main/java}.
 * El composition root ({@code App}) y el puente transitorio ({@code transicion}, ADR-003) pueden ver todas las capas.
 */
class ArquitecturaCapasTest {
    private static final String BASE = "edu.udistrital.ChibchaWeb.";
    private static final Path FUENTES = Path.of("src/main/java/edu/udistrital/ChibchaWeb");
    private static final Pattern REFERENCIA = Pattern.compile(
            "\\b(edu\\.udistrital\\.ChibchaWeb\\.(domain|application|infrastructure|presentation|transicion)|jakarta\\.persistence|org\\.hibernate)\\b");

    private record Regla(String capa, List<String> prohibidas) {
    }

    private static final List<Regla> REGLAS = List.of(
            new Regla("domain", List.of("application", "infrastructure", "presentation", "transicion", "jakarta.persistence", "org.hibernate")),
            new Regla("application", List.of("infrastructure", "presentation", "transicion", "jakarta.persistence", "org.hibernate")),
            new Regla("infrastructure", List.of("presentation", "transicion")),
            // La base de datos implementa los Repository del dominio; no depende de la Capa de Servicios (ADR-005).
            new Regla("infrastructure/persistence", List.of("application", "presentation", "transicion")),
            new Regla("presentation", List.of("domain", "infrastructure", "transicion", "jakarta.persistence", "org.hibernate")));

    @Test
    void ningunaCapaImportaUnaCapaQueNoLeCorresponde() throws IOException {
        List<String> violaciones = new ArrayList<>();
        for (Regla regla : REGLAS) {
            Path carpeta = FUENTES.resolve(regla.capa());
            if (!Files.isDirectory(carpeta)) {
                continue;
            }
            try (Stream<Path> archivos = Files.walk(carpeta)) {
                for (Path archivo : archivos.filter(p -> p.toString().endsWith(".java")).toList()) {
                    violaciones.addAll(revisar(archivo, regla));
                }
            }
        }
        assertTrue(violaciones.isEmpty(), "Dependencias que saltan el orden de capas (ADR-005):\n"
                + String.join("\n", violaciones));
    }

    @Test
    void laPruebaDetectaUnaDependenciaProhibida() {
        String fuente = "package edu.udistrital.ChibchaWeb.presentation.x;\nimport edu.udistrital.ChibchaWeb.domain.entities.Persona;\n";
        assertTrue(!referencias(fuente).stream().filter(r -> r.startsWith("domain")).toList().isEmpty(),
                "el detector debe reconocer un import del dominio");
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
