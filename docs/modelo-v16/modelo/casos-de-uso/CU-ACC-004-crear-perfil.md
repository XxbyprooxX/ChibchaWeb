<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_01_12_2026_v16.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# CU-ACC-004 Crear Perfil

- **ID estable:** `CU-ACC-004` · **ea_guid:** `{DE6E2F8C-7FBC-45ee-9BE4-9928007BA4C2}`
- **Paquete:** Model / Casos de Uso / Acceso y Seguridad
- **Actores:** _(ninguno directo)_ · por relación: Cliente (vía CU-ACC-001), Usuario (vía CU-ACC-001)
- **Diagrama de actividades:** DA-ACC-004
- **Diagrama de secuencia:** DS-ACC-004, DS-ACC-004.1, DS-ACC-004.2

## Descripción

_El modelo no tiene descripción para este caso de uso._

> Nota vinculada en el modelo: Condición: {El usuario aún no tiene perfil; los datos se validan (ACC-005) y el correo se verifica (ACC-006) antes de crear el perfil de Cliente}

## Precondiciones

_No hay precondiciones en el modelo._

## Postcondiciones

_No hay postcondiciones en el modelo._

## Flujos

_El modelo no tiene escenarios (t_objectscenarios) para este caso de uso._ La lógica paso a paso está en su diagrama de actividades (DA-ACC-004).

## Relaciones

| Relación | Caso de uso |
|---|---|
| «include» → | CU-ACC-005 Validar Datos |
| «include» → | CU-ACC-006 Realizar Autenticacion en Dos Pasos |
| «extend» → | CU-ACC-001 Cargar Interfaz |

## Requisitos relacionados

- RF-01 Crear perfil de cliente (datos personales, sitio Web, modo de pago)
