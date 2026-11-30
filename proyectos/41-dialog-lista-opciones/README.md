# Dialog con lista de opciones

**Enunciat:** Botó "Escollir color". Diàleg amb la llista Vermell, Verd, Blau. En triar-ne un, Toast "Has triat <color>".

**Si te piden otra cosa:**

- `posicion` empieza en 0 (Vermell = 0, Verd = 1, Blau = 2).
- Ojo: con `setItems` NO se puede usar `setMessage` (si pones mensaje, la lista no sale).
- Mostrar la elección en un TextView → `textView.text = colores[posicion]`.
