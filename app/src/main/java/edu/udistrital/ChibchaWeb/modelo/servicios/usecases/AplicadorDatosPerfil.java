package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Persona;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TipoIdentificacion;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Usuario;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.CatalogoIncompleto;
import edu.udistrital.ChibchaWeb.modelo.dominio.valueobjects.Direccion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.DatosPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.GeneradorSal;

/**
 * Pasos comunes al modificar un perfil ya validado por ACC-005 (CLI-002, EMP-003; decisiones U1 = a y V1 = a): los
 * datos personales y la cuenta (nombre de usuario y, si se diligenció, contraseña nueva con sal nueva, RNF-07).
 *
 * @trace CU-CLI-002 CU-EMP-003
 */
final class AplicadorDatosPerfil {
    private AplicadorDatosPerfil() {
    }

    static void aplicarDatosPersonales(Persona persona, DatosPerfil d, CatalogosPerfil catalogos) {
        TipoIdentificacion tipo = catalogos.tiposIdentificacion().buscarPorCodigo(d.codigoTipoIdentificacion)
                .orElseThrow(() -> new CatalogoIncompleto("Falta el tipo de identificación " + d.codigoTipoIdentificacion + "."));
        persona.actualizarDatosPersonales(tipo, d.identificacion, d.nombreCompleto, d.correo, d.telefono,
                new Direccion(d.direccionLinea, d.direccionCiudad, d.direccionDepartamento, d.direccionPais,
                        d.direccionCodigoPostal));
    }

    /** @return {@code true} si cambió la contraseña */
    static boolean aplicarCuenta(Usuario cuenta, DatosPerfil d, GeneradorSal generadorSal) {
        if (d.nombreUsuario != null && !d.nombreUsuario.isBlank() && !cuenta.nombreUsuario().equals(d.nombreUsuario.trim())) {
            cuenta.cambiarNombreUsuario(d.nombreUsuario);
        }
        if (d.incluyeCredencial && d.credencial != null && !d.credencial.isEmpty()) {
            cuenta.cambiarCredencial(d.credencial, generadorSal.generar());
            return true;
        }
        return false;
    }
}
