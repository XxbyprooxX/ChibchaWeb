<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_05_12_2026_v17.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DA-EMP-001 Gestionar Empleado

- **ID estable:** `DA-EMP-001` · **ea_guid:** `{7E48D3BF-170D-43b3-B9E8-5E92AA74FEB5}`
- **Paquete:** Model / Diagrama de actividades / Empleados / EMP-001 Gestionar Empleado
- **Caso de uso:** CU-EMP-001 Gestionar Empleado

## Carriles

- **Actor:** nodos 1, 2
- **Sistema:** nodos 3, 4

## Nodos

| # | Tipo | Nombre | Carril |
|---|---|---|---|
| 1 | StateNode | Inicio (Inicio) | Actor |
| 2 | Action | Selecciona la opcion "Gestionar Empleado" | Actor |
| 3 | Action | Mostrar opciones: Crear Perfil Empleado, Modificar Perfil Empleado y Eliminar Perfil Empleado | Sistema |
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
    n787(["1. Inicio (Inicio)"])
    n789["2. Selecciona la opcion #quot;Gestionar Empleado#quot;"]
    n791["3. Mostrar opciones: Crear Perfil Empleado, Modificar Perfil Empleado y Eliminar Perfil Empleado"]
    n788(["4. Final de actividad (FInal)"])
    n787 --> n789
    n789 --> n791
    n791 --> n788
```
