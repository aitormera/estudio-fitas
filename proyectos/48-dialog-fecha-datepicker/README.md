# Elegir fecha (DatePickerDialog)

**Enunciat:** Botó "Data" i TextView. En clicar s'obre un calendari; la data triada es mostra al TextView (dia/mes/any).

**Si te piden otra cosa:**

- OJO: el mes empieza en 0 (enero = 0), por eso `mes + 1`.
- Los 3 últimos parámetros son la fecha que sale marcada al abrir (hoy).
- Imports: `android.app.DatePickerDialog` y `java.util.Calendar` (ya en la plantilla).
