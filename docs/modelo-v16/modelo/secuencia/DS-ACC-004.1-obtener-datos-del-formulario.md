<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_01_12_2026_v16.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DS-ACC-004.1 Obtener datos del formulario

- **ID estable:** `DS-ACC-004.1` · **ea_guid:** `{30EADC52-87C4-408B-B730-D6729F7E5D04}`
- **Caso de uso:** CU-ACC-004 Crear Perfil

FormularioPerfil.obtenerDatos() en modo REGISTRO_CLIENTE (FormularioPerfil.java).

## Lifelines

| # | Lifeline | Tipo | Estereotipo | Clasificador | Nota |
|---|---|---|---|---|---|
| 1 | formulario | Sequence |  | FormularioPerfil | Campo formulario de CrearPerfilPanel. |
| 2 | d | Sequence |  | DatosPerfil | DatosPerfil de la GUI (controlador.simulado.modelo), variable local. |
| 3 |  | Sequence |  | Direccion | new Direccion(…) de la GUI, asignada a d.direccion. |
| 4 | tipoId | Sequence |  | JComboBox | Campo tipoId de FormularioPerfil (Componentes.combo). |
| 5 | identificacion | Sequence |  | CampoTexto | Campo identificacion de FormularioPerfil. |
| 6 | nombre | Sequence |  | CampoTexto | Campo nombre de FormularioPerfil. |
| 7 | correo | Sequence |  | CampoTexto | Campo correo de FormularioPerfil. |
| 8 | telefono | Sequence |  | CampoTexto | Campo telefono de FormularioPerfil. |
| 9 | direccion | Sequence |  | CampoTexto | Campo direccion de FormularioPerfil. |
| 10 | ciudad | Sequence |  | CampoTexto | Campo ciudad de FormularioPerfil. |
| 11 | departamento | Sequence |  | CampoTexto | Campo departamento de FormularioPerfil. |
| 12 | pais | Sequence |  | CampoTexto | Campo pais de FormularioPerfil. |
| 13 | codigoPostal | Sequence |  | CampoTexto | Campo codigoPostal de FormularioPerfil. |
| 14 | usuario | Sequence |  | CampoTexto | Campo usuario de FormularioPerfil. |
| 15 | clave | Sequence |  | CampoClave | Campo clave de FormularioPerfil. |
| 16 | confirmacion | Sequence |  | CampoClave | Campo confirmacion de FormularioPerfil. |
| 17 | codigoEmpleado | Sequence |  | CampoTexto | Campo codigoEmpleado de FormularioPerfil. |
| 18 | area | Sequence |  | JComboBox | Campo area de FormularioPerfil (Componentes.combo). |
| 19 | nivel | Sequence |  | JComboBox | Campo nivel de FormularioPerfil (Componentes.combo). |
| 20 | codigoDistribuidor | Sequence |  | CampoTexto | Campo codigoDistribuidor de FormularioPerfil. |
| 21 | plan | Sequence |  | JComboBox | Campo plan de FormularioPerfil (Componentes.combo). |
| 22 | periodo | Sequence |  | JComboBox | Campo periodo de FormularioPerfil (Componentes.combo). |
| 23 | franquicia | Sequence |  | JComboBox | Campo franquicia de FormularioPerfil (Componentes.combo). |
| 24 | numeroTarjeta | Sequence |  | CampoTexto | Campo numeroTarjeta de FormularioPerfil. |
| 25 | titular | Sequence |  | CampoTexto | Campo titular de FormularioPerfil. |
| 26 | mes | Sequence |  | JComboBox | Campo mes de FormularioPerfil (Componentes.combo). |
| 27 | anio | Sequence |  | JComboBox | Campo anio de FormularioPerfil (Componentes.combo). |
| 28 | cvv | Sequence |  | CampoClave | Campo cvv de FormularioPerfil. |

## Fragmentos combinados

- **opt** [nivel.isEnabled()] — 
- **opt** [mes.getSelectedItem() != null] — 
- **opt** [anio.getSelectedItem() != null] — 

## Mensajes

| # | Desde | Hacia | Mensaje | Tipo | Fragmento(s) |
|---|---|---|---|---|---|
| 1 | formulario : FormularioPerfil | formulario : FormularioPerfil | obtenerDatos() | Synchronous |  |
| 2 | formulario : FormularioPerfil | d : DatosPerfil | «create» DatosPerfil() | Synchronous · new |  |
| 3 | formulario : FormularioPerfil | tipoId : JComboBox | getSelectedItem() | Synchronous |  |
| 4 | tipoId : JComboBox | formulario : FormularioPerfil | (TipoIdentificacion) | retorno |  |
| 5 | formulario : FormularioPerfil | identificacion : CampoTexto | valor() | Synchronous |  |
| 6 | formulario : FormularioPerfil | nombre : CampoTexto | valor() | Synchronous |  |
| 7 | formulario : FormularioPerfil | correo : CampoTexto | valor() | Synchronous |  |
| 8 | formulario : FormularioPerfil | telefono : CampoTexto | valor() | Synchronous |  |
| 9 | formulario : FormularioPerfil | direccion : CampoTexto | valor() | Synchronous |  |
| 10 | formulario : FormularioPerfil | ciudad : CampoTexto | valor() | Synchronous |  |
| 11 | formulario : FormularioPerfil | departamento : CampoTexto | valor() | Synchronous |  |
| 12 | formulario : FormularioPerfil | pais : CampoTexto | valor() | Synchronous |  |
| 13 | formulario : FormularioPerfil | codigoPostal : CampoTexto | valor() | Synchronous |  |
| 14 | formulario : FormularioPerfil | : Direccion | «create» Direccion(direccion.valor(), ciudad.valor(), departamento.valor(), pais.valor(), codigoPostal.valor()) | Synchronous · new |  |
| 15 | formulario : FormularioPerfil | usuario : CampoTexto | valor() | Synchronous |  |
| 16 | formulario : FormularioPerfil | clave : CampoClave | valor() | Synchronous |  |
| 17 | formulario : FormularioPerfil | confirmacion : CampoClave | valor() | Synchronous |  |
| 18 | formulario : FormularioPerfil | codigoEmpleado : CampoTexto | valor() | Synchronous |  |
| 19 | formulario : FormularioPerfil | area : JComboBox | getSelectedItem() | Synchronous |  |
| 20 | area : JComboBox | formulario : FormularioPerfil | (AreaEmpleado) | retorno |  |
| 21 | formulario : FormularioPerfil | nivel : JComboBox | isEnabled() | Synchronous |  |
| 22 | formulario : FormularioPerfil | nivel : JComboBox | getSelectedItem() | Synchronous | opt [nivel.isEnabled()] |
| 23 | nivel : JComboBox | formulario : FormularioPerfil | (NivelSoporte) | retorno | opt [nivel.isEnabled()] |
| 24 | formulario : FormularioPerfil | codigoDistribuidor : CampoTexto | valor() | Synchronous |  |
| 25 | formulario : FormularioPerfil | plan : JComboBox | getSelectedItem() | Synchronous |  |
| 26 | plan : JComboBox | formulario : FormularioPerfil | (PlanHosting) | retorno |  |
| 27 | formulario : FormularioPerfil | periodo : JComboBox | getSelectedItem() | Synchronous |  |
| 28 | periodo : JComboBox | formulario : FormularioPerfil | (PeriodoPago) | retorno |  |
| 29 | formulario : FormularioPerfil | franquicia : JComboBox | getSelectedItem() | Synchronous |  |
| 30 | franquicia : JComboBox | formulario : FormularioPerfil | (FranquiciaTarjeta) | retorno |  |
| 31 | formulario : FormularioPerfil | numeroTarjeta : CampoTexto | valor() | Synchronous |  |
| 32 | formulario : FormularioPerfil | titular : CampoTexto | valor() | Synchronous |  |
| 33 | formulario : FormularioPerfil | mes : JComboBox | getSelectedItem() | Synchronous |  |
| 34 | formulario : FormularioPerfil | mes : JComboBox | getSelectedItem() | Synchronous | opt [mes.getSelectedItem() != null] |
| 35 | mes : JComboBox | formulario : FormularioPerfil | (Integer) | retorno | opt [mes.getSelectedItem() != null] |
| 36 | formulario : FormularioPerfil | anio : JComboBox | getSelectedItem() | Synchronous |  |
| 37 | formulario : FormularioPerfil | anio : JComboBox | getSelectedItem() | Synchronous | opt [anio.getSelectedItem() != null] |
| 38 | anio : JComboBox | formulario : FormularioPerfil | (Integer) | retorno | opt [anio.getSelectedItem() != null] |
| 39 | formulario : FormularioPerfil | cvv : CampoClave | valor() | Synchronous |  |
| 40 | formulario : FormularioPerfil | formulario : FormularioPerfil | d: DatosPerfil | retorno |  |
