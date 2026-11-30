# Dialog Sí / No con Toast según la respuesta

**Enunciat:** Botó "Pregunta". Mostra un diàleg "Vols continuar?" amb botons "Sí" i "No". Segons el que es premi, Toast "Has dit sí" o "Has dit no".

**Si te piden otra cosa:**

- `{ _, _ -> ... }` = el código que se ejecuta al pulsar ese botón. Los `_` son parámetros que no usamos.
- Positive = botón de la derecha (Sí/Acceptar). Negative = el de su izquierda (No/Cancel·lar).
- Para que "No" solo cierre → `.setNegativeButton("No", null)`.
