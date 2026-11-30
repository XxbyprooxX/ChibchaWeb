package edu.udistrital.ChibchaWeb.presentation.simulado.modelo;

import java.util.ArrayList;
import java.util.List;

public class Distribuidor extends Pagador {
    private String codigoDistribuidor;
    private CategoriaDistribuidor categoria;
    private final List<Venta> ventas = new ArrayList<>();

    public Distribuidor(long id) {
        super(id);
    }

    @Override
    public String getTipoPersona() {
        return "Distribuidor";
    }

    public String getCodigoDistribuidor() { return codigoDistribuidor; }
    public void setCodigoDistribuidor(String codigoDistribuidor) { this.codigoDistribuidor = codigoDistribuidor; }
    public CategoriaDistribuidor getCategoria() { return categoria; }
    public void setCategoria(CategoriaDistribuidor categoria) { this.categoria = categoria; }
    public List<Venta> getVentas() { return ventas; }

    public long getVentasActivas() {
        return ventas.stream().filter(v -> v.getEstado() == EstadoVenta.ACTIVA).count();
    }
}
