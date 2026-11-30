<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_29_11_2026_v15.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DA-ACC-004 Crear Perfil

- **ID estable:** `DA-ACC-004` · **ea_guid:** `{B06CFBB3-51C5-F1FC-A773-BB01CAB09189}`
- **Paquete:** Model / Diagrama de actividades / Acceso y Seguridad / ACC-004 Crear Perfil
- **Caso de uso:** CU-ACC-004 Crear Perfil

## Carriles

- **Actor:** nodos 1, 2, 4, 5, 6, 14, 17, 25, 33
- **Sistema:** nodos 3, 7, 8, 9, 10, 11, 12, 13, 15, 16, 18, 19, 20, 21, 22, 23, 24, 26, 27, 28, 29, 30, 31, 32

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
| 8 | Action | ACC-005 Validar Datos | Sistema |
| 9 | Action | Mostrar mensaje de error en los datos con opción Aceptar | Sistema |
| 10 | Action | Guardar credenciales en el almacén Usuario | Sistema |
| 11 | Action | Mostrar mensaje de error de base de datos con opción Aceptar | Sistema |
| 12 | Action | Mostrar mensaje de registro exitoso con opción Aceptar | Sistema |
| 13 | Action | ACC-006 Realizar Autenticacion en dos pasos | Sistema |
| 14 | Action | Seleccionar "Aceptar" | Actor |
| 15 | Action | Guardar datos del cliente en el almacén Cliente | Sistema |
| 16 | Action | Mostrar mensaje de correo no verificado con opción Aceptar | Sistema |
| 17 | Action | Seleccionar "Aceptar" | Actor |
| 18 | Action | Cerrar mensaje y mostrar pantalla de inicio | Sistema |
| 19 | ActionPin | Usuario | Sistema |
| 20 | ActionPin | datosValidos | Sistema |
| 21 | ActionPin | Cliente | Sistema |
| 22 | ActionPin | datosRegistro | Sistema |
| 23 | ActionPin | datosRegistro | Sistema |
| 24 | Decision | ¿Resultado? | Sistema |
| 25 | Decision | ¿Intentos fallidos < 3? | Actor |
| 26 | Decision | ¿Correo verificado? | Sistema |
| 27 | Event | Error al conectar a la base de datos | Sistema |
| 28 | InterruptibleActivityRegion | Region Interrumpible | Sistema |
| 29 | MergeNode | Merge | Sistema |
| 30 | MergeNode | Merge | Sistema |
| 31 | Object «datastore» | Usuario | Sistema |
| 32 | Object «datastore» | Cliente | Sistema |
| 33 | StateNode | Final de actividad (Final) | Actor |

## Decisiones

- **24. ¿Resultado?**
  - [No] → 9. Mostrar mensaje de error en los datos con opción Aceptar
  - [Sí] → 13. ACC-006 Realizar Autenticacion en dos pasos
- **25. ¿Intentos fallidos < 3?**
  - [Sí] → 4. Merge
  - [No] → 30. Merge
- **26. ¿Correo verificado?**
  - [Sí] → 10. Guardar credenciales en el almacén Usuario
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
| 7 | 8 | ControlFlow |  |
| 9 | 14 | ControlFlow |  |
| 10 | 15 | ControlFlow |  |
| 11 | 29 | ControlFlow |  |
| 12 | 29 | ControlFlow |  |
| 13 | 26 | ControlFlow |  |
| 14 | 25 | ControlFlow |  |
| 15 | 12 | ControlFlow |  |
| 16 | 29 | ControlFlow |  |
| 17 | 30 | ControlFlow |  |
| 18 | 33 | ControlFlow |  |
| 19 | 31 | ObjectFlow |  |
| 20 | 24 | ObjectFlow |  |
| 21 | 32 | ObjectFlow |  |
| 22 | 23 | ObjectFlow |  |
| 24 | 9 | ControlFlow | No |
| 24 | 13 | ControlFlow | Sí |
| 25 | 4 | ControlFlow | Sí |
| 25 | 30 | ControlFlow | No |
| 26 | 10 | ControlFlow | Sí |
| 26 | 16 | ControlFlow | No |
| 27 | 11 | InterruptFlow |  |
| 29 | 17 | ControlFlow |  |
| 30 | 18 | ControlFlow |  |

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
    n1819["8. ACC-005 Validar Datos"]
    n1807["9. Mostrar mensaje de error en los datos con opción Aceptar"]
    n1811["10. Guardar credenciales en el almacén Usuario"]
    n1816["11. Mostrar mensaje de error de base de datos con opción Aceptar"]
    n1818["12. Mostrar mensaje de registro exitoso con opción Aceptar"]
    n1824["13. ACC-006 Realizar Autenticacion en dos pasos"]
    n2331["14. Seleccionar #quot;Aceptar#quot;"]
    n2334["15. Guardar datos del cliente en el almacén Cliente"]
    n2335["16. Mostrar mensaje de correo no verificado con opción Aceptar"]
    n2337["17. Seleccionar #quot;Aceptar#quot;"]
    n2338["18. Cerrar mensaje y mostrar pantalla de inicio"]
    n1814["19. Usuario"]
    n1820["20. datosValidos"]
    n1827["21. Cliente"]
    n2329["22. datosRegistro"]
    n2330["23. datosRegistro"]
    n1821{{"24. ¿Resultado?"}}
    n2332{{"25. ¿Intentos fallidos < 3?"}}
    n2333{{"26. ¿Correo verificado?"}}
    n1815["27. Error al conectar a la base de datos"]
    n1812["28. Region Interrumpible"]
    n2336(["29. Merge"])
    n2339(["30. Merge"])
    n1813["31. Usuario"]
    n1826["32. Cliente"]
    n1809(["33. Final de actividad (Final)"])
    n1801 --> n1802
    n1802 --> n1803
    n1803 --> n2465
    n1805 --> n1806
    n1814 -.-> n1813
    n1815 -.-> n1816
    n1820 -.-> n1821
    n1821 -->|"No"| n1807
    n1821 -->|"Sí"| n1824
    n1827 -.-> n1826
    n1806 --> n2328
    n2328 --> n1819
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
```
