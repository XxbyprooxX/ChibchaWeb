import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Parameter;
import java.lang.reflect.Type;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

/**
 * Vuelca la estructura del modelo de dominio compilado (clases, campos, métodos con sus parámetros y literales) en un
 * TSV que lee {@code scripts/generar_qea_v16.py}. Uso, después de {@code gradlew compileJava}:
 *
 * <pre>java scripts/VolcarCodigo.java app/build/classes/java/main &gt; build/codigo-dominio.tsv</pre>
 *
 * Los nombres de los parámetros salen del bytecode: build.gradle compila con {@code -parameters}.
 */
public final class VolcarCodigo {
    private static final String PAQUETE = "edu/udistrital/ChibchaWeb/modelo/dominio";

    private VolcarCodigo() {
    }

    public static void main(String[] args) throws Exception {
        Path raiz = Path.of(args.length > 0 ? args[0] : "app/build/classes/java/main");
        List<Path> clases = new ArrayList<>();
        try (Stream<Path> archivos = Files.walk(raiz.resolve(PAQUETE))) {
            archivos.filter(p -> p.toString().endsWith(".class") && !p.getFileName().toString().contains("$")
                    && !p.getFileName().toString().equals("package-info.class")).sorted().forEach(clases::add);
        }
        try (URLClassLoader cargador = new URLClassLoader(new URL[] {raiz.toUri().toURL()})) {
            for (Path archivo : clases) {
                String nombre = raiz.relativize(archivo).toString().replace(".class", "").replace('/', '.')
                        .replace('\\', '.');
                volcar(Class.forName(nombre, false, cargador));
            }
        }
    }

    private static void volcar(Class<?> c) {
        String tipo = c.isEnum() ? "enum" : c.isInterface() ? "interface" : c.isRecord() ? "record" : "class";
        String padre = c.getSuperclass() == null ? "" : c.getSuperclass().getSimpleName();
        String interfaces = String.join(",", Arrays.stream(c.getInterfaces()).map(Class::getSimpleName).toList());
        String paquete = c.getPackageName().substring(c.getPackageName().lastIndexOf('.') + 1);
        System.out.println(String.join("\t", "C", c.getSimpleName(), tipo,
                String.valueOf(Modifier.isAbstract(c.getModifiers())), padre, interfaces, paquete));
        if (c.isEnum()) {
            for (Object literal : c.getEnumConstants()) {
                System.out.println(String.join("\t", "L", c.getSimpleName(), ((Enum<?>) literal).name()));
            }
        }
        for (Field f : c.getDeclaredFields()) {
            if (f.isSynthetic() || f.isEnumConstant()) {
                continue;
            }
            int m = f.getModifiers();
            System.out.println(String.join("\t", "F", c.getSimpleName(), f.getName(), tipo(f.getGenericType()),
                    visibilidad(m), String.valueOf(Modifier.isStatic(m)), String.valueOf(Modifier.isFinal(m))));
        }
        for (Method x : c.getDeclaredMethods()) {
            if (x.isSynthetic() || x.isBridge() || omitido(c, x)) {
                continue;
            }
            int m = x.getModifiers();
            List<String> parametros = new ArrayList<>();
            for (Parameter p : x.getParameters()) {
                parametros.add(p.getName() + ":" + tipo(p.getParameterizedType()));
            }
            System.out.println(String.join("\t", "M", c.getSimpleName(), x.getName(), tipo(x.getGenericReturnType()),
                    visibilidad(m), String.valueOf(Modifier.isStatic(m)), String.valueOf(Modifier.isAbstract(m)),
                    String.join(";", parametros)));
        }
    }

    private static boolean omitido(Class<?> c, Method x) {
        String n = x.getName();
        return (c.isEnum() && (n.equals("values") || n.equals("valueOf")))
                || (c.isRecord() && (n.equals("equals") || n.equals("hashCode") || n.equals("toString")));
    }

    private static String tipo(Type t) {
        return t.getTypeName().replaceAll("[a-zA-Z0-9_.]*\\.([A-Z][A-Za-z0-9_]*)", "$1").replace('$', '.');
    }

    private static String visibilidad(int m) {
        return Modifier.isPublic(m) ? "Public" : Modifier.isProtected(m) ? "Protected"
                : Modifier.isPrivate(m) ? "Private" : "Package";
    }
}
