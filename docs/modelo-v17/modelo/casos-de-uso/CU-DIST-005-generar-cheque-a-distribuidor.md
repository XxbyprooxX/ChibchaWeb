<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_05_12_2026_v17.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# CU-DIST-005 Generar Cheque a Distribuidor

- **ID estable:** `CU-DIST-005` · **ea_guid:** `{98DC1031-2EA0-4fb6-9530-F13B742E7C5E}`
- **Paquete:** Model / Casos de Uso / Distribuidores y Comisiones
- **Estereotipo:** fuera de alcance
- **Actores:** _(ninguno directo)_ · por relación: Administrador (vía CU-DIST-001), Personal RR.HH. (vía CU-DIST-001)
- **Diagrama de actividades:** DA-DIST-005
- **Diagrama de secuencia:** _(no hay)_

## Descripción

v17 «fuera de alcance»: pertenece a un caso de uso de la cláusula segunda del contrato (DIST-005…007, DOM-003 o MIG-001…003). Se conserva para una iteración futura y no se desarrolla en esta (decisión D4 del 05/12/2026).

## Precondiciones

_No hay precondiciones en el modelo._

## Postcondiciones

_No hay postcondiciones en el modelo._

## Flujos

_El modelo no tiene escenarios (t_objectscenarios) para este caso de uso._ La lógica paso a paso está en su diagrama de actividades (DA-DIST-005).

## Relaciones

| Relación | Caso de uso |
|---|---|
| «include» → | CU-DIST-006 Calcular Comision de Distribuidor |
| «include» → | CU-DIST-007 Clasificar Distribuidor |
| «extend» → | CU-DIST-001 Gestionar Distribuidores y Comisiones |

## Requisitos relacionados

- RF-11 Clasificar al distribuidor como Básico o Premium según cantidad de dominios
- RF-21 Calcular la comisión del distribuidor (10% Básico / 15% Premium)
- RF-22 Generar el cheque de pago de comisión al distribuidor
