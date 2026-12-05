<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_05_12_2026_v17.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DA-EMP-003 Modificar Perfil Empleado

- **ID estable:** `DA-EMP-003` · **ea_guid:** `{70B64BB8-CB0A-4141-92BC-534D0CF33A6C}`
- **Paquete:** Model / Diagrama de actividades / Empleados / EMP-003 Modificar Perfil Empleado
- **Caso de uso:** CU-EMP-003 Modificar Perfil Empleado

## Carriles

- **Actor:** nodos 1, 2, 4, 6, 7, 8, 9, 16, 18, 25
- **Sistema:** nodos 3, 5, 10, 11, 12, 13, 14, 15, 17, 19, 20, 21, 22, 23, 24, 26, 27, 28, 29, 30

## Nodos

| # | Tipo | Nombre | Carril |
|---|---|---|---|
| 1 | StateNode | Inicio (Inicio) | Actor |
| 2 | Action | Seleccionar la opcion "Modificar Perfil Empleado" | Actor |
| 3 | Action | Mostrar lista de empleados con opción Seleccionar | Sistema |
| 4 | Action | Seleccionar empleado | Actor |
| 5 | Action | Mostrar información del empleado con opción Modificar | Sistema |
| 6 | Action | Elegir informacion a cambiar | Actor |
| 7 | MergeNode | Merge | Actor |
| 8 | Action | Escribir nueva informacion | Actor |
| 9 | Action | Seleccionar "Enviar" | Actor |
| 10 | Action | Capturar datos | Sistema |
| 11 | Action | ACC-005 Validar Datos | Sistema |
| 12 | Action | Actualizar datos en el almacén Empleado | Sistema |
| 13 | Action | Mostrar mensaje de error de base de datos con opción Aceptar | Sistema |
| 14 | Action | Mostrar mensaje de modificación exitosa con opción Aceptar | Sistema |
| 15 | Action | Mostrar mensaje de error en los datos con opciones: Reintentar y Salir | Sistema |
| 16 | Action | Seleccionar opcion | Actor |
| 17 | Action | Cerrar formulario y mostrar menú de empleados | Sistema |
| 18 | Action | Seleccionar "Aceptar" | Actor |
| 19 | Action | Cerrar mensaje y mostrar menú de empleados | Sistema |
| 20 | ActionPin | Empleado | Sistema |
| 21 | ActionPin | Empleado | Sistema |
| 22 | ActionPin | datosValidos | Sistema |
| 23 | ActionPin | Empleado | Sistema |
| 24 | Decision | ¿Resultado? | Sistema |
| 25 | Decision | ¿Opcion seleccionada? | Actor |
| 26 | Event | Error al conectar a la base de datos | Sistema |
| 27 | InterruptibleActivityRegion | Region Interrumpible | Sistema |
| 28 | MergeNode | Merge | Sistema |
| 29 | Object «datastore» | Empleado | Sistema |
| 30 | StateNode | Final de actividad (Final) | Sistema |

## Decisiones

- **24. ¿Resultado?**
  - [True] → 12. Actualizar datos en el almacén Empleado
  - [False] → 15. Mostrar mensaje de error en los datos con opciones: Reintentar y Salir
- **25. ¿Opcion seleccionada?**
  - [Reintentar] → 7. Merge
  - [Salir] → 17. Cerrar formulario y mostrar menú de empleados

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
| 12 | 14 | ControlFlow |  |
| 13 | 28 | ControlFlow |  |
| 14 | 28 | ControlFlow |  |
| 15 | 16 | ControlFlow |  |
| 16 | 25 | ControlFlow |  |
| 17 | 30 | ControlFlow |  |
| 18 | 19 | ControlFlow |  |
| 19 | 30 | ControlFlow |  |
| 21 | 29 | ObjectFlow |  |
| 22 | 24 | ObjectFlow |  |
| 24 | 12 | ControlFlow | True |
| 24 | 15 | ControlFlow | False |
| 25 | 7 | ControlFlow | Reintentar |
| 25 | 17 | ControlFlow | Salir |
| 26 | 13 | InterruptFlow |  |
| 28 | 18 | ControlFlow |  |
| 29 | 20 | ObjectFlow |  |
| 29 | 23 | ObjectFlow |  |

## Diagrama

```mermaid
flowchart TD
    n833(["1. Inicio (Inicio)"])
    n834["2. Seleccionar la opcion #quot;Modificar Perfil Empleado#quot;"]
    n838["3. Mostrar lista de empleados con opción Seleccionar"]
    n872["4. Seleccionar empleado"]
    n873["5. Mostrar información del empleado con opción Modificar"]
    n841["6. Elegir informacion a cambiar"]
    n2463(["7. Merge"])
    n844["8. Escribir nueva informacion"]
    n845["9. Seleccionar #quot;Enviar#quot;"]
    n852["10. Capturar datos"]
    n1148["11. ACC-005 Validar Datos"]
    n846["12. Actualizar datos en el almacén Empleado"]
    n848["13. Mostrar mensaje de error de base de datos con opción Aceptar"]
    n853["14. Mostrar mensaje de modificación exitosa con opción Aceptar"]
    n1153["15. Mostrar mensaje de error en los datos con opciones: Reintentar y Salir"]
    n1155["16. Seleccionar opcion"]
    n1180["17. Cerrar formulario y mostrar menú de empleados"]
    n2426["18. Seleccionar #quot;Aceptar#quot;"]
    n2427["19. Cerrar mensaje y mostrar menú de empleados"]
    n839["20. Empleado"]
    n851["21. Empleado"]
    n1149["22. datosValidos"]
    n1151["23. Empleado"]
    n1150{{"24. ¿Resultado?"}}
    n1154{{"25. ¿Opcion seleccionada?"}}
    n847["26. Error al conectar a la base de datos"]
    n831["27. Region Interrumpible"]
    n2425(["28. Merge"])
    n842["29. Empleado"]
    n835(["30. Final de actividad (Final)"])
    n847 -.-> n848
    n833 --> n834
    n841 --> n2463
    n842 -.-> n839
    n834 --> n838
    n844 --> n845
    n851 -.-> n842
    n845 --> n852
    n846 --> n853
    n838 --> n872
    n872 --> n873
    n873 --> n841
    n852 --> n1148
    n1149 -.-> n1150
    n1150 -->|"True"| n846
    n842 -.-> n1151
    n1153 --> n1155
    n1155 --> n1154
    n1154 -->|"Reintentar"| n2463
    n1150 -->|"False"| n1153
    n1154 -->|"Salir"| n1180
    n1180 --> n835
    n853 --> n2425
    n848 --> n2425
    n2425 --> n2426
    n2426 --> n2427
    n2427 --> n835
    n2463 --> n844
```
