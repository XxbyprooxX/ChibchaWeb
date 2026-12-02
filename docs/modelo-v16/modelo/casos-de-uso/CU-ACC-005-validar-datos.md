<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_01_12_2026_v16.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# CU-ACC-005 Validar Datos

- **ID estable:** `CU-ACC-005` · **ea_guid:** `{EC8EA740-DF7A-491f-A732-1CAEE638AA73}`
- **Paquete:** Model / Casos de Uso / Acceso y Seguridad
- **Actores:** _(ninguno directo)_ · por relación: Administrador (vía CU-EMP-001), Cliente (vía CU-ACC-001), Personal RR.HH. (vía CU-EMP-001), Usuario (vía CU-ACC-001)
- **Diagrama de actividades:** DA-ACC-005
- **Diagrama de secuencia:** DS-ACC-005, DS-ACC-005.1, DS-ACC-005.2

## Descripción

_El modelo no tiene descripción para este caso de uso._

## Precondiciones

_No hay precondiciones en el modelo._

## Postcondiciones

_No hay postcondiciones en el modelo._

## Flujos

_El modelo no tiene escenarios (t_objectscenarios) para este caso de uso._ La lógica paso a paso está en su diagrama de actividades (DA-ACC-005).

## Relaciones

| Relación | Caso de uso |
|---|---|
| ← «include» desde | CU-ACC-004 Crear Perfil |
| ← «include» desde | CU-CLI-002 Modificar Perfil Cliente |
| ← «include» desde | CU-DIST-002 Crear Perfil Distribuidor |
| ← «include» desde | CU-DIST-003 Modificar Perfil Distribuidor |
| ← «include» desde | CU-EMP-002 Crear Perfil Empleado |
| ← «include» desde | CU-EMP-003 Modificar Perfil Empleado |

## Requisitos relacionados

- RF-04 Validar dirección y tarjeta de crédito del cliente antes de persistir en la base de datos
