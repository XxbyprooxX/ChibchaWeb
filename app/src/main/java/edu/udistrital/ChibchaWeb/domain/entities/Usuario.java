package edu.udistrital.ChibchaWeb.domain.entities;

import java.util.Objects;
import java.util.regex.Pattern;

/**
 * Cuenta de acceso. Por ahora solo lo que usa ACC-005: el nombre de usuario y las reglas de formato de la cuenta
 * (DS-ACC-005). La credencial con hash y sal (RNF-07), el estado y los tokens llegan con ACC-002/ACC-003/ACC-006.
 *
 * @trace dominio:Usuario
 */
public class Usuario extends EntidadBase {
    public static final String MENSAJE_USUARIO =
            "El usuario debe iniciar con una letra y tener entre 4 y 20 caracteres (letras, números, . o _).";
    public static final String MENSAJE_CLAVE =
            "La contraseña debe tener mínimo 8 caracteres, una mayúscula, una minúscula, un número y un símbolo.";
    public static final String MENSAJE_CONFIRMACION = "La confirmación de la contraseña no coincide.";

    private static final Pattern NOMBRE_USUARIO = Pattern.compile("^[a-zA-Z][a-zA-Z0-9._]{3,19}$");
    private static final int LONGITUD_MINIMA_CLAVE = 8;

    private final String nombreUsuario;

    public Usuario(Long id, String nombreUsuario) {
        super(id);
        this.nombreUsuario = Objects.requireNonNull(nombreUsuario, "nombreUsuario").trim();
    }

    public static boolean esNombreUsuarioValido(String nombreUsuario) {
        return nombreUsuario != null && NOMBRE_USUARIO.matcher(nombreUsuario.trim()).matches();
    }

    /** Contraseña segura: mínimo 8 caracteres con mayúscula, minúscula, número y símbolo. */
    public static boolean esCredencialSegura(String credencial) {
        return credencial != null && credencial.length() >= LONGITUD_MINIMA_CLAVE
                && credencial.chars().anyMatch(Character::isUpperCase)
                && credencial.chars().anyMatch(Character::isLowerCase)
                && credencial.chars().anyMatch(Character::isDigit)
                && credencial.chars().anyMatch(c -> !Character.isLetterOrDigit(c));
    }

    public boolean tieneNombreUsuario(String otro) {
        return otro != null && nombreUsuario.equalsIgnoreCase(otro.trim());
    }
}
