<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_01_12_2026_v16.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DS-ACC-006.1 Ejemplificar VerificacionCorreoDialog

- **ID estable:** `DS-ACC-006.1` · **ea_guid:** `{C7937C61-81DA-4093-B3F7-E0DB81AA1CDE}`
- **Caso de uso:** CU-ACC-006 Realizar Autenticacion en Dos Pasos

Constructor privado de VerificacionCorreoDialog (VerificacionCorreoDialog.java).

## Lifelines

| # | Lifeline | Tipo | Estereotipo | Clasificador | Nota |
|---|---|---|---|---|---|
| 1 | d | Sequence |  | VerificacionCorreoDialog | Diálogo modal; lo ejemplifica VerificacionCorreoDialog.verificar. |
| 2 | codigo | Sequence |  | CampoTexto | Campo codigo del diálogo. |
| 3 | raiz | Sequence |  | JPanel | Variable local del constructor. |
| 4 | centro | Sequence |  | JPanel | Variable local del constructor. |
| 5 | verificar | Sequence |  | Boton | Botón «Verificar» (variable local). |
| 6 | reenviar | Sequence |  | Boton | Botón «Reenviar código» (variable local). |
| 7 | cancelar | Sequence |  | Boton | Botón «Cancelar» (variable local). |
| 8 |  | Sequence |  | Componentes | Clase con métodos estáticos. |
| 9 | p | Sequence |  | JPanel | Fila de botones de Componentes.filaBotones (cancelar, reenviar, verificar). |

## Fragmentos combinados

- **loop** [b : botones] — 

## Mensajes

| # | Desde | Hacia | Mensaje | Tipo | Fragmento(s) |
|---|---|---|---|---|---|
| 1 | d : VerificacionCorreoDialog | d : VerificacionCorreoDialog | super(padre, "Verificación de correo electrónico", ModalityType.APPLICATION_MODAL) | Synchronous |  |
| 2 | d : VerificacionCorreoDialog | codigo : CampoTexto | «create» CampoTexto("000000", 8) | Synchronous · new |  |
| 3 | d : VerificacionCorreoDialog | raiz : JPanel | «create» JPanel(new BorderLayout(0, 16)) | Synchronous · new |  |
| 4 | d : VerificacionCorreoDialog | centro : JPanel | «create» JPanel(new BorderLayout(0, 12)) | Synchronous · new |  |
| 5 | d : VerificacionCorreoDialog | centro : JPanel | add(codigo, BorderLayout.CENTER) | Synchronous |  |
| 6 | d : VerificacionCorreoDialog | raiz : JPanel | add(centro, BorderLayout.CENTER) | Synchronous |  |
| 7 | d : VerificacionCorreoDialog | verificar : Boton | «create» Boton("Verificar", Boton.Variante.PRIMARIO, e -> verificar()) | Synchronous · new |  |
| 8 | d : VerificacionCorreoDialog | reenviar : Boton | «create» Boton("Reenviar código", Boton.Variante.SECUNDARIO, e -> enviar()) | Synchronous · new |  |
| 9 | d : VerificacionCorreoDialog | cancelar : Boton | «create» Boton("Cancelar", Boton.Variante.SECUNDARIO, e -> dispose()) | Synchronous · new |  |
| 10 | d : VerificacionCorreoDialog | : Componentes | filaBotones(FlowLayout.RIGHT, cancelar, reenviar, verificar) | Synchronous |  |
| 11 | : Componentes | p : JPanel | «create» JPanel(new FlowLayout(alineacion, 10, 0)) | Synchronous · new |  |
| 12 | : Componentes | p : JPanel | add(cancelar) | Synchronous | loop [b : botones] |
| 13 | : Componentes | p : JPanel | add(reenviar) | Synchronous | loop [b : botones] |
| 14 | : Componentes | p : JPanel | add(verificar) | Synchronous | loop [b : botones] |
| 15 | : Componentes | d : VerificacionCorreoDialog | p: JPanel | retorno |  |
| 16 | d : VerificacionCorreoDialog | raiz : JPanel | add(Componentes.filaBotones(…), BorderLayout.SOUTH) | Synchronous |  |
| 17 | d : VerificacionCorreoDialog | d : VerificacionCorreoDialog | getRootPane().setDefaultButton(verificar) | Synchronous |  |
| 18 | d : VerificacionCorreoDialog | d : VerificacionCorreoDialog | setContentPane(raiz) | Synchronous |  |
| 19 | d : VerificacionCorreoDialog | d : VerificacionCorreoDialog | pack() | Synchronous |  |
