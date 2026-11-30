<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_29_11_2026_v15.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DA-EMP-004 Eliminar Perfil Empleado

- **ID estable:** `DA-EMP-004` · **ea_guid:** `{AD4428AB-A196-4157-98AD-A0D2C97E41B7}`
- **Paquete:** Model / Diagrama de actividades / Empleados / EMP-004 Eliminar Perfil Empleado
- **Caso de uso:** CU-EMP-004 Eliminar Perfil Empleado

## Carriles

- **Actor:** nodos 1, 2, 4, 6, 10
- **Sistema:** nodos 3, 5, 7, 8, 9, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21

## Nodos

| # | Tipo | Nombre | Carril |
|---|---|---|---|
| 1 | StateNode | Inicio (Inicio) | Actor |
| 2 | Action | Seleccionar la opcion "Eliminar Perfil Empleado" | Actor |
| 3 | Action | Mostrar lista de empleados con opción Seleccionar | Sistema |
| 4 | Action | Seleccionar empleado | Actor |
| 5 | Action | Mostrar información del empleado con opciones: Eliminar perfil y Cancelar | Sistema |
| 6 | Action | Seleccionar "Eliminar perfil" | Actor |
| 7 | Action | Eliminar perfil | Sistema |
| 8 | Action | Mostrar mensaje de eliminación exitosa con opción Aceptar | Sistema |
| 9 | MergeNode | Merge | Sistema |
| 10 | Action | Seleccionar "Aceptar" | Actor |
| 11 | Action | Cerrar mensaje y mostrar menú de empleados | Sistema |
| 12 | StateNode | Final de actividad (Final) | Sistema |
| 13 | Action | Mostrar mensaje de error de base de datos con opción Aceptar | Sistema |
| 14 | ActionPin | Empleado | Sistema |
| 15 | ActionPin | Empleado | Sistema |
| 16 | ActionPin | Usuario | Sistema |
| 17 | ActionPin | Empleado | Sistema |
| 18 | Event | Error al conectar a la base de datos | Sistema |
| 19 | InterruptibleActivityRegion | Region Interrumpible | Sistema |
| 20 | Object «datastore» | Empleado | Sistema |
| 21 | Object «datastore» | Usuario | Sistema |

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
| 4 | 5 | ControlFlow |  |
| 5 | 6 | ControlFlow |  |
| 6 | 7 | ControlFlow |  |
| 7 | 8 | ControlFlow |  |
| 8 | 9 | ControlFlow |  |
| 9 | 10 | ControlFlow |  |
| 10 | 11 | ControlFlow |  |
| 11 | 12 | ControlFlow |  |
| 13 | 9 | ControlFlow |  |
| 15 | 20 | ObjectFlow |  |
| 16 | 21 | ObjectFlow |  |
| 18 | 13 | InterruptFlow |  |
| 20 | 14 | ObjectFlow |  |
| 20 | 17 | ObjectFlow |  |

## Diagrama

```mermaid
flowchart TD
    n857(["1. Inicio (Inicio)"])
    n858["2. Seleccionar la opcion #quot;Eliminar Perfil Empleado#quot;"]
    n860["3. Mostrar lista de empleados con opción Seleccionar"]
    n862["4. Seleccionar empleado"]
    n864["5. Mostrar información del empleado con opciones: Eliminar perfil y Cancelar"]
    n865["6. Seleccionar #quot;Eliminar perfil#quot;"]
    n866["7. Eliminar perfil"]
    n871["8. Mostrar mensaje de eliminación exitosa con opción Aceptar"]
    n2428(["9. Merge"])
    n2429["10. Seleccionar #quot;Aceptar#quot;"]
    n2430["11. Cerrar mensaje y mostrar menú de empleados"]
    n859(["12. Final de actividad (Final)"])
    n869["13. Mostrar mensaje de error de base de datos con opción Aceptar"]
    n861["14. Empleado"]
    n867["15. Empleado"]
    n1157["16. Usuario"]
    n1159["17. Empleado"]
    n868["18. Error al conectar a la base de datos"]
    n855["19. Region Interrumpible"]
    n863["20. Empleado"]
    n1156["21. Usuario"]
    n867 -.-> n863
    n857 --> n858
    n858 --> n860
    n860 --> n862
    n863 -.-> n861
    n862 --> n864
    n868 -.-> n869
    n866 --> n871
    n864 --> n865
    n865 --> n866
    n863 -.-> n1159
    n1157 -.-> n1156
    n871 --> n2428
    n869 --> n2428
    n2428 --> n2429
    n2429 --> n2430
    n2430 --> n859
```
