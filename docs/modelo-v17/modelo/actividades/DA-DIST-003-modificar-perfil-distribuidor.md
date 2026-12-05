<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_05_12_2026_v17.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DA-DIST-003 Modificar Perfil Distribuidor

- **ID estable:** `DA-DIST-003` · **ea_guid:** `{A5582563-ACF2-1FF9-983F-5B98F0F3D4D3}`
- **Paquete:** Model / Diagrama de actividades / Distribuidores y Comisiones / DIST-003 Modificar Perfil Distribuidor
- **Caso de uso:** CU-DIST-003 Modificar Perfil Distribuidor

## Carriles

- **Actor:** nodos 1, 2, 4, 6, 7, 8, 9, 16, 18, 25
- **Sistema:** nodos 3, 5, 10, 11, 12, 13, 14, 15, 17, 19, 20, 21, 22, 23, 24, 26, 27, 28, 29, 30

## Nodos

| # | Tipo | Nombre | Carril |
|---|---|---|---|
| 1 | StateNode | Inicio (Inicio) | Actor |
| 2 | Action | Seleccionar la opcion "Modificar Perfil Distribuidor" | Actor |
| 3 | Action | Mostrar lista de distribuidores con opción Seleccionar | Sistema |
| 4 | Action | Seleccionar distribuidor | Actor |
| 5 | Action | Mostrar información del distribuidor con opción Modificar | Sistema |
| 6 | Action | Elegir informacion a cambiar | Actor |
| 7 | MergeNode | Merge | Actor |
| 8 | Action | Escribir nueva informacion | Actor |
| 9 | Action | Seleccionar "Enviar" | Actor |
| 10 | Action | Capturar datos | Sistema |
| 11 | Action | ACC-005 Validar Datos | Sistema |
| 12 | Action | Actualizar datos en el almacén Distribuidor | Sistema |
| 13 | Action | Mostrar mensaje de error de base de datos con opción Aceptar | Sistema |
| 14 | Action | Mostrar mensaje de modificación exitosa con opción Aceptar | Sistema |
| 15 | Action | Mostrar mensaje de error en los datos con opciones: Reintentar y Salir | Sistema |
| 16 | Action | Seleccionar opcion | Actor |
| 17 | Action | Cerrar formulario y mostrar menú de distribuidores | Sistema |
| 18 | Action | Seleccionar "Aceptar" | Actor |
| 19 | Action | Cerrar mensaje y mostrar menú de distribuidores | Sistema |
| 20 | ActionPin | Distribuidor | Sistema |
| 21 | ActionPin | Distribuidor | Sistema |
| 22 | ActionPin | Distribuidor | Sistema |
| 23 | ActionPin | datosValidos | Sistema |
| 24 | Decision | ¿Resultado? | Sistema |
| 25 | Decision | ¿Opcion seleccionada? | Actor |
| 26 | Event | Error al conectar a la base de datos | Sistema |
| 27 | InterruptibleActivityRegion | Region Interrumpible | Sistema |
| 28 | MergeNode | Merge | Sistema |
| 29 | Object «datastore» | Distribuidor | Sistema |
| 30 | StateNode | Final de actividad (Final) | Sistema |

## Decisiones

- **24. ¿Resultado?**
  - [True] → 12. Actualizar datos en el almacén Distribuidor
  - [False] → 15. Mostrar mensaje de error en los datos con opciones: Reintentar y Salir
- **25. ¿Opcion seleccionada?**
  - [Reintentar] → 7. Merge
  - [Salir] → 17. Cerrar formulario y mostrar menú de distribuidores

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
| 23 | 24 | ObjectFlow |  |
| 24 | 12 | ControlFlow | True |
| 24 | 15 | ControlFlow | False |
| 25 | 7 | ControlFlow | Reintentar |
| 25 | 17 | ControlFlow | Salir |
| 26 | 13 | InterruptFlow |  |
| 28 | 18 | ControlFlow |  |
| 29 | 20 | ObjectFlow |  |
| 29 | 22 | ObjectFlow |  |

## Diagrama

```mermaid
flowchart TD
    n2076(["1. Inicio (Inicio)"])
    n2077["2. Seleccionar la opcion #quot;Modificar Perfil Distribuidor#quot;"]
    n2079["3. Mostrar lista de distribuidores con opción Seleccionar"]
    n2091["4. Seleccionar distribuidor"]
    n2092["5. Mostrar información del distribuidor con opción Modificar"]
    n2081["6. Elegir informacion a cambiar"]
    n2472(["7. Merge"])
    n2083["8. Escribir nueva informacion"]
    n2084["9. Seleccionar #quot;Enviar#quot;"]
    n2089["10. Capturar datos"]
    n2094["11. ACC-005 Validar Datos"]
    n2085["12. Actualizar datos en el almacén Distribuidor"]
    n2088["13. Mostrar mensaje de error de base de datos con opción Aceptar"]
    n2090["14. Mostrar mensaje de modificación exitosa con opción Aceptar"]
    n2097["15. Mostrar mensaje de error en los datos con opciones: Reintentar y Salir"]
    n2099["16. Seleccionar opcion"]
    n2100["17. Cerrar formulario y mostrar menú de distribuidores"]
    n2404["18. Seleccionar #quot;Aceptar#quot;"]
    n2405["19. Cerrar mensaje y mostrar menú de distribuidores"]
    n2080["20. Distribuidor"]
    n2086["21. Distribuidor"]
    n2093["22. Distribuidor"]
    n2095["23. datosValidos"]
    n2096{{"24. ¿Resultado?"}}
    n2098{{"25. ¿Opcion seleccionada?"}}
    n2087["26. Error al conectar a la base de datos"]
    n2074["27. Region Interrumpible"]
    n2403(["28. Merge"])
    n2082["29. Distribuidor"]
    n2078(["30. Final de actividad (Final)"])
    n2076 --> n2077
    n2077 --> n2079
    n2079 --> n2091
    n2081 --> n2472
    n2082 -.-> n2080
    n2082 -.-> n2093
    n2083 --> n2084
    n2084 --> n2089
    n2085 --> n2090
    n2086 -.-> n2082
    n2087 -.-> n2088
    n2089 --> n2094
    n2091 --> n2092
    n2092 --> n2081
    n2095 -.-> n2096
    n2096 -->|"True"| n2085
    n2096 -->|"False"| n2097
    n2097 --> n2099
    n2098 -->|"Reintentar"| n2472
    n2098 -->|"Salir"| n2100
    n2099 --> n2098
    n2100 --> n2078
    n2090 --> n2403
    n2088 --> n2403
    n2403 --> n2404
    n2404 --> n2405
    n2405 --> n2078
    n2472 --> n2083
```
