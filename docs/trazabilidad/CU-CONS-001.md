# Trazabilidad CU-CONS-001 Gestionar Consultas

- **Estado:** implementado. Es el menú del módulo y no tiene lógica de negocio propia.
- **Cadena:** CU → DA → modelo de dominio → código → test (ADR-006; sin DS).
- **Decisiones (2026-12-01, por recomendación):** R1–R4 ([plan](../planes/plan-cu-cons.md)).

## Matriz

| Paso de DA-CONS-001 | Elemento del dominio (v15) | Código (clase.método) | Test | Estado |
|---|---|---|---|---|
| 2 Selecciona «Gestionar Consultas» | `ModuloSistema` (módulo CONSULTAS), `Rol.obtenerModulosHabilitados()` (RF-31) | `BarraLateral` → `Navegador.ir(Rutas.CONSULTAS)` | `IniciarSesionDesdeLaGuiTest.cuAcc002_fp_cadaRolVeLosMismosModulosQueAntes` | ✓ |
| 3 Mostrar opciones: Consultar Cliente, Distribuidor y Empleado | `Rol.obtenerAlcance("CONS-00n")` (permiso y alcance por rol, R1) | `GestionConsultasPanel`; `ConsultasControlador.puedeConsultar*` → `ConsultarCliente/ConsultarDistribuidor/ConsultarEmpleado.alcance` (Proxy) | `ConsultasDesdeLaGuiTest.*` | ✓ |
