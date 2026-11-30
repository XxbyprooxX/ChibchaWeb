package edu.udistrital.ChibchaWeb.presentation.simulado.modelo;

import java.util.ArrayList;
import java.util.List;

public class Cliente extends Pagador {
    private final List<SitioWeb> sitiosWeb = new ArrayList<>();
    private final List<Dominio> dominios = new ArrayList<>();
    private PlanHosting plan;
    private PeriodoPago periodoPago;

    public Cliente(long id) {
        super(id);
    }

    @Override
    public String getTipoPersona() {
        return "Cliente";
    }

    public List<SitioWeb> getSitiosWeb() { return sitiosWeb; }
    public List<Dominio> getDominios() { return dominios; }
    public PlanHosting getPlan() { return plan; }
    public void setPlan(PlanHosting plan) { this.plan = plan; }
    public PeriodoPago getPeriodoPago() { return periodoPago; }
    public void setPeriodoPago(PeriodoPago periodoPago) { this.periodoPago = periodoPago; }
}
