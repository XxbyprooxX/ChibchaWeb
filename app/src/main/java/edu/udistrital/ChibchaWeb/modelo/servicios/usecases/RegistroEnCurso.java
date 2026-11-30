package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

/**
 * Formulario de registro abierto (ACC-004): cuenta los rechazos de datos de ACC-005 para la decisión «¿Intentos
 * fallidos < 3?» de DA-ACC-004 (nodo 25, decisión Q2 = a del plan). Se crea uno nuevo cada vez que se muestra el
 * formulario.
 *
 * @trace CU-ACC-004 DA-ACC-004
 */
public final class RegistroEnCurso {
    /** «¿Intentos fallidos < 3?» de DA-ACC-004. */
    static final int MAXIMO_RECHAZOS = 3;

    private int rechazos;

    private RegistroEnCurso() {
    }

    public static RegistroEnCurso nuevo() {
        return new RegistroEnCurso();
    }

    void registrarRechazo() {
        rechazos++;
    }

    /** @trace CU-ACC-004/FE-2: «¿Intentos fallidos < 3?» = No → se cierra y se muestra el inicio. */
    public boolean cerrado() {
        return rechazos >= MAXIMO_RECHAZOS;
    }
}
