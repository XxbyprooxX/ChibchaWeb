<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_05_12_2026_v17.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DA-CONS-001 Gestionar Consultas

- **ID estable:** `DA-CONS-001` · **ea_guid:** `{853C5C6E-1618-BDA6-A021-5576344B4484}`
- **Paquete:** Model / Diagrama de actividades / Consultas / CONS-001 Gestionar Consultas
- **Caso de uso:** CU-CONS-001 Gestionar Consultas

## Carriles

- **Actor:** nodos 1, 2
- **Sistema:** nodos 3, 4

## Nodos

| # | Tipo | Nombre | Carril |
|---|---|---|---|
| 1 | StateNode | Inicio (Inicio) | Actor |
| 2 | Action | Selecciona la opcion "Gestionar Consultas" | Actor |
| 3 | Action | Mostrar opciones: Consultar Cliente, Consultar Distribuidor y Consultar Empleado | Sistema |
| 4 | StateNode | Final de actividad (FInal) | Sistema |

## Decisiones

_No hay decisiones._

## Fork / Join

_No hay nodos fork/join._

## Flujos

| Desde | Hacia | Tipo | Guarda / etiqueta |
|---|---|---|---|
| 1 | 2 | ControlFlow |  |
| 2 | 3 | ControlFlow |  |
| 3 | 4 | ControlFlow |  |

## Diagrama

```mermaid
flowchart TD
    n2030(["1. Inicio (Inicio)"])
    n2032["2. Selecciona la opcion #quot;Gestionar Consultas#quot;"]
    n2033["3. Mostrar opciones: Consultar Cliente, Consultar Distribuidor y Consultar Empleado"]
    n2031(["4. Final de actividad (FInal)"])
    n2030 --> n2032
    n2032 --> n2033
    n2033 --> n2031
```
