package edu.udistrital.ChibchaWeb.modelo.persistencia.contingencia;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Cliente;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.EstadoCuenta;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.FranquiciaTarjeta;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.PeriodoPago;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.PlanHosting;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Rol;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.SitioWeb;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TarjetaCredito;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TipoIdentificacion;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Usuario;
import edu.udistrital.ChibchaWeb.modelo.dominio.valueobjects.Direccion;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Texto plano de un {@link Cliente} en el archivo de contingencia, antes de cifrarlo: una línea {@code campo=valor} por
 * dato, y una línea por tarjeta y por sitio. Guarda la cuenta con su hash y su sal, nunca la contraseña ni el código de
 * seguridad de la tarjeta. Los catálogos (tipo de identificación, franquicia, plan, periodo y rol) se guardan por su
 * código: al leer vuelven solo con el código, y la sincronización los busca de nuevo en la base de datos.
 *
 * @trace CU-ACC-004/FE-4 dominio:Cliente
 */
final class RegistroContingencia {
    private static final String IGUAL = "=";
    private static final String PARTE = ";";
    private static final String TARJETA = "tarjeta";
    private static final String SITIO = "sitio";
    private static final int SIN_LIMITE = Integer.MAX_VALUE;

    private RegistroContingencia() {
    }

    static String escribir(Cliente c) {
        Usuario cuenta = c.cuenta();
        Map<String, String> datos = new LinkedHashMap<>();
        datos.put("tipoIdentificacion", c.tipoIdentificacion().codigo());
        datos.put("identificacion", c.identificacion());
        datos.put("nombreCompleto", c.nombreCompleto());
        datos.put("correo", c.correo());
        datos.put("telefono", c.telefono());
        c.direccion().ifPresent(d -> datos.put("direccion", String.join(PARTE, limpio(d.linea()), limpio(d.ciudad()),
                limpio(d.departamento()), limpio(d.pais()), limpio(d.codigoPostal()))));
        datos.put("nombreUsuario", cuenta.nombreUsuario());
        datos.put("hashCredencial", cuenta.hashCredencial());
        datos.put("sal", cuenta.sal());
        datos.put("rol", cuenta.rol().map(Rol::codigo).orElse(""));
        StringBuilder texto = new StringBuilder();
        datos.forEach((campo, valor) -> linea(texto, campo, valor));
        c.tarjetas().forEach(t -> linea(texto, TARJETA, String.join(PARTE, t.numero(), limpio(t.nombreTitular()),
                String.valueOf(t.mesVencimiento()), String.valueOf(t.anioVencimiento()), t.franquicia().codigo(),
                String.valueOf(t.esPredeterminada()))));
        c.sitiosWeb().forEach(s -> linea(texto, SITIO, String.join(PARTE, limpio(s.nombre()), s.plan().codigo(),
                s.periodoPago().codigo(), String.valueOf(s.estaActivo()))));
        return texto.toString();
    }

    static Cliente leer(String texto) {
        Map<String, String> datos = new LinkedHashMap<>();
        List<String[]> tarjetas = new ArrayList<>();
        List<String[]> sitios = new ArrayList<>();
        for (String linea : texto.split("\n")) {
            int igual = linea.indexOf(IGUAL);
            if (igual <= 0) {
                continue;
            }
            String campo = linea.substring(0, igual);
            String valor = linea.substring(igual + 1);
            switch (campo) {
                case TARJETA -> tarjetas.add(valor.split(PARTE, -1));
                case SITIO -> sitios.add(valor.split(PARTE, -1));
                default -> datos.put(campo, valor);
            }
        }
        Cliente cliente = new Cliente(null, tipo(datos.get("tipoIdentificacion")), datos.get("identificacion"),
                datos.get("nombreCompleto"), datos.get("correo"), datos.get("telefono"), direccion(datos.get("direccion")),
                cuenta(datos));
        tarjetas.forEach(t -> cliente.agregarTarjeta(new TarjetaCredito(null, t[0], t[1], Integer.parseInt(t[2]),
                Integer.parseInt(t[3]), new FranquiciaTarjeta(null, t[4], t[4], List.of(), 0, List.of()),
                Boolean.parseBoolean(t[5]))));
        sitios.forEach(s -> cliente.agregarSitio(new SitioWeb(null, s[0], new PlanHosting(null, s[1], s[1], BigDecimal.ZERO),
                new PeriodoPago(null, s[2], s[2], 1, BigDecimal.ZERO), Boolean.parseBoolean(s[3]))));
        return cliente;
    }

    private static Usuario cuenta(Map<String, String> datos) {
        String rol = datos.getOrDefault("rol", "");
        return new Usuario(null, datos.get("nombreUsuario"), datos.getOrDefault("hashCredencial", ""),
                datos.getOrDefault("sal", ""), new Rol(null, rol, rol), EstadoCuenta.ACTIVA, 0, null);
    }

    private static TipoIdentificacion tipo(String codigo) {
        return new TipoIdentificacion(null, codigo, codigo, ".*", 0, SIN_LIMITE);
    }

    private static Direccion direccion(String valor) {
        return Optional.ofNullable(valor).map(v -> v.split(PARTE, -1))
                .map(d -> new Direccion(d[0], d[1], d[2], d[3], d[4])).orElse(null);
    }

    /** Un salto de línea en el valor se cambia por un espacio; las partes ya vienen sin separadores. */
    private static void linea(StringBuilder texto, String campo, String valor) {
        texto.append(campo).append(IGUAL).append(valor == null ? "" : valor.replaceAll("[\\r\\n]+", " ")).append('\n');
    }

    /** Los separadores y saltos de línea de una parte se cambian por espacios para no romper el formato. */
    private static String limpio(String valor) {
        return valor == null ? "" : valor.replaceAll("[\\r\\n;]+", " ");
    }
}
