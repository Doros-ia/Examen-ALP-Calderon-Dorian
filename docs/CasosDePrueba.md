# Casos de prueba – AulaLogic (Variante C, límite = 13)

| Caso | Situación | Entrada | Resultado esperado | Resultado obtenido | Estado |
|---|---|---|---|---|---|
| CP01 | Registro correcto | Opción 1 → `E001`, `Ana Torres`, 15, 18, 12 | "Estudiante registrado correctamente", promedio 15,00, APROBADO | "Estudiante registrado correctamente. Promedio: 15,00 \| Estado: APROBADO" | ✅ Aprobado |
| CP02 | Código duplicado | Opción 1 → `E001` | Mensaje de código repetido y no se registra | "Error: ya existe un estudiante con el codigo E001." | ✅ Aprobado |
| CP03 | Calificación fuera de rango | Opción 1 → `E002`, `Luis Perez`, 8, 10, **25**, 12 | Rechaza 25 y vuelve a pedir la nota 3 | "Calificacion fuera de rango. Debe estar entre 0 y 20." y se pidió otra vez; registrado con 8-10-12 | ✅ Aprobado |
| CP04 | Promedio igual al límite | Opción 1 → `E004`, `Carlos Mena`, 13, 13, 13 | Promedio 13,00 → APROBADO | "Promedio: 13,00 \| Estado: APROBADO" | ✅ Aprobado |
| CP05 | Búsqueda existente | Opción 3 → `E004` | Ficha con notas, promedio, máx., mín. y estado | Ficha completa: 13-13-13, prom. 13,00, máx. 13, mín. 13, APROBADO | ✅ Aprobado |
| CP06 | Búsqueda inexistente | Opción 3 → `E999` | Mensaje informativo | "No existe un estudiante con el codigo E999." | ✅ Aprobado |
| CP07 | Reporte sin estudiantes | Archivo eliminado, opción 4 | Mensaje sin error ni división entre cero | "No hay estudiantes registrados. No se puede generar el reporte." | ✅ Aprobado |
| CP08 | Guardar y recuperar | Registrar 5 estudiantes → opción 6 → volver a ejecutar → opción 2 | Se cargan los 5 registros sin duplicar | "Registros cargados: 5" y el listado muestra los 5; el archivo tiene 5 líneas | ✅ Aprobado |

Las capturas de cada caso están en la carpeta `evidencias/`.

## Pruebas adicionales

| Caso | Situación | Entrada | Resultado obtenido | Estado |
|---|---|---|---|---|
| CP09 | Nombre con punto y coma | `so;fia` | "No puede estar vacio ni contener punto y coma (;)." y se pidió de nuevo | ✅ |
| CP10 | Nota negativa | -1 | Rechazada y se pidió de nuevo | ✅ |
| CP11 | Opción no numérica | `abc` | "Valor no valido, ingrese un numero entero" sin que el programa se cayera | ✅ |
| CP12 | Opción fuera de rango | 9 | "Opcion incorrecta. Ingrese un numero del 1 al 6." | ✅ |

## Prueba de escritorio del reporte (datos de prueba)

| Código | Notas | Suma | Promedio | Estado (≥13) |
|---|---|---|---|---|
| E001 | 15, 18, 12 | 45 | 15,00 | APROBADO |
| E002 | 8, 10, 12 | 30 | 10,00 | REPROBADO |
| E003 | 20, 18, 19 | 57 | 19,00 | APROBADO |
| E004 | 13, 13, 13 | 39 | 13,00 | APROBADO |
| E005 | 11, 12, 14 | 37 | 12,33 | REPROBADO |

- Promedio general = (15 + 10 + 19 + 13 + 12,33) / 5 = **13,87**
- Aprobados = 3 → 3 × 100 / 5 = **60 %**
- Más alto: E003 (19,00). Más bajo: E002 (10,00)
- Bajo el promedio general: E002, E004, E005
- Orden: E003 > E001 > E004 > E005 > E002

El resultado del programa coincide con la prueba de escritorio.
