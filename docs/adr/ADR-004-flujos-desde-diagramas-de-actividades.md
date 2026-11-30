# ADR-004 Los flujos de cada caso de uso salen de su diagrama de actividades

- **Fecha:** 2026-11-29
- **Estado:** aceptada (decisión del equipo)

## Contexto

`CLAUDE.md` pide un test por flujo (FP, FA-n, FE-n). En el modelo v15 ningún caso de uso tiene escenarios
(`t_objectscenarios` está vacía), descripción ni pre/postcondiciones: la lógica paso a paso solo está en los
35 diagramas de actividades (ver `docs/modelo/discrepancias.md`).

## Decisión

Para cada CU del contrato, los flujos se derivan de su diagrama de actividades `DA-<código>`:

- **FP:** el camino principal desde el nodo inicial hasta el final de actividad, tomando en cada decisión la
  rama que lleva al resultado exitoso del caso de uso.
- **FA-n:** cada rama de una decisión que no es la del FP y que termina el caso de uso de forma válida
  (p. ej. el usuario cancela o vuelve a intentar).
- **FE-n:** cada rama que termina en un mensaje de error y cada evento de interrupción (p. ej. "Error al
  conectar a la base de datos" dentro de una región interrumpible).
- La numeración n sigue el orden del recorrido en `docs/modelo/actividades/DA-<código>-*.md`.
- Antes de implementar cada CU se listan sus flujos derivados en el plan del CU, para revisarlos.
- Las condiciones del CU que aparecen en notas vinculadas («Condición: {…}») se tratan como precondiciones.

## Alternativas consideradas

- **Completar los escenarios en EA antes de implementar:** más fiel a la plantilla, pero bloquea el desarrollo
  y obliga a una v16 del modelo.

## Consecuencias

- Los nombres de test (`cuAcc005_fp_...`, `cuAcc005_fa1_...`, `cuAcc005_fe1_...`) remiten a ramas concretas del DA.
- Si más adelante se completan los escenarios en EA, mandan los escenarios y se revisa la correspondencia.
