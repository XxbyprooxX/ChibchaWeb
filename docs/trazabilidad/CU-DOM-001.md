# Trazabilidad CU-DOM-001 Gestionar Dominios

- **Estado:** implementado. Es el menú del módulo y no tiene lógica de negocio propia.
- **Cadena:** CU → DA → modelo de dominio → código → test (ADR-006; sin DS).
- **Decisiones (2026-12-01, por recomendación):** S1–S5 ([plan](../planes/plan-cu-dom.md)).

## Matriz

| Paso de DA-DOM-001 | Elemento del dominio (v15) | Código (clase.método) | Test | Estado |
|---|---|---|---|---|
| 2 Selecciona «Gestionar Dominio» | `ModuloSistema` (módulo DOMINIOS), `Rol.obtenerModulosHabilitados()` | `BarraLateral` → `Navegador.ir(Rutas.DOMINIOS)` | `IniciarSesionDesdeLaGuiTest.cuAcc002_fp_cadaRolVeLosMismosModulosQueAntes` | ✓ |
| 3 Mostrar opciones: Solicitar Registro de Dominio y Enviar Datos a Registrador de Dominio | — | `GestionDominiosPanel` → `SolicitarRegistroDominioPanel` (DOM-002) y `SolicitudesDominioPanel` (S5: las solicitudes con su XML) | `DominiosDesdeLaGuiTest.*` (DOM-002 deja la solicitud en la lista) | ✓ (S5) |

## Diferencias

| ID | Diferencia | Salida |
|---|---|---|
| AD1 | La pantalla presentada también ofrece «Transferir dominio» (DOM-003, fuera de alcance por la cláusula segunda). | Se deja simulada, sin cambios. |
