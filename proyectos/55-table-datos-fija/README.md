# Tabla de datos (solo mostrar)

**Enunciat:** Mostra una taula amb capçalera en negreta (Nom | Edat | Ciutat) i 3 files de dades.

**En el Design:**

- Cada fila = TableRow con 3 **TextView**.
- Cabecera en negrita → en Attributes, `textStyle` = `bold`.
- TableLayout con `stretchColumns` = `*` para repartir el ancho.

**Si te piden otra cosa:**

- Que la tabla haga scroll si es larga → mete el TableLayout dentro de un ScrollView (ver chuleta 06).
- Línea separadora → `<View android:layout_height="1dp" android:background="#000000" />` entre filas (directo en el TableLayout).
