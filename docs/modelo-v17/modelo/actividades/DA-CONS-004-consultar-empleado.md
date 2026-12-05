<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_05_12_2026_v17.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DA-CONS-004 Consultar Empleado

- **ID estable:** `DA-CONS-004` · **ea_guid:** `{B72BD153-16AE-8048-A9C9-6E28C5045D9A}`
- **Paquete:** Model / Diagrama de actividades / Consultas / CONS-004 Consultar Empleado
- **Caso de uso:** CU-CONS-004 Consultar Empleado

## Carriles

- **Actor:** nodos 1, 2, 4, 8, 12, 14, 18, 19, 25
- **Sistema:** nodos 3, 5, 6, 7, 9, 10, 11, 13, 15, 16, 17, 20, 21, 22, 23, 24, 26, 27, 28, 29, 30

## Nodos

| # | Tipo | Nombre | Carril |
|---|---|---|---|
| 1 | StateNode | Inicio (Inicio) | Actor |
| 2 | Action | Seleccionar la opcion "Consultar Empleados" | Actor |
| 3 | Action | Mostrar formulario de filtros con opciones: Buscar y Limpiar | Sistema |
| 4 | Action | Ingresar criterios de búsqueda y seleccionar "Buscar" | Actor |
| 5 | Action | Capturar datos | Sistema |
| 6 | Action | Consultar empleados según los criterios | Sistema |
| 7 | Action | Mostrar lista de empleados con opción Seleccionar | Sistema |
| 8 | Action | Seleccionar Empleado de la lista | Actor |
| 9 | Action | Mostrar opciones: Mas Detalles, Salir | Sistema |
| 10 | Action | Mostrar mensaje de error de base de datos con opción Aceptar | Sistema |
| 11 | Action | Mostrar mensaje de búsqueda sin resultados con opción Finalizar | Sistema |
| 12 | Action | Seleccionar "Finalizar" | Actor |
| 13 | Action | Mostrar Datos Basicos del Empleado | Sistema |
| 14 | Action | Seleccionar Opciones | Actor |
| 15 | Action | Cerrar consulta y mostrar menú de consultas | Sistema |
| 16 | Action | Consultar datos detallados del empleado | Sistema |
| 17 | Action | Mostrar vista detallada del empleado con opción Cerrar | Sistema |
| 18 | Action | Seleccionar "Cerrar" | Actor |
| 19 | Action | Seleccionar "Aceptar" | Actor |
| 20 | Action | Cerrar mensaje y mostrar menú de consultas | Sistema |
| 21 | ActionPin | Empleado | Sistema |
| 22 | ActionPin | Empleado | Sistema |
| 23 | ActionPin | listaResultados | Sistema |
| 24 | Decision | ¿Hay algun elemento en la lista? | Sistema |
| 25 | Decision | ¿Opcion Seleccionada? | Actor |
| 26 | Event | Error al conectar a la base de datos | Sistema |
| 27 | InterruptibleActivityRegion | Region Interrumpible | Sistema |
| 28 | MergeNode | Merge | Sistema |
| 29 | Object «datastore» | Empleado | Sistema |
| 30 | StateNode | Final de actividad (Final) | Sistema |

## Decisiones

- **24. ¿Hay algun elemento en la lista?**
  - [No] → 11. Mostrar mensaje de búsqueda sin resultados con opción Finalizar
  - [Si] → 7. Mostrar lista de empleados con opción Seleccionar
- **25. ¿Opcion Seleccionada?**
  - [Salir] → 28. Merge
  - [Mas Detalles] → 16. Consultar datos detallados del empleado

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
| 7 | 8 | ControlFlow |  |
| 8 | 13 | ControlFlow |  |
| 9 | 14 | ControlFlow |  |
| 10 | 19 | ControlFlow |  |
| 11 | 12 | ControlFlow |  |
| 12 | 30 | ControlFlow |  |
| 13 | 9 | ControlFlow |  |
| 14 | 25 | ControlFlow |  |
| 15 | 30 | ControlFlow |  |
| 16 | 17 | ControlFlow |  |
| 17 | 18 | ControlFlow |  |
| 18 | 28 | ControlFlow |  |
| 19 | 20 | ControlFlow |  |
| 20 | 30 | ControlFlow |  |
| 23 | 24 | ObjectFlow |  |
| 24 | 11 | ControlFlow | No |
| 24 | 7 | ControlFlow | Si |
| 25 | 28 | ControlFlow | Salir |
| 25 | 16 | ControlFlow | Mas Detalles |
| 26 | 10 | InterruptFlow |  |
| 28 | 15 | ControlFlow |  |
| 29 | 21 | ObjectFlow |  |
| 29 | 22 | ObjectFlow |  |

## Diagrama

```mermaid
flowchart TD
    n1941(["1. Inicio (Inicio)"])
    n1942["2. Seleccionar la opcion #quot;Consultar Empleados#quot;"]
    n1944["3. Mostrar formulario de filtros con opciones: Buscar y Limpiar"]
    n1945["4. Ingresar criterios de búsqueda y seleccionar #quot;Buscar#quot;"]
    n1956["5. Capturar datos"]
    n1946["6. Consultar empleados según los criterios"]
    n1949["7. Mostrar lista de empleados con opción Seleccionar"]
    n1952["8. Seleccionar Empleado de la lista"]
    n1953["9. Mostrar opciones: Mas Detalles, Salir"]
    n1955["10. Mostrar mensaje de error de base de datos con opción Aceptar"]
    n1958["11. Mostrar mensaje de búsqueda sin resultados con opción Finalizar"]
    n1959["12. Seleccionar #quot;Finalizar#quot;"]
    n1961["13. Mostrar Datos Basicos del Empleado"]
    n1962["14. Seleccionar Opciones"]
    n1964["15. Cerrar consulta y mostrar menú de consultas"]
    n1965["16. Consultar datos detallados del empleado"]
    n2394["17. Mostrar vista detallada del empleado con opción Cerrar"]
    n2395["18. Seleccionar #quot;Cerrar#quot;"]
    n2396["19. Seleccionar #quot;Aceptar#quot;"]
    n2397["20. Cerrar mensaje y mostrar menú de consultas"]
    n1947["21. Empleado"]
    n1966["22. Empleado"]
    n2392["23. listaResultados"]
    n1957{{"24. ¿Hay algun elemento en la lista?"}}
    n1963{{"25. ¿Opcion Seleccionada?"}}
    n1954["26. Error al conectar a la base de datos"]
    n1939["27. Region Interrumpible"]
    n2468(["28. Merge"])
    n1950["29. Empleado"]
    n1943(["30. Final de actividad (Final)"])
    n1941 --> n1942
    n1942 --> n1944
    n1944 --> n1945
    n1945 --> n1956
    n1949 --> n1952
    n1950 -.-> n1947
    n1950 -.-> n1966
    n1952 --> n1961
    n1953 --> n1962
    n1954 -.-> n1955
    n1956 --> n1946
    n1957 -->|"No"| n1958
    n1957 -->|"Si"| n1949
    n1958 --> n1959
    n1961 --> n1953
    n1962 --> n1963
    n1963 -->|"Salir"| n2468
    n1963 -->|"Mas Detalles"| n1965
    n1964 --> n1943
    n1965 --> n2394
    n2394 --> n2395
    n2395 --> n2468
    n1955 --> n2396
    n2396 --> n2397
    n2397 --> n1943
    n2468 --> n1964
    n1959 --> n1943
    n2392 -.-> n1957
```
