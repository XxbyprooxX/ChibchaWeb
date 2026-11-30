package edu.udistrital.ChibchaWeb.presentation.simulado.modelo;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class LoteMigracion {
    private final long id;
    private final LocalDateTime fechaEjecucion;
    private final String sistemaOrigen;
    private EstadoMigracion estado = EstadoMigracion.EN_PROCESO;
    private int totalLeidos;
    private int totalMigrados;
    private int totalRechazados;
    private final List<RegistroMigrado> registros = new ArrayList<>();

    public LoteMigracion(long id, LocalDateTime fechaEjecucion, String sistemaOrigen) {
        this.id = id;
        this.fechaEjecucion = fechaEjecucion;
        this.sistemaOrigen = sistemaOrigen;
    }

    public long getId() { return id; }
    public String getCodigo() { return String.format("LOTE-%04d", id); }
    public LocalDateTime getFechaEjecucion() { return fechaEjecucion; }
    public String getSistemaOrigen() { return sistemaOrigen; }
    public EstadoMigracion getEstado() { return estado; }
    public void setEstado(EstadoMigracion estado) { this.estado = estado; }
    public int getTotalLeidos() { return totalLeidos; }
    public void setTotalLeidos(int totalLeidos) { this.totalLeidos = totalLeidos; }
    public int getTotalMigrados() { return totalMigrados; }
    public void setTotalMigrados(int totalMigrados) { this.totalMigrados = totalMigrados; }
    public int getTotalRechazados() { return totalRechazados; }
    public void setTotalRechazados(int totalRechazados) { this.totalRechazados = totalRechazados; }
    public List<RegistroMigrado> getRegistros() { return registros; }

    @Override
    public String toString() {
        return getCodigo() + " · " + sistemaOrigen;
    }
}
