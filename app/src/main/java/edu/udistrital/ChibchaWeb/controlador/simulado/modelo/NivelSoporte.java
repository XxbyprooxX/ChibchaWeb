package edu.udistrital.ChibchaWeb.controlador.simulado.modelo;

public class NivelSoporte extends ItemCatalogo {
    private final int numero;

    public NivelSoporte(int numero, String descripcion) {
        super("N" + numero, "Nivel " + numero, descripcion);
        this.numero = numero;
    }

    public int getNumero() { return numero; }
}
