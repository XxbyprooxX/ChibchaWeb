<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_05_12_2026_v17.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DA-ACC-004 Crear Perfil

- **ID estable:** `DA-ACC-004` · **ea_guid:** `{B06CFBB3-51C5-F1FC-A773-BB01CAB09189}`
- **Paquete:** Model / Diagrama de actividades / Acceso y Seguridad / ACC-004 Crear Perfil
- **Caso de uso:** CU-ACC-004 Crear Perfil

## Carriles

- **Actor:** nodos 1, 2, 4, 5, 6, 14, 17, 34
- **Sistema:** nodos 3, 7, 8, 9, 10, 11, 12, 13, 15, 16, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33

## Nodos

| # | Tipo | Nombre | Carril |
|---|---|---|---|
| 1 | StateNode | Inicio (Inicio) | Actor |
| 2 | Action | Seleccionar "Crear Perfil" | Actor |
| 3 | Action | Mostrar formulario de registro con opciones: Confirmar y Cancelar | Sistema |
| 4 | MergeNode | Merge | Actor |
| 5 | Action | Completar Datos Personales | Actor |
| 6 | Action | Seleccionar "Confirmar" | Actor |
| 7 | Action | Capturar datos del formulario | Sistema |
| 8 | Action | Mostrar mensaje de error en los datos con opción Aceptar | Sistema |
| 9 | Action | Guardar credenciales en el almacén Usuario | Sistema |
| 10 | Action | Mostrar mensaje de error de base de datos con opción Aceptar | Sistema |
| 11 | Action | Mostrar mensaje de registro exitoso con opción Aceptar | Sistema |
| 12 | Action | ACC-005 Validar Datos | Sistema |
| 13 | Action | ACC-006 Realizar Autenticacion en dos pasos | Sistema |
| 14 | Action | Seleccionar "Aceptar" | Actor |
| 15 | Action | Guardar datos del cliente en el almacén Cliente | Sistema |
| 16 | Action | Mostrar mensaje de correo no verificado con opción Aceptar | Sistema |
| 17 | Action | Seleccionar "Aceptar" | Actor |
| 18 | Action | Cerrar mensaje y mostrar pantalla de inicio | Sistema |
| 19 | Action | Guardar datos del cliente en archivo de contingencia cifrado | Sistema |
| 20 | ActionPin | Usuario | Sistema |
| 21 | ActionPin | datosValidos | Sistema |
| 22 | ActionPin | Cliente | Sistema |
| 23 | ActionPin | datosRegistro | Sistema |
| 24 | ActionPin | datosRegistro | Sistema |
| 25 | Decision | ¿Resultado? | Sistema |
| 26 | Decision | ¿Intentos fallidos < 3? | Sistema |
| 27 | Decision | ¿Correo verificado? | Sistema |
| 28 | Event | Error al conectar a la base de datos | Sistema |
| 29 | InterruptibleActivityRegion | Region Interrumpible | Sistema |
| 30 | MergeNode | Merge | Sistema |
| 31 | MergeNode | Merge | Sistema |
| 32 | Object «datastore» | Usuario | Sistema |
| 33 | Object «datastore» | Cliente | Sistema |
| 34 | StateNode | Final de actividad (Final) | Actor |

## Decisiones

- **25. ¿Resultado?**
  - [No] → 8. Mostrar mensaje de error en los datos con opción Aceptar
  - [Sí] → 13. ACC-006 Realizar Autenticacion en dos pasos
- **26. ¿Intentos fallidos < 3?**
  - [Sí] → 4. Merge
  - [No] → 31. Merge
- **27. ¿Correo verificado?**
  - [Sí] → 9. Guardar credenciales en el almacén Usuario
  - [No] → 16. Mostrar mensaje de correo no verificado con opción Aceptar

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
| 8 | 14 | ControlFlow |  |
| 9 | 15 | ControlFlow |  |
| 10 | 30 | ControlFlow |  |
| 11 | 30 | ControlFlow |  |
| 13 | 27 | ControlFlow |  |
| 14 | 26 | ControlFlow |  |
| 15 | 11 | ControlFlow |  |
| 16 | 30 | ControlFlow |  |
| 17 | 31 | ControlFlow |  |
| 18 | 34 | ControlFlow |  |
| 19 | 10 | ControlFlow |  |
| 20 | 32 | ObjectFlow |  |
| 21 | 25 | ObjectFlow |  |
| 22 | 33 | ObjectFlow |  |
| 23 | 24 | ObjectFlow |  |
| 25 | 8 | ControlFlow | No |
| 25 | 13 | ControlFlow | Sí |
| 26 | 4 | ControlFlow | Sí |
| 26 | 31 | ControlFlow | No |
| 27 | 9 | ControlFlow | Sí |
| 27 | 16 | ControlFlow | No |
| 28 | 19 | InterruptFlow |  |
| 30 | 17 | ControlFlow |  |
| 31 | 18 | ControlFlow |  |

## Diagrama

```mermaid
flowchart TD
    n1801(["1. Inicio (Inicio)"])
    n1802["2. Seleccionar #quot;Crear Perfil#quot;"]
    n1803["3. Mostrar formulario de registro con opciones: Confirmar y Cancelar"]
    n2465(["4. Merge"])
    n1805["5. Completar Datos Personales"]
    n1806["6. Seleccionar #quot;Confirmar#quot;"]
    n2328["7. Capturar datos del formulario"]
    n1807["8. Mostrar mensaje de error en los datos con opción Aceptar"]
    n1811["9. Guardar credenciales en el almacén Usuario"]
    n1816["10. Mostrar mensaje de error de base de datos con opción Aceptar"]
    n1818["11. Mostrar mensaje de registro exitoso con opción Aceptar"]
    n1819["12. ACC-005 Validar Datos"]
    n1824["13. ACC-006 Realizar Autenticacion en dos pasos"]
    n2331["14. Seleccionar #quot;Aceptar#quot;"]
    n2334["15. Guardar datos del cliente en el almacén Cliente"]
    n2335["16. Mostrar mensaje de correo no verificado con opción Aceptar"]
    n2337["17. Seleccionar #quot;Aceptar#quot;"]
    n2338["18. Cerrar mensaje y mostrar pantalla de inicio"]
    n4278["19. Guardar datos del cliente en archivo de contingencia cifrado"]
    n1814["20. Usuario"]
    n1820["21. datosValidos"]
    n1827["22. Cliente"]
    n2329["23. datosRegistro"]
    n2330["24. datosRegistro"]
    n1821{{"25. ¿Resultado?"}}
    n2332{{"26. ¿Intentos fallidos < 3?"}}
    n2333{{"27. ¿Correo verificado?"}}
    n1815["28. Error al conectar a la base de datos"]
    n1812["29. Region Interrumpible"]
    n2336(["30. Merge"])
    n2339(["31. Merge"])
    n1813["32. Usuario"]
    n1826["33. Cliente"]
    n1809(["34. Final de actividad (Final)"])
    n1801 --> n1802
    n1802 --> n1803
    n1803 --> n2465
    n1805 --> n1806
    n1814 -.-> n1813
    n1815 -.-> n4278
    n1820 -.-> n1821
    n1821 -->|"No"| n1807
    n1821 -->|"Sí"| n1824
    n1827 -.-> n1826
    n1806 --> n2328
    n2329 -.-> n2330
    n1807 --> n2331
    n2331 --> n2332
    n2332 -->|"Sí"| n2465
    n1824 --> n2333
    n2333 -->|"Sí"| n1811
    n1811 --> n2334
    n2334 --> n1818
    n2333 -->|"No"| n2335
    n2335 --> n2336
    n1818 --> n2336
    n1816 --> n2336
    n2336 --> n2337
    n2337 --> n2339
    n2338 --> n1809
    n2332 -->|"No"| n2339
    n2339 --> n2338
    n2465 --> n1805
    n4278 --> n1816
```
