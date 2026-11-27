# Examen-ALP – Sistema AulaLogic

**Universidad Técnica de Ambato** – Facultad de Ingeniería en Sistemas, Electrónica e Industrial
**Carrera:** Ingeniería de Software · **Asignatura:** Algoritmos y Lógica de Programación · **Nivel:** Primero

| Dato | Valor |
|---|---|
| Estudiante | Calderon Dorian |
| Variante asignada | **Todas (A–H)**: se elige al iniciar el programa |
| Lenguaje | Java (JDK 17 o superior) |
| Repositorio | https://github.com/Doros-ia/Examen-ALP-Calderon-Dorian |

## Descripción del problema
Sistema de consola para registrar, consultar, procesar y guardar las calificaciones de los estudiantes de una asignatura. Los registros se guardan en `datos/estudiantes.txt` y se recuperan automáticamente al iniciar. El sistema calcula el promedio, la nota máxima y la mínima, y el estado de cada estudiante, además de un reporte académico del curso.

## Estructura
```
Examen-ALP-Calderon-Dorian/
|-- README.md
|-- src/
|   |-- Main.java              -> menú y flujo principal
|   |-- Estudiante.java        -> datos y cálculos de un estudiante
|   |-- GestionAcademica.java  -> registro, búsqueda, reporte y ordenamiento
|   `-- GestorArchivos.java    -> lectura y escritura del archivo
|-- datos/
|   `-- estudiantes.txt
|-- docs/
|   |-- Analisis.md
|   `-- CasosDePrueba.md
`-- evidencias/
    |-- Ejecucion.png
    `-- capturas de CP01..CP08 y de las variantes A..H
```

## Compilación y ejecución
Ejecutar desde la carpeta raíz del proyecto, para que la ruta `datos/estudiantes.txt` se resuelva correctamente:

```bash
javac -encoding UTF-8 -d out src/*.java
java -cp out Main
```

Al iniciar, el programa pide la variante asignada por el docente:

| Variante | A | B | C | D | E | F | G | H |
|---|---|---|---|---|---|---|---|---|
| Promedio mínimo | 11 | 12 | 13 | 14 | 15 | 16 | 17 | 18 |

Si se ingresa una letra no válida, se vuelve a pedir. El límite se obtiene con un `switch` en `obtenerLimite(char)`.

## Funcionalidades implementadas
- **RF01** Registro con validación: código único, código y nombre sin estar vacíos y sin `;`, notas entre 0 y 20 (si la nota es incorrecta se vuelve a pedir). Las notas se guardan en un `int[]` y los estudiantes en un `ArrayList`.
- **RF02** Promedio en `double` (sin división entera), nota máxima, nota mínima y estado APROBADO/REPROBADO según la variante elegida (A–H).
- **RF03** Búsqueda por código con ficha completa, o un mensaje si el código no existe.
- **RF04** Reporte con total, aprobados, reprobados, promedio general, % de aprobados, promedio más alto y más bajo, estudiantes bajo el promedio general y listado de mayor a menor (burbuja). El reporte controla la lista vacía.
- **RF05** Persistencia con `FileWriter`/`BufferedWriter` y `FileReader`/`BufferedReader`, con carga automática, `try-catch`, manejo del archivo inexistente y reescritura completa sin duplicados. Los promedios y estados se recalculan al cargar.
- Menú repetitivo con `do-while` + `switch`. Las opciones no numéricas o fuera de rango no cierran el programa, y antes de salir se guardan los registros.

## Limitaciones
- Solo permite registrar estudiantes. No se pueden editar ni eliminar registros (el enunciado no lo pide).
- Los decimales se muestran con el formato regional del sistema (coma en Ecuador).
- Un archivo con líneas mal formadas no detiene el programa: esas líneas se omiten con un aviso.
