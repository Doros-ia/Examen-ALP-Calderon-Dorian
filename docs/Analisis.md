# Análisis del problema – AulaLogic

## 1. Descripción
La Universidad Técnica de Ambato necesita un sistema de consola para registrar, consultar, procesar y guardar las calificaciones de los estudiantes de una asignatura. Los registros se conservan en un archivo de texto y el sistema genera indicadores del rendimiento del curso.

**Variantes:** el programa admite todas (A=11, B=12, C=13, D=14, E=15, F=16, G=17, H=18). La variante se pide al iniciar y se valida; el límite se obtiene con un `switch`.

## 2. Entrada – Proceso – Salida

| Entrada | Proceso | Salida |
|---|---|---|
| Variante (char A–H) | Validar la letra y obtener el límite con `switch` | Límite de aprobación (11 a 18) |
| Opción del menú (int) | `switch` dentro de un `do-while` que se repite hasta la opción 6 | Ejecución de la opción o mensaje "Opción incorrecta" |
| Código (String), nombre (String) | Validar que no estén vacíos, no tengan `;` y que el código no se repita | Mensaje de error o continuación del registro |
| 3 calificaciones (int) | Validar el rango 0–20 con `do-while` (se piden de nuevo si están mal) y guardarlas en `int[3]` | Objeto `Estudiante` agregado al `ArrayList` |
| Código a buscar | Búsqueda secuencial en el `ArrayList` | Ficha completa o "No existe" |
| — (lista de estudiantes) | Contadores, acumuladores, máximo/mínimo, burbuja | Reporte académico |
| Archivo `datos/estudiantes.txt` | Lectura línea por línea, `split(";")`, `Integer.parseInt` | Lista recuperada al iniciar |

## 3. Fórmulas
- **Promedio del estudiante** = (n1 + n2 + n3) / 3.0 → `double`, sin división entera.
- **Estado** = `APROBADO` si promedio ≥ límite de la variante, si no `REPROBADO`.
- **Promedio general** = Σ promedios / total de estudiantes (si total = 0 → 0).
- **% aprobados** = aprobados × 100.0 / total (si total = 0 → 0).

## 4. Diseño de clases

```
+---------------------------+        +------------------------------+
| Estudiante                |        | GestionAcademica             |
|---------------------------|  0..*  |------------------------------|
| - codigo : String         |<-------| - estudiantes: ArrayList     |
| - nombre : String         |        | - limiteAprobacion: double   |
| - notas  : int[]          |        |------------------------------|
|---------------------------|        | + registrarEstudiante()      |
| + calcularPromedio()      |        | + existeCodigo()             |
| + obtenerNotaMaxima()     |        | + buscarPorCodigo()          |
| + obtenerNotaMinima()     |        | + listarEstudiantes()        |
| + obtenerEstado(limite)   |        | + contarAprobados()          |
| + aLineaArchivo()         |        | + calcularPromedioGeneral()  |
| + mostrarDetalle(limite)  |        | + obtenerMejor/PeorPromedio()|
+---------------------------+        | + ordenarPorPromedio()       |
                                     | + generarReporte()           |
+---------------------------+        +------------------------------+
| GestorArchivos            |                      ^
|---------------------------|                      |
| - rutaArchivo : String    |        +------------------------------+
|---------------------------|<-------| Main                         |
| + guardar(lista) : boolean|        | menú, lectura de datos,      |
| + leer() : ArrayList      |        | coordinación de las clases   |
+---------------------------+        +------------------------------+
```

## 5. Algoritmo del programa principal (pseudocódigo)
```
INICIO
  leer variante (A–H) y obtener límite
  lista ← GestorArchivos.leer()          // recuperación automática
  HACER
     mostrar menú
     leer opcion (si no es número → pedir de nuevo)
     SEGÚN opcion
        1: registrar (validar código, nombre y notas)
        2: listar
        3: buscar por código
        4: generar reporte (si lista vacía → mensaje)
        5: guardar
        6: guardar y salir
        otro: "Opción incorrecta"
  MIENTRAS opcion ≠ 6
FIN
```

## 6. Decisiones
- El promedio y el estado **no se guardan** en el archivo: se recalculan desde las notas cada vez que se cargan.
- El archivo se **sobrescribe completo** al guardar (FileWriter sin append), así no se duplican registros.
- En empates de máximo/mínimo se muestra el primero registrado (comparación estricta `>` / `<`).
- El ordenamiento usa el método de la burbuja sobre una copia, para no alterar el orden de registro.
- El código se convierte a mayúsculas, así `e001` y `E001` cuentan como el mismo código.
