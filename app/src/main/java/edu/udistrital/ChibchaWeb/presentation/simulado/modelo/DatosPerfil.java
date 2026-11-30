package edu.udistrital.ChibchaWeb.presentation.simulado.modelo;

/** Contrato (DTO) con los datos capturados en los formularios de perfil. */
public class DatosPerfil {
    public TipoIdentificacion tipoIdentificacion;
    public String identificacion = "";
    public String nombreCompleto = "";
    public String correo = "";
    public String telefono = "";
    public Direccion direccion = new Direccion();
    public String nombreUsuario = "";
    public String credencial = "";
    public String confirmacionCredencial = "";
    public AreaEmpleado area;
    public NivelSoporte nivelSoporte;
    public String codigoEmpleado = "";
    public String codigoDistribuidor = "";
    public PlanHosting plan;
    public PeriodoPago periodoPago;
    public FranquiciaTarjeta franquicia;
    public String numeroTarjeta = "";
    public String nombreTitular = "";
    public int mesVencimiento;
    public int anioVencimiento;
    public String codigoSeguridad = "";
    public boolean incluyeTarjeta;
    public boolean incluyeCredencial;
}
