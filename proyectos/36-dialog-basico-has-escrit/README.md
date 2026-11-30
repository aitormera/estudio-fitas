# Dialog básico: "Has escrit ..." (Fita 0 con Dialog)

**Enunciat:** Botó "Dialog" i un EditText. En clicar, apareix un diàleg amb el missatge "Has escrit <text>" i un botó "D'acord".

**Si te piden otra cosa:**

- Sin título → borra la línea `.setTitle(...)`.
- `null` en el botón = solo cierra el diálogo.
- Toast Y diálogo → pon la línea del Toast antes de `AlertDialog.Builder`.
- Import necesario: `import androidx.appcompat.app.AlertDialog` (ya está en la plantilla).
