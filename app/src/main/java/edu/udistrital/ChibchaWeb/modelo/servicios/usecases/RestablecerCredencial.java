package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.EstadoCuenta;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TipoToken;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TokenSeguridad;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Usuario;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.ErrorAccesoDatos;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioUsuarios;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CodigoRecuperacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoRecuperacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.GeneradorSal;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.Reloj;

import java.util.Objects;
import java.util.Optional;

/**
 * CU-ACC-003, segunda parte ({@code ServicioAutenticacion.restablecerCredencial} del modelo v15). Tras «Abrir el enlace»,
 * «Ingresar nueva contraseña», «Confirmar nueva contraseña» y «Guardar» viene «Actualizar contraseña en el almacén
 * Usuario». Por la decisión R1 = a, antes exige que la confirmación coincida y que la clave sea segura; al guardar,
 * reinicia los intentos y activa la cuenta si estaba bloqueada.
 *
 * @trace CU-ACC-003 DA-ACC-003
 */
public class RestablecerCredencial {
    static final String MENSAJE_CONFIRMACION = "La confirmación no coincide con la nueva contraseña.";
    static final String MENSAJE_ENLACE = "El enlace de recuperación no es válido o ya fue utilizado.";

    private final IRepositorioUsuarios usuarios;
    private final Reloj reloj;
    private final GeneradorSal generadorSal;

    public RestablecerCredencial(IRepositorioUsuarios usuarios, Reloj reloj, GeneradorSal generadorSal) {
        this.usuarios = Objects.requireNonNull(usuarios, "usuarios");
        this.reloj = Objects.requireNonNull(reloj, "reloj");
        this.generadorSal = Objects.requireNonNull(generadorSal, "generadorSal");
    }

    public ResultadoRecuperacion ejecutar(String nombreUsuario, String codigo, String nueva, String confirmacion) {
        if (!Objects.equals(nueva, confirmacion)) {
            // @trace CU-ACC-003/FE-5 (R1 = a): la confirmación debe coincidir (restablecerCredencial del modelo).
            return ResultadoRecuperacion.de(CodigoRecuperacion.DATOS_NO_VALIDOS, MENSAJE_CONFIRMACION);
        }
        if (!Usuario.esCredencialSegura(nueva)) {
            // @trace CU-ACC-003/FE-5 (R1 = a): misma regla de clave segura que ACC-005.
            return ResultadoRecuperacion.de(CodigoRecuperacion.DATOS_NO_VALIDOS, Usuario.MENSAJE_CLAVE);
        }
        try {
            return actualizar(nombreUsuario, codigo, nueva);
        } catch (ErrorAccesoDatos e) {
            // @trace CU-ACC-003/FE-3: «Error al conectar a la base de datos».
            return ResultadoRecuperacion.de(CodigoRecuperacion.ERROR_CONEXION_BD, e.getMessage());
        }
    }

    private ResultadoRecuperacion actualizar(String nombreUsuario, String codigo, String nueva) {
        Optional<Usuario> encontrada = usuarios.buscarPorNombreUsuario(Objects.requireNonNullElse(nombreUsuario, ""));
        Optional<TokenSeguridad> enlace = encontrada
                .flatMap(c -> c.buscarTokenVigente(TipoToken.RECUPERACION_CREDENCIAL, reloj.ahora()))
                .filter(t -> t.coincide(codigo));
        if (enlace.isEmpty()) {
            // @trace CU-ACC-003/FE-4: enlace inexistente, vencido o ya usado.
            return ResultadoRecuperacion.de(CodigoRecuperacion.ENLACE_NO_VALIDO, MENSAJE_ENLACE);
        }
        Usuario cuenta = encontrada.get();
        cuenta.cambiarCredencial(nueva, generadorSal.generar());
        enlace.get().marcarUsado();
        cuenta.reiniciarIntentos();
        if (cuenta.estadoCuenta() == EstadoCuenta.BLOQUEADA) {
            // @trace CU-ACC-003/FA-1 (R1 = a): la cuenta bloqueada por ACC-002 queda activa.
            cuenta.activar();
        }
        usuarios.guardar(cuenta);
        return new ResultadoRecuperacion(CodigoRecuperacion.CLAVE_ACTUALIZADA, "", cuenta.nombreUsuario(), "");
    }
}
