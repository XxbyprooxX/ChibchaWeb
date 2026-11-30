<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_29_11_2026_v15.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DA-CONS-004 Consultar Empleado

- **ID estable:** `DA-CONS-004` · **ea_guid:** `{B72BD153-16AE-8048-A9C9-6E28C5045D9A}`
- **Paquete:** Model / Diagrama de actividades / Consultas / CONS-004 Consultar Empleado
- **Caso de uso:** CU-CONS-004 Consultar Empleado

## Carriles

- **Actor:** nodos 1, 2, 4, 11, 12, 13, 16, 17, 23, 25
- **Sistema:** nodos 3, 5, 6, 7, 8, 9, 10, 14, 15, 18, 19, 20, 21, 22, 24, 26, 27, 28, 29, 30, 31, 32, 33

## Nodos

| # | Tipo | Nombre | Carril |
|---|---|---|---|
| 1 | StateNode | Inicio (Inicio) | Actor |
| 2 | Action | Seleccionar la opcion "Consultar Empleados" | Actor |
| 3 | Action | Mostrar formulario de filtros con opciones: Buscar y Limpiar | Sistema |
| 4 | Action | Ingresar criterios de búsqueda y seleccionar "Buscar" | Actor |
| 5 | Action | Capturar datos | Sistema |
| 6 | Action | Ejecutar consulta de Empleados | Sistema |
| 7 | Action | Recuperar lista de resultados | Sistema |
| 8 | Decision | ¿Hay algun elemento en la lista? | Sistema |
| 9 | Action | Mostrar mensaje de búsqueda sin resultados con opción Finalizar | Sistema |
| 10 | Action | Mostrar lista de empleados con opción Seleccionar | Sistema |
| 11 | Action | Seleccionar "Finalizar" | Actor |
| 12 | Action | Seleccionar Empleado de la lista | Actor |
| 13 | StateNode | Final de actividad (Final) | Actor |
| 14 | Action | Mostrar Datos Basicos del Empleado | Sistema |
| 15 | Action | Mostrar opciones: Mas Detalles, Salir | Sistema |
| 16 | Action | Seleccionar Opciones | Actor |
| 17 | Decision | ¿Opcion Seleccionada? | Actor |
| 18 | MergeNode | Merge | Sistema |
| 19 | Action | Consultar datos detallados del empleado | Sistema |
| 20 | Action | Cerrar consulta y mostrar menú de consultas | Sistema |
| 21 | Action | Mostrar vista detallada del empleado con opción Cerrar | Sistema |
| 22 | StateNode | Final de actividad (Final) | Sistema |
| 23 | Action | Seleccionar "Cerrar" | Actor |
| 24 | Action | Mostrar mensaje de error de base de datos con opción Aceptar | Sistema |
| 25 | Action | Seleccionar "Aceptar" | Actor |
| 26 | Action | Cerrar mensaje y mostrar menú de consultas | Sistema |
| 27 | ActionPin | Empleado | Sistema |
| 28 | ActionPin | Empleado | Sistema |
| 29 | ActionPin | listaResultados | Sistema |
| 30 | ActionPin | listaResultados | Sistema |
| 31 | Event | Error al conectar a la base de datos | Sistema |
| 32 | InterruptibleActivityRegion | Region Interrumpible | Sistema |
| 33 | Object «datastore» | Empleado | Sistema |

## Decisiones

- **8. ¿Hay algun elemento en la lista?**
  - [No] → 9. Mostrar mensaje de búsqueda sin resultados con opción Finalizar
  - [Si] → 10. Mostrar lista de empleados con opción Seleccionar
- **17. ¿Opcion Seleccionada?**
  - [Salir] → 18. Merge
  - [Mas Detalles] → 19. Consultar datos detallados del empleado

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
| 8 | 9 | ControlFlow | No |
| 8 | 10 | ControlFlow | Si |
| 9 | 11 | ControlFlow |  |
| 10 | 12 | ControlFlow |  |
| 11 | 13 | ControlFlow |  |
| 12 | 14 | ControlFlow |  |
| 14 | 15 | ControlFlow |  |
| 15 | 16 | ControlFlow |  |
| 16 | 17 | ControlFlow |  |
| 17 | 18 | ControlFlow | Salir |
| 17 | 19 | ControlFlow | Mas Detalles |
| 18 | 20 | ControlFlow |  |
| 19 | 21 | ControlFlow |  |
| 20 | 22 | ControlFlow |  |
| 21 | 23 | ControlFlow |  |
| 23 | 18 | ControlFlow |  |
| 24 | 25 | ControlFlow |  |
| 25 | 26 | ControlFlow |  |
| 26 | 22 | ControlFlow |  |
| 29 | 30 | ObjectFlow |  |
| 31 | 24 | InterruptFlow |  |
| 33 | 27 | ObjectFlow |  |
| 33 | 28 | ObjectFlow |  |

## Diagrama

```mermaid
flowchart TD
    n1941(["1. Inicio (Inicio)"])
    n1942["2. Seleccionar la opcion #quot;Consultar Empleados#quot;"]
    n1944["3. Mostrar formulario de filtros con opciones: Buscar y Limpiar"]
    n1945["4. Ingresar criterios de búsqueda y seleccionar #quot;Buscar#quot;"]
    n1956["5. Capturar datos"]
    n1946["6. Ejecutar consulta de Empleados"]
    n1948["7. Recuperar lista de resultados"]
    n1957{{"8. ¿Hay algun elemento en la lista?"}}
    n1958["9. Mostrar mensaje de búsqueda sin resultados con opción Finalizar"]
    n1949["10. Mostrar lista de empleados con opción Seleccionar"]
    n1959["11. Seleccionar #quot;Finalizar#quot;"]
    n1952["12. Seleccionar Empleado de la lista"]
    n1960(["13. Final de actividad (Final)"])
    n1961["14. Mostrar Datos Basicos del Empleado"]
    n1953["15. Mostrar opciones: Mas Detalles, Salir"]
    n1962["16. Seleccionar Opciones"]
    n1963{{"17. ¿Opcion Seleccionada?"}}
    n2468(["18. Merge"])
    n1965["19. Consultar datos detallados del empleado"]
    n1964["20. Cerrar consulta y mostrar menú de consultas"]
    n2394["21. Mostrar vista detallada del empleado con opción Cerrar"]
    n1943(["22. Final de actividad (Final)"])
    n2395["23. Seleccionar #quot;Cerrar#quot;"]
    n1955["24. Mostrar mensaje de error de base de datos con opción Aceptar"]
    n2396["25. Seleccionar #quot;Aceptar#quot;"]
    n2397["26. Cerrar mensaje y mostrar menú de consultas"]
    n1947["27. Empleado"]
    n1966["28. Empleado"]
    n2392["29. listaResultados"]
    n2393["30. listaResultados"]
    n1954["31. Error al conectar a la base de datos"]
    n1939["32. Region Interrumpible"]
    n1950["33. Empleado"]
    n1941 --> n1942
    n1942 --> n1944
    n1944 --> n1945
    n1945 --> n1956
    n1946 --> n1948
    n1948 --> n1957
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
    n1959 --> n1960
    n1961 --> n1953
    n1962 --> n1963
    n1963 -->|"Salir"| n2468
    n1963 -->|"Mas Detalles"| n1965
    n1964 --> n1943
    n2392 -.-> n2393
    n1965 --> n2394
    n2394 --> n2395
    n2395 --> n2468
    n1955 --> n2396
    n2396 --> n2397
    n2397 --> n1943
    n2468 --> n1964
```
