package edu.udistrital.ChibchaWeb.presentation.simulado.modelo;

public class ResultadoValidacion {
    private final CodigoResultadoValidacion codigo;
    private final String mensaje;

    public ResultadoValidacion(CodigoResultadoValidacion codigo, String mensaje) {
        this.codigo = codigo;
        this.mensaje = mensaje;
    }

    public static ResultadoValidacion valido() {
        return new ResultadoValidacion(CodigoResultadoValidacion.DATOS_VALIDOS, "Los datos son válidos.");
    }

    public boolean isValido() { return codigo == CodigoResultadoValidacion.DATOS_VALIDOS; }
    public CodigoResultadoValidacion getCodigo() { return codigo; }
    public String getMensaje() { return mensaje; }
}
