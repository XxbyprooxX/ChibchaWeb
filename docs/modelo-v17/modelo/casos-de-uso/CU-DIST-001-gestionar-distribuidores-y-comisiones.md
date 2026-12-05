<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_05_12_2026_v17.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# CU-DIST-001 Gestionar Distribuidores y Comisiones

- **ID estable:** `CU-DIST-001` · **ea_guid:** `{63CFC812-7192-4ff9-8B1B-3B17AB5D306D}`
- **Paquete:** Model / Casos de Uso / Distribuidores y Comisiones
- **Actores:** Administrador, Personal RR.HH.
- **Diagrama de actividades:** DA-DIST-001
- **Diagrama de secuencia:** _(no hay)_

## Descripción

_El modelo no tiene descripción para este caso de uso._

## Precondiciones

_No hay precondiciones en el modelo._

## Postcondiciones

_No hay postcondiciones en el modelo._

## Flujos

_El modelo no tiene escenarios (t_objectscenarios) para este caso de uso._ La lógica paso a paso está en su diagrama de actividades (DA-DIST-001).

## Relaciones

| Relación | Caso de uso |
|---|---|
| ← «extend» desde | CU-DIST-002 Crear Perfil Distribuidor |
| ← «extend» desde | CU-DIST-003 Modificar Perfil Distribuidor |
| ← «extend» desde | CU-DIST-004 Eliminar Perfil Distribuidor |
| ← «extend» desde | CU-DIST-005 Generar Cheque a Distribuidor |

## Requisitos relacionados

- RF-08 Crear perfil de distribuidor
- RF-09 Modificar perfil de distribuidor
- RF-10 Eliminar perfil de distribuidor
- RF-11 Clasificar al distribuidor como Básico o Premium según cantidad de dominios
- RF-21 Calcular la comisión del distribuidor (10% Básico / 15% Premium)
- RF-22 Generar el cheque de pago de comisión al distribuidor
