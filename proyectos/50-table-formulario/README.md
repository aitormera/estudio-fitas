# Formulario en tabla (etiqueta + campo)

**Enunciat:** Fes un TableLayout amb dues files: "Nom:" + EditText i "Edat:" + EditText. A sota, un botó "Enviar" que mostra un Toast "Nom: <nom>, Edat: <edat>".

**En el Design:**

- Arrastra un **TableLayout** (Palette → Layouts). En Attributes pon `stretchColumns` = `1`.
- Dentro, arrastra un **TableRow** por cada fila.
- En cada TableRow: un **TextView** (text `Nom:`) y un **Plain Text** (id `editNom`). Igual para Edat con **Number** (id `editEdat`).
- Última TableRow: un **Button** (id `button`, text `Enviar`, `layout_span` = `2`, `textAllCaps` = false).

**Si te piden otra cosa:**

- Más campos → copia una `<TableRow>` entera y cambia texto e id.
- `stretchColumns="1"` = la columna 1 (la de los EditText, se cuenta desde 0) ocupa todo el ancho sobrante.
- `layout_span="2"` = el botón ocupa 2 columnas.
