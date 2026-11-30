package edu.udistrital.ChibchaWeb.presentation.simulado.servicio;

import edu.udistrital.ChibchaWeb.presentation.puertos.*;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.*;

import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/**
 * ACC-005 Validar Datos: verifica la estructura según el rol, que los datos no estén registrados
 * y, para clientes, la tarjeta de crédito (simulación de API de verificación).
 */
public class ValidadorDatos implements PuertoValidarDatos {
    public static final String MENSAJE_CLAVE =
            "La contraseña debe tener mínimo 8 caracteres, una mayúscula, una minúscula, un número y un símbolo.";
    private static final Pattern CORREO = Pattern.compile("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$");
    private static final Pattern TELEFONO = Pattern.compile("^\\+?\\d{7,13}$");
    private static final Pattern USUARIO = Pattern.compile("^[a-zA-Z][a-zA-Z0-9._]{3,19}$");
    private static final Pattern NOMBRE = Pattern.compile("^[\\p{L} .&'-]{3,80}$");

    private final AlmacenDatos almacen = AlmacenDatos.get();

    public static boolean claveSegura(String clave) {
        return clave != null && clave.length() >= 8 && clave.matches(".*[A-Z].*") && clave.matches(".*[a-z].*")
                && clave.matches(".*\\d.*") && clave.matches(".*[^A-Za-z0-9].*");
    }

    public static boolean luhn(String numero) {
        int suma = 0;
        boolean doble = false;
        for (int i = numero.length() - 1; i >= 0; i--) {
            int d = numero.charAt(i) - '0';
            if (doble) {
                d *= 2;
                if (d > 9) d -= 9;
            }
            suma += d;
            doble = !doble;
        }
        return suma % 10 == 0;
    }

    /**
     * @param rol rol del perfil que se valida
     * @param excluir persona que se está modificando (se excluye de la verificación de duplicados); null al crear
     */
    public ResultadoValidacion validar(DatosPerfil d, Rol rol, Persona excluir) {
        List<String> errores = new ArrayList<>();
        if (d.tipoIdentificacion == null) {
            errores.add("Seleccione el tipo de identificación.");
        } else if (!d.tipoIdentificacion.esValida(d.identificacion)) {
            errores.add("La identificación no cumple el formato de " + d.tipoIdentificacion.getNombre()
                    + " (" + d.tipoIdentificacion.getLongitudMinima() + " a "
                    + d.tipoIdentificacion.getLongitudMaxima() + " caracteres).");
        }
        if (!NOMBRE.matcher(d.nombreCompleto.trim()).matches()) {
            errores.add("El nombre completo debe tener entre 3 y 80 letras.");
        }
        if (!CORREO.matcher(d.correo.trim()).matches()) {
            errores.add("El correo electrónico no tiene un formato válido.");
        }
        if (!TELEFONO.matcher(d.telefono.trim()).matches()) {
            errores.add("El teléfono debe contener entre 7 y 13 dígitos.");
        }
        if (!USUARIO.matcher(d.nombreUsuario.trim()).matches()) {
            errores.add("El usuario debe iniciar con una letra y tener entre 4 y 20 caracteres (letras, números, . o _).");
        }
        if (d.incluyeCredencial) {
            if (!claveSegura(d.credencial)) {
                errores.add(MENSAJE_CLAVE);
            } else if (!d.credencial.equals(d.confirmacionCredencial)) {
                errores.add("La confirmación de la contraseña no coincide.");
            }
        }
        if (rol == Rol.CLIENTE) {
            if (d.direccion.getLinea().isBlank() || d.direccion.getCiudad().isBlank()) {
                errores.add("La dirección y la ciudad son obligatorias para clientes.");
            }
            if (d.plan == null || d.periodoPago == null) {
                errores.add("Seleccione el paquete de hosting y el plan de pago.");
            }
        }
        if (rol.esEmpleado()) {
            if (!d.codigoEmpleado.trim().matches("^EMP-\\d{3}$")) {
                errores.add("El ID de empleado debe tener el formato EMP-000.");
            }
            if (d.area == null) {
                errores.add("Seleccione el rol dentro de la empresa.");
            }
        }
        if (rol == Rol.DISTRIBUIDOR && !d.codigoDistribuidor.trim().matches("^DIS-\\d{3}$")) {
            errores.add("El ID de distribuidor debe tener el formato DIS-000.");
        }
        if (!errores.isEmpty()) {
            return new ResultadoValidacion(CodigoResultadoValidacion.ESTRUCTURA_NO_VALIDA, String.join("\n", errores));
        }

        try {
            almacen.verificarConexion();
        } catch (ExcepcionBaseDatos e) {
            return new ResultadoValidacion(CodigoResultadoValidacion.ERROR_CONEXION_BD, e.getMessage());
        }
        List<String> duplicados = new ArrayList<>();
        for (Persona p : almacen.todasLasPersonas()) {
            if (p == excluir) continue;
            if (p.getIdentificacion().equalsIgnoreCase(d.identificacion.trim())) duplicados.add("identificación");
            if (p.getCorreo().equalsIgnoreCase(d.correo.trim())) duplicados.add("correo electrónico");
            if (p.getNombreUsuario().equalsIgnoreCase(d.nombreUsuario.trim())) duplicados.add("usuario");
        }
        for (Empleado e : almacen.empleados) {
            if (e != excluir && e.getCodigoEmpleado().equalsIgnoreCase(d.codigoEmpleado.trim()) && rol.esEmpleado()) {
                duplicados.add("ID de empleado");
            }
        }
        for (Distribuidor ds : almacen.distribuidores) {
            if (ds != excluir && ds.getCodigoDistribuidor().equalsIgnoreCase(d.codigoDistribuidor.trim())
                    && rol == Rol.DISTRIBUIDOR) {
                duplicados.add("ID de distribuidor");
            }
        }
        if (!duplicados.isEmpty()) {
            return new ResultadoValidacion(CodigoResultadoValidacion.DATOS_YA_REGISTRADOS,
                    "Ya existe un perfil registrado con: " + String.join(", ", duplicados.stream().distinct().toList()) + ".");
        }

        if (rol == Rol.CLIENTE && d.incluyeTarjeta) {
            String tarjeta = validarTarjeta(d);
            if (tarjeta != null) {
                return new ResultadoValidacion(CodigoResultadoValidacion.TARJETA_NO_VALIDA, tarjeta);
            }
        }
        return ResultadoValidacion.valido();
    }

    /** Simulación de la API externa de verificación de tarjetas. Devuelve null si es válida. */
    public String validarTarjeta(DatosPerfil d) {
        String numero = d.numeroTarjeta.replaceAll("[\\s-]", "");
        if (d.franquicia == null) return "Seleccione la franquicia de la tarjeta (VISA, MASTERCARD o DINERS).";
        if (!numero.matches("\\d+")) return "El número de tarjeta solo debe contener dígitos.";
        if (!d.franquicia.longitudValida(numero.length())) return "La longitud del número no corresponde a " + d.franquicia.getNombre() + ".";
        if (!d.franquicia.prefijoValido(numero)) return "El número no corresponde a una tarjeta " + d.franquicia.getNombre() + ".";
        if (!luhn(numero)) return "El número de tarjeta no supera la verificación de dígito de control.";
        if (d.nombreTitular.isBlank()) return "Ingrese el nombre del titular de la tarjeta.";
        if (d.mesVencimiento < 1 || d.mesVencimiento > 12) return "Mes de vencimiento inválido.";
        if (YearMonth.of(d.anioVencimiento, d.mesVencimiento).isBefore(YearMonth.now())) return "La tarjeta está vencida.";
        if (!d.codigoSeguridad.matches("\\d{" + d.franquicia.getLongitudCodigoSeguridad() + "}")) {
            return "El código de seguridad debe tener " + d.franquicia.getLongitudCodigoSeguridad() + " dígitos.";
        }
        return null;
    }
}
