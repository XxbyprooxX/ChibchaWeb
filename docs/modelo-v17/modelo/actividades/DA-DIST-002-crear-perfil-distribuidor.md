<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_05_12_2026_v17.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DA-DIST-002 Crear Perfil Distribuidor

- **ID estable:** `DA-DIST-002` · **ea_guid:** `{A2A8EA1F-E15F-CF1B-B0F6-2F55D9E23C0E}`
- **Paquete:** Model / Diagrama de actividades / Distribuidores y Comisiones / DIST-002 Crear Perfil Distribuidor
- **Caso de uso:** CU-DIST-002 Crear Perfil Distribuidor

## Carriles

- **Actor:** nodos 1, 2, 4, 5, 6, 12, 16, 22
- **Sistema:** nodos 3, 7, 8, 9, 10, 11, 13, 14, 15, 17, 18, 19, 20, 21, 23, 24, 25, 26, 27, 28

## Nodos

| # | Tipo | Nombre | Carril |
|---|---|---|---|
| 1 | StateNode | Inicio (Inicio) | Actor |
| 2 | Action | Seleccionar "Crear Perfil Distribuidor" | Actor |
| 3 | Action | Mostrar formulario de registro de distribuidor con opciones: Enviar y Cancelar | Sistema |
| 4 | MergeNode | Merge | Actor |
| 5 | Action | Rellenar informacion formulario | Actor |
| 6 | Action | Seleccionar "Enviar" | Actor |
| 7 | Action | Capturar informacion | Sistema |
| 8 | Action | ACC-005 Validar Datos | Sistema |
| 9 | Action | Mostrar mensaje de error en los datos con opciones: Reintentar y Salir | Sistema |
| 10 | Action | Guardar credenciales en el almacén Usuario | Sistema |
| 11 | Action | Mostrar mensaje de error de base de datos con opción Aceptar | Sistema |
| 12 | Action | Seleccionar opcion | Actor |
| 13 | Action | Cerrar formulario y mostrar menú de distribuidores | Sistema |
| 14 | Action | Guardar datos del distribuidor en el almacén Distribuidor | Sistema |
| 15 | Action | Mostrar mensaje de registro exitoso con opción Aceptar | Sistema |
| 16 | Action | Seleccionar "Aceptar" | Actor |
| 17 | Action | Cerrar mensaje y mostrar menú de distribuidores | Sistema |
| 18 | ActionPin | datosValidos | Sistema |
| 19 | ActionPin | Usuario | Sistema |
| 20 | ActionPin | Distribuidor | Sistema |
| 21 | Decision | ¿Resultado? | Sistema |
| 22 | Decision | ¿Opcion seleccionada? | Actor |
| 23 | Event | Error al conectar a la base de datos | Sistema |
| 24 | InterruptibleActivityRegion | Region Interrumpible | Sistema |
| 25 | MergeNode | Merge | Sistema |
| 26 | Object «datastore» | Usuario | Sistema |
| 27 | Object «datastore» | Distribuidor | Sistema |
| 28 | StateNode | Final de actividad (FInal) | Sistema |

## Decisiones

- **21. ¿Resultado?**
  - [False] → 9. Mostrar mensaje de error en los datos con opciones: Reintentar y Salir
  - [True] → 10. Guardar credenciales en el almacén Usuario
- **22. ¿Opcion seleccionada?**
  - [Reintentar] → 4. Merge
  - [Salir] → 13. Cerrar formulario y mostrar menú de distribuidores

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
| 9 | 12 | ControlFlow |  |
| 10 | 14 | ControlFlow |  |
| 11 | 25 | ControlFlow |  |
| 12 | 22 | ControlFlow |  |
| 13 | 28 | ControlFlow |  |
| 14 | 15 | ControlFlow |  |
| 15 | 25 | ControlFlow |  |
| 16 | 17 | ControlFlow |  |
| 17 | 28 | ControlFlow |  |
| 18 | 21 | ObjectFlow |  |
| 19 | 26 | ObjectFlow |  |
| 20 | 27 | ObjectFlow |  |
| 21 | 9 | ControlFlow | False |
| 21 | 10 | ControlFlow | True |
| 22 | 4 | ControlFlow | Reintentar |
| 22 | 13 | ControlFlow | Salir |
| 23 | 11 | InterruptFlow |  |
| 25 | 16 | ControlFlow |  |

## Diagrama

```mermaid
flowchart TD
    n2050(["1. Inicio (Inicio)"])
    n2052["2. Seleccionar #quot;Crear Perfil Distribuidor#quot;"]
    n2053["3. Mostrar formulario de registro de distribuidor con opciones: Enviar y Cancelar"]
    n2471(["4. Merge"])
    n2054["5. Rellenar informacion formulario"]
    n2060["6. Seleccionar #quot;Enviar#quot;"]
    n2055["7. Capturar informacion"]
    n2057["8. ACC-005 Validar Datos"]
    n2061["9. Mostrar mensaje de error en los datos con opciones: Reintentar y Salir"]
    n2063["10. Guardar credenciales en el almacén Usuario"]
    n2068["11. Mostrar mensaje de error de base de datos con opción Aceptar"]
    n2071["12. Seleccionar opcion"]
    n2072["13. Cerrar formulario y mostrar menú de distribuidores"]
    n2398["14. Guardar datos del distribuidor en el almacén Distribuidor"]
    n2399["15. Mostrar mensaje de registro exitoso con opción Aceptar"]
    n2401["16. Seleccionar #quot;Aceptar#quot;"]
    n2402["17. Cerrar mensaje y mostrar menú de distribuidores"]
    n2058["18. datosValidos"]
    n2064["19. Usuario"]
    n2065["20. Distribuidor"]
    n2059{{"21. ¿Resultado?"}}
    n2070{{"22. ¿Opcion seleccionada?"}}
    n2067["23. Error al conectar a la base de datos"]
    n2062["24. Region Interrumpible"]
    n2400(["25. Merge"])
    n2066["26. Usuario"]
    n2069["27. Distribuidor"]
    n2051(["28. Final de actividad (FInal)"])
    n2050 --> n2052
    n2052 --> n2053
    n2053 --> n2471
    n2054 --> n2060
    n2055 --> n2057
    n2058 -.-> n2059
    n2059 -->|"False"| n2061
    n2059 -->|"True"| n2063
    n2060 --> n2055
    n2061 --> n2071
    n2064 -.-> n2066
    n2065 -.-> n2069
    n2067 -.-> n2068
    n2070 -->|"Reintentar"| n2471
    n2070 -->|"Salir"| n2072
    n2071 --> n2070
    n2072 --> n2051
    n2063 --> n2398
    n2398 --> n2399
    n2399 --> n2400
    n2068 --> n2400
    n2400 --> n2401
    n2401 --> n2402
    n2402 --> n2051
    n2471 --> n2054
```
