# Trazabilidad CU-DIST-001 Gestionar Distribuidores y Comisiones

- **Estado:** implementado. Es el menú del módulo y no tiene lógica de negocio propia.
- **Cadena:** CU → DA → modelo de dominio → código → test (ADR-006; sin DS).
- **Decisiones (2026-12-01, por recomendación):** T1–T5 ([plan](../planes/plan-cu-dist.md)).
- Lo extienden DIST-002, DIST-003 y DIST-004. «Generar Cheque» es DIST-005, que está fuera de alcance (cláusula segunda) y sigue simulado (T5 = a).

## Matriz

| Paso de DA-DIST-001 | Elemento del dominio (v15) | Código (clase.método) | Test | Estado |
|---|---|---|---|---|
| 2 Selecciona «Gestionar Distribuidor» | `ModuloSistema` (módulo DISTRIBUIDORES), `Rol.obtenerModulosHabilitados()` (RF-31, ACC-002) | `BarraLateral` → `Navegador.ir(Rutas.DISTRIBUIDORES)` | `IniciarSesionDesdeLaGuiTest.cuAcc002_fp_cadaRolVeLosMismosModulosQueAntes` | ✓ |
| 3 Mostrar opciones: Crear, Modificar, Eliminar y Generar Cheque | puntos de extensión de DIST-002, DIST-003, DIST-004 (y DIST-005, fuera de alcance) | `GestionDistribuidoresPanel` | `CuDist002…`, `CuDist003…`, `CuDist004…`, `GestionDistribuidoresDesdeLaGuiTest.*` | ✓ (T5: Generar Cheque simulado) |
