package edu.udistrital.ChibchaWeb.modelo.dominio.valueobjects;

import java.util.ArrayList;
import java.util.List;

/**
 * Recoge el motivo de cada paso del método plantilla {@code Persona.verificarEstructura()} que no se cumple, para que
 * ACC-005 devuelva el detalle legible que pide {@code ResultadoValidacion.mensaje}.
 *
 * @trace CU-ACC-005 DA-ACC-005
 */
public final class InformeEstructura {
    private final List<String> errores = new ArrayList<>();

    /** Registra el mensaje si la condición no se cumple y devuelve la condición. */
    public boolean exigir(boolean condicion, String mensaje) {
        if (!condicion && !errores.contains(mensaje)) {
            errores.add(mensaje);
        }
        return condicion;
    }

    public boolean sinErrores() {
        return errores.isEmpty();
    }

    public List<String> errores() {
        return List.copyOf(errores);
    }
}
