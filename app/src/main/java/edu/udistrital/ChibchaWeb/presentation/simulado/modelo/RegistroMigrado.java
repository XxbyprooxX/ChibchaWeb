package edu.udistrital.ChibchaWeb.presentation.simulado.modelo;

public class RegistroMigrado {
    private final String identificadorOrigen;
    private final String entidadDestino;
    private final long identificadorDestino;
    private final String hashOrigen;
    private boolean valido;
    private String observacion;
    private boolean verificado;

    public RegistroMigrado(String identificadorOrigen, String entidadDestino, long identificadorDestino,
                           String hashOrigen, boolean valido, String observacion) {
        this.identificadorOrigen = identificadorOrigen;
        this.entidadDestino = entidadDestino;
        this.identificadorDestino = identificadorDestino;
        this.hashOrigen = hashOrigen;
        this.valido = valido;
        this.observacion = observacion;
    }

    public String getIdentificadorOrigen() { return identificadorOrigen; }
    public String getEntidadDestino() { return entidadDestino; }
    public long getIdentificadorDestino() { return identificadorDestino; }
    public String getHashOrigen() { return hashOrigen; }
    public boolean isValido() { return valido; }
    public void setValido(boolean valido) { this.valido = valido; }
    public String getObservacion() { return observacion; }
    public void setObservacion(String observacion) { this.observacion = observacion; }
    public boolean isVerificado() { return verificado; }
    public void setVerificado(boolean verificado) { this.verificado = verificado; }
}
