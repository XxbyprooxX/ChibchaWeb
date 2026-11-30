package edu.udistrital.ChibchaWeb.presentation.simulado.modelo;

public class TipoIdentificacion extends ItemCatalogo {
    private final String patronFormato;
    private final int longitudMinima;
    private final int longitudMaxima;

    public TipoIdentificacion(String codigo, String nombre, String patronFormato,
                              int longitudMinima, int longitudMaxima) {
        super(codigo, nombre, nombre);
        this.patronFormato = patronFormato;
        this.longitudMinima = longitudMinima;
        this.longitudMaxima = longitudMaxima;
    }

    public boolean esValida(String valor) {
        if (valor == null) {
            return false;
        }
        String limpio = valor.trim();
        return limpio.length() >= longitudMinima && limpio.length() <= longitudMaxima
                && limpio.matches(patronFormato);
    }

    public String getPatronFormato() { return patronFormato; }
    public int getLongitudMinima() { return longitudMinima; }
    public int getLongitudMaxima() { return longitudMaxima; }
}
