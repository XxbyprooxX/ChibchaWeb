package edu.udistrital.ChibchaWeb.presentation.simulado.modelo;

public class OpcionDominio {
    private final String url;
    private final int prioridad;
    private boolean valida;

    public OpcionDominio(String url, int prioridad) {
        this.url = url;
        this.prioridad = prioridad;
    }

    public String getUrl() { return url; }
    public int getPrioridad() { return prioridad; }
    public boolean isValida() { return valida; }
    public void setValida(boolean valida) { this.valida = valida; }
}
