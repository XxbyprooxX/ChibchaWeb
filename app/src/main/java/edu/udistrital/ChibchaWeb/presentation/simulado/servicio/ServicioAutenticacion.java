package edu.udistrital.ChibchaWeb.presentation.simulado.servicio;

import edu.udistrital.ChibchaWeb.presentation.puertos.*;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.EstadoCuenta;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Usuario;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/** ACC-002 Iniciar Sesión y ACC-003 Recuperar Contraseña. */
public class ServicioAutenticacion implements PuertoIniciarSesion, PuertoRecuperarContrasena {
    public static final int MAX_INTENTOS = 5;
    private final AlmacenDatos almacen = AlmacenDatos.get();
    private final Map<String, Usuario> tokensRecuperacion = new HashMap<>();

    public Usuario iniciarSesion(String nombreUsuario, char[] clave) throws ExcepcionBaseDatos, ExcepcionNegocio {
        almacen.verificarConexion();
        Optional<Usuario> encontrado = almacen.buscarUsuario(nombreUsuario);
        if (encontrado.isEmpty()) {
            throw new ExcepcionNegocio("Usuario o contraseña incorrectos.");
        }
        Usuario u = encontrado.get();
        if (u.getEstadoCuenta() == EstadoCuenta.BLOQUEADA) {
            throw new ExcepcionNegocio("La cuenta está bloqueada por exceso de intentos fallidos. "
                    + "Utilice la opción Recuperar Contraseña.");
        }
        if (u.getEstadoCuenta() == EstadoCuenta.INACTIVA) {
            throw new ExcepcionNegocio("La cuenta se encuentra inactiva.");
        }
        if (!u.getHashCredencial().equals(Seguridad.hash(new String(clave)))) {
            u.setIntentosFallidos(u.getIntentosFallidos() + 1);
            if (u.getIntentosFallidos() >= MAX_INTENTOS) {
                u.setEstadoCuenta(EstadoCuenta.BLOQUEADA);
                throw new ExcepcionNegocio("Se superó el número máximo de intentos. La cuenta ha sido bloqueada.");
            }
            throw new ExcepcionNegocio("Usuario o contraseña incorrectos. Intentos restantes: "
                    + (MAX_INTENTOS - u.getIntentosFallidos()));
        }
        u.setIntentosFallidos(0);
        u.setFechaUltimoAcceso(LocalDateTime.now());
        Sesion.iniciar(u);
        return u;
    }

    public void cerrarSesion() {
        Sesion.cerrar();
    }

    /** Busca la cuenta, genera el enlace (token) y lo envía al correo registrado. */
    public String solicitarRecuperacion(String correoOUsuario)
            throws ExcepcionBaseDatos, ExcepcionNegocio, ExcepcionRed {
        almacen.verificarConexion();
        Usuario u = almacen.buscarUsuario(correoOUsuario)
                .orElseThrow(() -> new ExcepcionNegocio("No se encontró una cuenta asociada a \""
                        + correoOUsuario + "\"."));
        String token = Seguridad.codigoAlfanumerico(10);
        tokensRecuperacion.put(token, u);
        NotificadorCorreo.enviar(u.getPersona().getCorreo(), "Recuperación de contraseña ChibchaWeb",
                "Abra el enlace https://chibchaweb.co/recuperar?token=" + token + " para definir una nueva contraseña.");
        return token;
    }

    public String correoDeToken(String token) {
        Usuario u = tokensRecuperacion.get(token);
        return u == null ? "" : u.getPersona().getCorreo();
    }

    public void cambiarContrasena(String token, char[] nueva, char[] confirmacion)
            throws ExcepcionBaseDatos, ExcepcionNegocio {
        Usuario u = tokensRecuperacion.get(token);
        if (u == null) {
            throw new ExcepcionNegocio("El enlace de recuperación no es válido o ya fue utilizado.");
        }
        String clave = new String(nueva);
        if (!clave.equals(new String(confirmacion))) {
            throw new ExcepcionNegocio("La confirmación no coincide con la nueva contraseña.");
        }
        if (!ValidadorDatos.claveSegura(clave)) {
            throw new ExcepcionNegocio(ValidadorDatos.MENSAJE_CLAVE);
        }
        almacen.verificarConexion();
        u.setHashCredencial(Seguridad.hash(clave));
        u.setIntentosFallidos(0);
        if (u.getEstadoCuenta() == EstadoCuenta.BLOQUEADA) {
            u.setEstadoCuenta(EstadoCuenta.ACTIVA);
        }
        tokensRecuperacion.remove(token);
    }
}
