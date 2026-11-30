# Dialog que pide un texto (EditText dentro)

**Enunciat:** Botó "Nom" i un TextView. En clicar, diàleg que demana el nom. En "D'acord", el TextView mostra "Hola, <nom>".

**Si te piden otra cosa:**

- El EditText se crea en código (`EditText(this)`), NO va en el XML.
- Solo números en ese EditText → `input.inputType = android.text.InputType.TYPE_CLASS_NUMBER` (antes del Builder).
- Resultado en Toast → cambia la línea de `textView.text` por el Toast.
