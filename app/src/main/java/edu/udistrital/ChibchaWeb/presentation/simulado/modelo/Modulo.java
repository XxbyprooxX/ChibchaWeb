package edu.udistrital.ChibchaWeb.presentation.simulado.modelo;

import java.util.EnumSet;
import java.util.Set;

/**
 * Módulos funcionales (paquetes de casos de uso) y los roles habilitados para cada uno (RF-31).
 */
public enum Modulo {
    INICIO("Inicio", "IN", "Resumen general de su cuenta", EnumSet.allOf(Rol.class)),
    CLIENTES("Gestión del Cliente", "CL", "Perfil, modo de pago y solicitudes de eliminación",
            EnumSet.of(Rol.CLIENTE, Rol.ADMINISTRADOR)),
    EMPLEADOS("Gestión de Empleados", "EM", "Crear, modificar y eliminar perfiles de empleado",
            EnumSet.of(Rol.ADMINISTRADOR, Rol.RRHH)),
    DISTRIBUIDORES("Distribuidores y Comisiones", "DI", "Perfiles, clasificación y cheques de comisión",
            EnumSet.of(Rol.ADMINISTRADOR, Rol.RRHH)),
    CONSULTAS("Consultas", "CO", "Consultar clientes, distribuidores y empleados",
            EnumSet.allOf(Rol.class)),
    PAGOS("Pagos y Facturación", "PA", "Cargar pagos a tarjeta de crédito",
            EnumSet.of(Rol.EMPLEADO, Rol.RRHH, Rol.SOPORTE, Rol.DISTRIBUIDOR)),
    DOMINIOS("Dominios", "DO", "Registro y transferencia de dominios",
            EnumSet.of(Rol.CLIENTE)),
    SOPORTE("Soporte Técnico", "ST", "Tickets de soporte y niveles de servicio",
            EnumSet.of(Rol.CLIENTE, Rol.SOPORTE)),
    MIGRACION("Migración de Datos", "MI", "Migrar y verificar datos del sistema anterior",
            EnumSet.of(Rol.ADMINISTRADOR));

    private final String titulo;
    private final String sigla;
    private final String descripcion;
    private final Set<Rol> rolesPermitidos;

    Modulo(String titulo, String sigla, String descripcion, Set<Rol> rolesPermitidos) {
        this.titulo = titulo;
        this.sigla = sigla;
        this.descripcion = descripcion;
        this.rolesPermitidos = rolesPermitidos;
    }

    public String getTitulo() { return titulo; }
    public String getSigla() { return sigla; }
    public String getDescripcion() { return descripcion; }

    public boolean permite(Rol rol) {
        return rolesPermitidos.contains(rol);
    }
}
