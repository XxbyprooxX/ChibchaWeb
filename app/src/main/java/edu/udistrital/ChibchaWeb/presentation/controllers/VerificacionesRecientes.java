package edu.udistrital.ChibchaWeb.presentation.controllers;

import edu.udistrital.ChibchaWeb.application.usecases.VerificacionEnCurso;

import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Último diálogo de verificación (ACC-006) abierto para cada correo. ACC-004 lo consulta al guardar, porque el
 * formulario de registro y el diálogo de verificación usan puertos distintos de la GUI (decisión P1 = A).
 *
 * @trace CU-ACC-004 CU-ACC-006
 */
public class VerificacionesRecientes {
    private final Map<String, VerificacionEnCurso> porCorreo = new ConcurrentHashMap<>();

    public void registrar(VerificacionEnCurso verificacion) {
        porCorreo.put(clave(verificacion.correo()), verificacion);
    }

    public Optional<VerificacionEnCurso> ultimaPara(String correo) {
        return Optional.ofNullable(porCorreo.get(clave(correo)));
    }

    private static String clave(String correo) {
        return correo == null ? "" : correo.trim().toLowerCase(Locale.ROOT);
    }
}
