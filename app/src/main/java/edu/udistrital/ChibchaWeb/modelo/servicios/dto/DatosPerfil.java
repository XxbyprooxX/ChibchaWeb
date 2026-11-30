package edu.udistrital.ChibchaWeb.modelo.servicios.dto;

/**
 * Contrato de entrada con los datos capturados en los formularios de perfil (DTO, Fowler p. 401). Lleva códigos de
 * catálogo, no objetos del dominio (ADR-005). Campos del modelo v15 más {@code confirmacionCredencial},
 * {@code incluyeCredencial} e {@code incluyeTarjeta} (DS-ACC-005, ver discrepancias.md).
 *
 * @trace CU-ACC-005 CU-ACC-004 CU-CLI-002 CU-EMP-002 CU-EMP-003 CU-DIST-002 CU-DIST-003
 */
public class DatosPerfil {
    public String codigoTipoIdentificacion;
    public String identificacion = "";
    public String nombreCompleto = "";
    public String correo = "";
    public String telefono = "";
    public String direccionLinea = "";
    public String direccionCiudad = "";
    public String direccionDepartamento = "";
    public String direccionPais = "";
    public String direccionCodigoPostal = "";
    public String nombreUsuario = "";
    public String credencial = "";
    public String confirmacionCredencial = "";
    public boolean incluyeCredencial;
    public String codigoArea;
    public Integer numeroNivelSoporte;
    public String codigoEmpleado = "";
    public String codigoDistribuidor = "";
    public String codigoPlan;
    public String codigoPeriodoPago;
    public boolean incluyeTarjeta;
    public String codigoFranquicia;
    public String numeroTarjeta = "";
    public String nombreTitular = "";
    public int mesVencimiento;
    public int anioVencimiento;
    public String codigoSeguridad = "";
}
