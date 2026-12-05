<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_05_12_2026_v17.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DA-EMP-004 Eliminar Perfil Empleado

- **ID estable:** `DA-EMP-004` · **ea_guid:** `{AD4428AB-A196-4157-98AD-A0D2C97E41B7}`
- **Paquete:** Model / Diagrama de actividades / Empleados / EMP-004 Eliminar Perfil Empleado
- **Caso de uso:** CU-EMP-004 Eliminar Perfil Empleado

## Carriles

- **Actor:** nodos 1, 2, 4, 6, 12
- **Sistema:** nodos 3, 5, 7, 8, 9, 10, 11, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23

## Nodos

| # | Tipo | Nombre | Carril |
|---|---|---|---|
| 1 | StateNode | Inicio (Inicio) | Actor |
| 2 | Action | Seleccionar la opcion "Eliminar Perfil Empleado" | Actor |
| 3 | Action | Mostrar lista de empleados con opción Seleccionar | Sistema |
| 4 | Action | Seleccionar empleado | Actor |
| 5 | Action | Mostrar información del empleado con opciones: Eliminar perfil y Cancelar | Sistema |
| 6 | Action | Seleccionar "Eliminar perfil" | Actor |
| 7 | Decision | ¿Es su propio perfil? | Sistema |
| 8 | Action | Eliminar perfil | Sistema |
| 9 | Action | Mostrar mensaje: no puede eliminar su propio perfil, con opción Aceptar | Sistema |
| 10 | Action | Mostrar mensaje de eliminación exitosa con opción Aceptar | Sistema |
| 11 | MergeNode | Merge | Sistema |
| 12 | Action | Seleccionar "Aceptar" | Actor |
| 13 | Action | Cerrar mensaje y mostrar menú de empleados | Sistema |
| 14 | StateNode | Final de actividad (Final) | Sistema |
| 15 | Action | Mostrar mensaje de error de base de datos con opción Aceptar | Sistema |
| 16 | ActionPin | Empleado | Sistema |
| 17 | ActionPin | Empleado | Sistema |
| 18 | ActionPin | Usuario | Sistema |
| 19 | ActionPin | Empleado | Sistema |
| 20 | Event | Error al conectar a la base de datos | Sistema |
| 21 | InterruptibleActivityRegion | Region Interrumpible | Sistema |
| 22 | Object «datastore» | Empleado | Sistema |
| 23 | Object «datastore» | Usuario | Sistema |

## Decisiones

- **7. ¿Es su propio perfil?**
  - [No] → 8. Eliminar perfil
  - [Sí] → 9. Mostrar mensaje: no puede eliminar su propio perfil, con opción Aceptar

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
| 7 | 8 | ControlFlow | No |
| 7 | 9 | ControlFlow | Sí |
| 8 | 10 | ControlFlow |  |
| 9 | 11 | ControlFlow |  |
| 10 | 11 | ControlFlow |  |
| 11 | 12 | ControlFlow |  |
| 12 | 13 | ControlFlow |  |
| 13 | 14 | ControlFlow |  |
| 15 | 11 | ControlFlow |  |
| 17 | 22 | ObjectFlow |  |
| 18 | 23 | ObjectFlow |  |
| 20 | 15 | InterruptFlow |  |
| 22 | 16 | ObjectFlow |  |
| 22 | 19 | ObjectFlow |  |

## Diagrama

```mermaid
flowchart TD
    n857(["1. Inicio (Inicio)"])
    n858["2. Seleccionar la opcion #quot;Eliminar Perfil Empleado#quot;"]
    n860["3. Mostrar lista de empleados con opción Seleccionar"]
    n862["4. Seleccionar empleado"]
    n864["5. Mostrar información del empleado con opciones: Eliminar perfil y Cancelar"]
    n865["6. Seleccionar #quot;Eliminar perfil#quot;"]
    n3245{{"7. ¿Es su propio perfil?"}}
    n866["8. Eliminar perfil"]
    n3246["9. Mostrar mensaje: no puede eliminar su propio perfil, con opción Aceptar"]
    n871["10. Mostrar mensaje de eliminación exitosa con opción Aceptar"]
    n2428(["11. Merge"])
    n2429["12. Seleccionar #quot;Aceptar#quot;"]
    n2430["13. Cerrar mensaje y mostrar menú de empleados"]
    n859(["14. Final de actividad (Final)"])
    n869["15. Mostrar mensaje de error de base de datos con opción Aceptar"]
    n861["16. Empleado"]
    n867["17. Empleado"]
    n1157["18. Usuario"]
    n1159["19. Empleado"]
    n868["20. Error al conectar a la base de datos"]
    n855["21. Region Interrumpible"]
    n863["22. Empleado"]
    n1156["23. Usuario"]
    n867 -.-> n863
    n857 --> n858
    n858 --> n860
    n860 --> n862
    n863 -.-> n861
    n862 --> n864
    n868 -.-> n869
    n866 --> n871
    n864 --> n865
    n863 -.-> n1159
    n1157 -.-> n1156
    n871 --> n2428
    n869 --> n2428
    n2428 --> n2429
    n2429 --> n2430
    n2430 --> n859
    n865 --> n3245
    n3245 -->|"No"| n866
    n3245 -->|"Sí"| n3246
    n3246 --> n2428
```
