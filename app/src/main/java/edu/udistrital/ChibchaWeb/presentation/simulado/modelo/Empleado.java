package edu.udistrital.ChibchaWeb.presentation.simulado.modelo;

public class Empleado extends Persona {
    private String codigoEmpleado;
    private AreaEmpleado area;
    private NivelSoporte nivelSoporte;

    public Empleado(long id) {
        super(id);
    }

    @Override
    public String getTipoPersona() {
        return "Empleado";
    }

    public String getCodigoEmpleado() { return codigoEmpleado; }
    public void setCodigoEmpleado(String codigoEmpleado) { this.codigoEmpleado = codigoEmpleado; }
    public AreaEmpleado getArea() { return area; }
    public void setArea(AreaEmpleado area) { this.area = area; }
    public NivelSoporte getNivelSoporte() { return nivelSoporte; }
    public void setNivelSoporte(NivelSoporte nivelSoporte) { this.nivelSoporte = nivelSoporte; }
}
