# Login en tabla

**Enunciat:** TableLayout amb "Usuari:" + EditText i "Contrasenya:" + EditText (punts). Botó "Entrar": si és admin / 1234 → Toast "Correcte", si no → "Incorrecte".

**En el Design:**

- Igual que el 50. Para la contraseña usa Palette → Text → **Password** (o inputType `textPassword`).

**Si te piden otra cosa:**

- Mostrar en TextView en vez de Toast → añade otra TableRow con un TextView y `textView.text = ...`.
