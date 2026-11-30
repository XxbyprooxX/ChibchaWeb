# ADR-002 Identificadores de casos de uso y diagramas

- **Fecha:** 2026-11-29
- **Estado:** aceptada

## Contexto

`CLAUDE.md` sección 3 propone IDs del tipo `CU-003`, `DS-003` y `DA-003`. El modelo de EA ya numera sus casos
de uso por módulo dentro del nombre (`ACC-002 Iniciar Sesion`, `TCK-001 Gestionar Soporte Tecnico`, …) y nombra
sus diagramas con el mismo código. Ningún elemento tiene alias en EA.

## Decisión

El ID estable es el **prefijo de `CLAUDE.md` + el código del modelo**:

| Artefacto | ID | Ejemplo |
|---|---|---|
| Caso de uso | `CU-<código>` | `CU-ACC-002` |
| Flujos | `CU-<código>/FP`, `/FA-n`, `/FE-n` | `CU-ACC-002/FA-1` |
| Diagrama de secuencia | `DS-<código>` | `DS-ACC-002` |
| Diagrama de actividades | `DA-<código>` | `DA-ACC-002` |
| Requisito funcional | código del modelo | `RF-29` |

- Si en EA se agrega un alias, `scripts/ea_export.py` lo usa para elementos **nuevos**. Los IDs ya asignados no
  cambian, porque `docs/modelo/ids.json` los fija por `ea_guid`.
- Un elemento sin código ni alias recibe el siguiente número libre (`CU-001`, `CU-002`, …).
- Nombres en código (Java): `@trace CU-ACC-002 DS-ACC-002 DA-ACC-002`. Test de aceptación:
  `CuAcc002IniciarSesionTest` con métodos `cuAcc002_fp_...`, `cuAcc002_fa1_...` y `cuAcc002_fe2_...`.
- Ramas: `feature/CU-ACC-002-iniciar-sesion`. Commits: `feat(CU-ACC-002): ...`.

## Alternativas consideradas

- **Renumerar a `CU-001..CU-038`:** cumple al pie de la letra la plantilla, pero rompe la correspondencia con el
  modelo y con los nombres de los diagramas que usa el equipo.
- **Usar el código sin prefijo (`ACC-002`):** más corto, pero pierde el tipo de artefacto en commits y en `@trace`.

## Consecuencias

- `docs/trazabilidad.md`, `docs/modelo/indice.md` y los nombres de archivo usan `CU-<código>`.
- Un cambio de código en EA (p. ej. renombrar `ACC-002` a `ACC-010`) **no** cambia el ID; el script avisa
  si un CU pierde la correspondencia con su DA o DS.
