package edu.udistrital.ChibchaWeb.unit.domain;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Parameter;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * El modelo estructural de la v16 (exportado de {@code docs/modelo/fuente/*_v16.qea} a
 * {@code docs/modelo-v16/modelo/estructural.tsv} con {@code scripts/ea_export.py}) y el código del dominio son iguales:
 * todo lo del código (clases, generalizaciones, atributos con su tipo, asociaciones con su multiplicidad, operaciones
 * con sus parámetros y literales) está en el modelo y coincide. En el otro sentido, un elemento del modelo sin código
 * (CU fuera del contrato o no desarrollado) solo se acepta si la v16 lo conserva tal como estaba en la v15, es decir,
 * si está en la sección «Se conserva de la v15 sin código» de {@code docs/modelo-v16/CAMBIOS-v16.md}.
 *
 * <p>Si esta prueba falla, el código se apartó del modelo: o se corrige el código o se regenera la v16 con
 * {@code scripts/generar_qea_v16.py} y se registra la diferencia en {@code docs/modelo/discrepancias.md}.
 *
 * @trace dominio:* ADR-006
 */
class ModeloEstructuralTest {
    private static final String RAIZ = "edu.udistrital.ChibchaWeb.modelo.dominio.";
    private static final List<String> PAQUETES = List.of("entities", "valueobjects", "repositories", "exceptions");
    /** Sesion está en la Capa de Servicios del modelo («Servicios de Aplicacion»), no en el modelo de dominio. */
    private static final Set<String> FUERA_DEL_PAQUETE_DOMINIO = Set.of("Sesion");
    private static final Map<String, String> TIPOS = Map.ofEntries(
            Map.entry("String", "String"), Map.entry("int", "Integer"), Map.entry("Integer", "Integer"),
            Map.entry("long", "Long"), Map.entry("Long", "Long"), Map.entry("boolean", "Boolean"),
            Map.entry("Boolean", "Boolean"), Map.entry("BigDecimal", "Decimal"), Map.entry("LocalDate", "Date"),
            Map.entry("LocalDateTime", "DateTime"), Map.entry("Pattern", "String"));
    private static final Set<List<String>> EQUIVALENTES = Set.of(List.of("Integer", "Long"), List.of("Long", "Integer"),
            List.of("Date", "DateTime"));

    private static final List<String[]> filas = new ArrayList<>();
    private static final Set<String> conservados = new TreeSet<>();
    private static final Map<String, Class<?>> codigo = new LinkedHashMap<>();

    @BeforeAll
    static void cargar() throws IOException, URISyntaxException {
        for (String linea : Files.readAllLines(estructural(), StandardCharsets.UTF_8)) {
            if (!linea.isBlank() && !linea.startsWith("#")) {
                filas.add(linea.split("\t", -1));
            }
        }
        boolean seccion = false;
        for (String linea : Files.readAllLines(estructural().resolveSibling("../CAMBIOS-v16.md").normalize(),
                StandardCharsets.UTF_8)) {
            if (linea.startsWith("## ")) {
                seccion = linea.equals("## Se conserva de la v15 sin código");
            } else if (seccion && linea.startsWith("- ")) {
                conservados.add(linea.substring(2).replaceAll(" \\(.*\\)\\.$", ".").replaceAll("\\.$", ""));
            }
        }
        assertTrue(!conservados.isEmpty(), "Falta la sección «Se conserva de la v15 sin código» en CAMBIOS-v16.md");
        Path clases = Path.of(ModeloEstructuralTest.class.getProtectionDomain().getCodeSource().getLocation().toURI())
                .resolveSibling("main");
        for (String paquete : PAQUETES) {
            Path carpeta = clases.resolve((RAIZ + paquete).replace('.', '/'));
            if (!Files.isDirectory(carpeta)) {
                continue;
            }
            try (Stream<Path> archivos = Files.list(carpeta)) {
                for (Path archivo : archivos.sorted().toList()) {
                    String nombre = archivo.getFileName().toString();
                    if (nombre.endsWith(".class") && !nombre.contains("$") && !nombre.startsWith("package-info")) {
                        Class<?> c = cargarClase(RAIZ + paquete + "." + nombre.replace(".class", ""));
                        codigo.put(c.getSimpleName(), c);
                    }
                }
            }
        }
        assertTrue(codigo.size() > 40, "no se encontraron las clases compiladas del dominio en " + clases);
    }

    private static Path estructural() {
        for (Path p : List.of(Path.of("docs/modelo-v16/modelo/estructural.tsv"),
                Path.of("../docs/modelo-v16/modelo/estructural.tsv"))) {
            if (Files.exists(p)) {
                return p;
            }
        }
        throw new IllegalStateException("Falta docs/modelo-v16/modelo/estructural.tsv (scripts/ea_export.py)");
    }

    private static Class<?> cargarClase(String nombre) {
        try {
            return Class.forName(nombre);
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException(e);
        }
    }

    private static Stream<String[]> filasImplementadas(String tipo) {
        return filas.stream().filter(f -> f[0].equals(tipo) && "si".equals(f[f.length - 1]));
    }

    private static Set<String> clasesDelModelo() {
        TreeSet<String> nombres = new TreeSet<>();
        filasImplementadas("CLASE").forEach(f -> nombres.add(f[1]));
        return nombres;
    }

    /** Miembro del modelo sin código que la v16 conserva de la v15 (o cuya clase entera se conserva). */
    private static boolean conservado(String clase, String miembro) {
        return conservados.contains("`" + clase + "`: " + miembro) || conservados.contains("Clase `" + clase + "`");
    }

    @Test
    void loConservadoDeLaV15SigueSinCodigo() {
        List<String> conCodigo = conservados.stream().filter(t -> t.startsWith("Clase `"))
                .map(t -> t.substring(7, t.length() - 1)).filter(codigo::containsKey).toList();
        assertTrue(conCodigo.isEmpty(), "Clases listadas como conservadas sin código que sí están en el código: "
                + conCodigo);
    }

    // ------------------------------------------------------------------------------------------------- clases
    @Test
    void cadaClaseDelModeloEstaEnElCodigoConSuTipo() {
        List<String> errores = new ArrayList<>();
        filasImplementadas("CLASE").forEach(f -> {
            Class<?> c = codigo.get(f[1]);
            if (c == null) {
                if (!conservados.contains("Clase `" + f[1] + "`")) {
                    errores.add(f[1] + ": está en el modelo y no en el código (ni conservada de la v15)");
                }
                return;
            }
            boolean tipoCorrecto = switch (f[2]) {
                case "Interface" -> c.isInterface();
                case "Enumeration" -> c.isEnum();
                case "DataType" -> c.isRecord() || !c.isInterface();
                default -> !c.isInterface() && !c.isEnum();
            };
            if (!tipoCorrecto) {
                errores.add(f[1] + ": el modelo dice " + f[2]);
            }
            if (f[2].equals("Class") && ("1".equals(f[3]) != Modifier.isAbstract(c.getModifiers()))) {
                errores.add(f[1] + ": abstracta en el modelo = " + f[3]);
            }
        });
        assertTrue(errores.isEmpty(), String.join("\n", errores));
    }

    @Test
    void cadaClaseDelCodigoEstaEnElModelo() {
        Set<String> modelo = clasesDelModelo();
        List<String> faltan = codigo.keySet().stream()
                .filter(n -> !modelo.contains(n) && !FUERA_DEL_PAQUETE_DOMINIO.contains(n)).toList();
        assertTrue(faltan.isEmpty(), "Clases del código que no están en el modelo v16: " + faltan);
    }

    @Test
    void generalizacionesIgualesAlModelo() {
        List<String> errores = new ArrayList<>();
        Set<String> modelo = new TreeSet<>();
        filasImplementadas("PADRE").forEach(f -> {
            modelo.add(f[1] + "->" + f[2]);
            Class<?> c = codigo.get(f[1]);
            if (c != null && padres(c).stream().noneMatch(f[2]::equals)
                    && !conservados.contains("Generalización `" + f[1] + "` → `" + f[2] + "`")) {
                errores.add(f[1] + " no hereda de " + f[2] + " (código: " + padres(c) + ")");
            }
        });
        codigo.forEach((n, c) -> padres(c).stream().filter(codigo::containsKey)
                .filter(p -> !modelo.contains(n + "->" + p))
                .forEach(p -> errores.add(n + " -> " + p + ": generalización del código que no está en el modelo")));
        assertTrue(errores.isEmpty(), String.join("\n", errores));
    }

    private static List<String> padres(Class<?> c) {
        List<String> padres = new ArrayList<>();
        if (c.getSuperclass() != null) {
            padres.add(c.getSuperclass().getSimpleName());
        }
        Arrays.stream(c.getInterfaces()).map(Class::getSimpleName).forEach(padres::add);
        return padres;
    }

    /**
     * Regla UML del modelo v16 (2026-12-02): en el Modelo de Dominio un atributo no se tipa con una Enumeration sino
     * con el tipo con que se guarda (String, el nombre del literal); la «enumeration» queda aparte como catálogo de
     * valores. El código conserva el enum, que debe estar en el modelo como Enumeration.
     */
    private static boolean enumeracionGuardadaComoTexto(String tipoModelo, Class<?> tipoCodigo) {
        return "String".equals(tipoModelo) && tipoCodigo.isEnum() && filas.stream().anyMatch(
                f -> "CLASE".equals(f[0]) && f[1].equals(tipoCodigo.getSimpleName()) && "Enumeration".equals(f[2]));
    }

    // ---------------------------------------------------------------------------------- atributos y asociaciones
    @Test
    void atributosConSuTipoYMultiplicidad() {
        List<String> errores = new ArrayList<>();
        filasImplementadas("ATRIBUTO").forEach(f -> {
            Class<?> c = codigo.get(f[1]);
            Optional<Field> campo = c == null ? Optional.empty() : campo(c, f[2]);
            if (campo.isEmpty()) {
                if (!conservado(f[1], "atributo `" + f[2] + "`")) {
                    errores.add(f[1] + "." + f[2] + ": atributo del modelo que no está en el código");
                }
                return;
            }
            String tipo = tipoModelo(campo.get().getGenericType());
            if (!f[3].equals(tipo) && !EQUIVALENTES.contains(List.of(f[3], tipo))
                    && !enumeracionGuardadaComoTexto(f[3], campo.get().getType())) {
                errores.add(f[1] + "." + f[2] + ": tipo " + f[3] + " en el modelo y " + tipo + " en el código");
            }
            if (muchos(f[4]) != esColeccion(campo.get().getGenericType())) {
                errores.add(f[1] + "." + f[2] + ": multiplicidad [" + f[4] + "] y el código "
                        + (esColeccion(campo.get().getGenericType()) ? "es" : "no es") + " una colección");
            }
        });
        assertTrue(errores.isEmpty(), String.join("\n", errores));
    }

    @Test
    void asociacionesConSuDestinoYMultiplicidad() {
        List<String> errores = new ArrayList<>();
        filasImplementadas("ASOCIACION").forEach(f -> {
            Class<?> c = codigo.get(f[1]);
            Optional<Field> campo = c == null ? Optional.empty() : campo(c, f[2]);
            if (campo.isEmpty()) {
                boolean conservada = conservados.contains("Asociación `" + f[1] + "." + f[2] + "` → `" + f[3] + "` ["
                        + f[4] + "]") || conservado(f[1], "atributo `" + f[2] + "`")
                        || conservados.contains("Clase `" + f[3] + "`");
                if (!conservada) {
                    errores.add(f[1] + "." + f[2] + " → " + f[3] + ": asociación del modelo que no está en el código");
                }
                return;
            }
            String destino = tipoModelo(campo.get().getGenericType());
            if (!f[3].equals(destino)) {
                errores.add(f[1] + "." + f[2] + ": el modelo apunta a " + f[3] + " y el código a " + destino);
            }
            if (muchos(f[4]) != esColeccion(campo.get().getGenericType())) {
                errores.add(f[1] + "." + f[2] + ": multiplicidad [" + f[4] + "] no coincide con el código");
            }
        });
        assertTrue(errores.isEmpty(), String.join("\n", errores));
    }

    @Test
    void cadaCampoDelCodigoEstaEnElModelo() {
        Set<String> modelo = new TreeSet<>();
        filas.stream().filter(f -> f[0].equals("ATRIBUTO") || f[0].equals("ASOCIACION"))
                .forEach(f -> modelo.add(f[1] + "." + f[2]));
        List<String> faltan = new ArrayList<>();
        codigo.forEach((n, c) -> {
            if (FUERA_DEL_PAQUETE_DOMINIO.contains(n) || c.isInterface()) {
                return;
            }
            Arrays.stream(c.getDeclaredFields())
                    .filter(f -> !f.isSynthetic() && !f.isEnumConstant() && !Modifier.isStatic(f.getModifiers()))
                    .filter(f -> !modelo.contains(n + "." + f.getName())).forEach(f -> faltan.add(n + "." + f.getName()));
        });
        assertTrue(faltan.isEmpty(), "Campos del código que no están en el modelo v16: " + faltan);
    }

    /** Multiplicidad con límite superior mayor que 1 (p. ej. 0..*, 1..*, 1..3). */
    private static boolean muchos(String multiplicidad) {
        return multiplicidad.endsWith("*") || multiplicidad.matches(".*\\.\\.([2-9]|\\d{2,})");
    }

    private static Optional<Field> campo(Class<?> c, String nombre) {
        return Arrays.stream(c.getDeclaredFields()).filter(f -> f.getName().equals(nombre)).findFirst();
    }

    private static boolean esColeccion(Type t) {
        return t instanceof ParameterizedType p && p.getRawType() instanceof Class<?> raw
                && (Collection.class.isAssignableFrom(raw) || Map.class.isAssignableFrom(raw));
    }

    static String tipoModelo(Type t) {
        if (t instanceof ParameterizedType p) {
            Type[] args = p.getActualTypeArguments();
            Class<?> raw = (Class<?>) p.getRawType();
            if (Map.class.isAssignableFrom(raw)) {
                return "Map";
            }
            if ((Collection.class.isAssignableFrom(raw) || raw == Optional.class) && args.length == 1) {
                return tipoModelo(args[0]);
            }
            return tipoModelo(raw);
        }
        String simple = t instanceof Class<?> c ? c.getSimpleName() : t.getTypeName();
        return TIPOS.getOrDefault(simple, simple);
    }

    // ---------------------------------------------------------------------------------------- operaciones
    @Test
    void operacionesConSusParametros() {
        List<String> errores = new ArrayList<>();
        filasImplementadas("OPERACION").forEach(f -> {
            Class<?> c = codigo.get(f[1]);
            List<String> params = f[4].isEmpty() ? List.of() : List.of(f[4].split(","));
            boolean existe = c != null && Arrays.stream(c.getDeclaredMethods())
                    .anyMatch(m -> m.getName().equals(f[2]) && nombresParametros(m).equals(params));
            if (!existe && !conservado(f[1], "operación `" + f[2] + "(" + String.join(", ", params) + ")`")) {
                errores.add(f[1] + "." + f[2] + "(" + f[4] + "): operación del modelo que no está en el código");
            }
        });
        assertTrue(errores.isEmpty(), String.join("\n", errores));
    }

    @Test
    void cadaOperacionDelCodigoEstaEnElModelo() {
        Set<String> modelo = new TreeSet<>();
        filas.stream().filter(f -> f[0].equals("OPERACION")).forEach(f -> modelo.add(f[1] + "." + f[2] + "(" + f[4] + ")"));
        List<String> faltan = new ArrayList<>();
        codigo.forEach((n, c) -> {
            if (FUERA_DEL_PAQUETE_DOMINIO.contains(n)) {
                return;
            }
            for (Method m : c.getDeclaredMethods()) {
                String firma = n + "." + m.getName() + "(" + String.join(",", nombresParametros(m)) + ")";
                if (modelable(c, m) && !modelo.contains(firma)) {
                    faltan.add(firma);
                }
            }
        });
        assertTrue(faltan.isEmpty(), "Operaciones del código que no están en el modelo v16: " + faltan);
    }

    /** Lo que el modelo lista: no privado, sin lambdas, sin lectores triviales de un atributo ni métodos de Object. */
    private static boolean modelable(Class<?> c, Method m) {
        String n = m.getName();
        if (m.isSynthetic() || m.isBridge() || Modifier.isPrivate(m.getModifiers()) || n.startsWith("lambda$")
                || Set.of("equals", "hashCode", "toString").contains(n)) {
            return false;
        }
        if (c.isEnum() && Set.of("values", "valueOf").contains(n)) {
            return false;
        }
        boolean lector = m.getParameterCount() == 0 && !Modifier.isStatic(m.getModifiers()) && campo(c, n).isPresent();
        return !lector;
    }

    private static List<String> nombresParametros(Method m) {
        return Arrays.stream(m.getParameters()).map(Parameter::getName).toList();
    }

    // ------------------------------------------------------------------------------------------- literales
    @Test
    void literalesDeLasEnumeraciones() {
        List<String> errores = new ArrayList<>();
        Set<String> modelo = new TreeSet<>();
        filasImplementadas("LITERAL").forEach(f -> {
            modelo.add(f[1] + "." + f[2]);
            Class<?> c = codigo.get(f[1]);
            if ((c == null || !c.isEnum() || Arrays.stream(c.getEnumConstants())
                    .noneMatch(e -> ((Enum<?>) e).name().equals(f[2])))
                    && !conservado(f[1], "literal `" + f[2] + "`") && !conservados.contains("Clase `" + f[1] + "`")) {
                errores.add(f[1] + "." + f[2] + ": literal del modelo que no está en el código");
            }
        });
        codigo.values().stream().filter(Class::isEnum).forEach(c -> Arrays.stream(c.getEnumConstants())
                .map(e -> c.getSimpleName() + "." + ((Enum<?>) e).name()).filter(l -> !modelo.contains(l))
                .forEach(l -> errores.add(l + ": literal del código que no está en el modelo")));
        assertTrue(errores.isEmpty(), String.join("\n", errores));
    }
}
