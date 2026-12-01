# Trazabilidad CU-PAG-001 Gestionar Pagos y Facturación

- **Estado:** implementado. Es el menú del módulo y no tiene lógica de negocio propia.
- **Cadena:** CU → DA → modelo de dominio → código → test (ADR-006; sin DS).
- **Decisiones (2026-12-01, por recomendación):** G1–G5 ([plan](../planes/plan-cu-pag.md)).

## Matriz

| Paso de DA-PAG-001 | Elemento del dominio (v15) | Código (clase.método) | Test | Estado |
|---|---|---|---|---|
| 2 Seleccionar «Gestionar Pagos y Facturación» | `ModuloSistema` (módulo PAGOS), `Rol.obtenerModulosHabilitados()` | `BarraLateral` → `Navegador.ir(Rutas.PAGOS)` | `IniciarSesionDesdeLaGuiTest.cuAcc002_fp_cadaRolVeLosMismosModulosQueAntes` | ✓ |
| 3 Mostrar opción Cargar Pago a Tarjeta de Crédito | — | `GestionPagosPanel` → `Rutas.PAG_CARGAR` (PAG-002) | `PagosDesdeLaGuiTest.*` | ✓ |

## Diferencias

| ID | Diferencia | Salida |
|---|---|---|
| AP1 | La pantalla presentada también ofrece «Historial de cobros», que no está en el DA ni es un CU del contrato. | Se deja simulada; muestra la copia de la GUI, que PAG-002 mantiene al día (G4). |
