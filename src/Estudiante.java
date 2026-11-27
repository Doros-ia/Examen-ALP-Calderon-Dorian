/**
 * Representa a un estudiante con su codigo, nombre y tres calificaciones.
 * Los atributos son privados (encapsulamiento) y se accede a ellos con getters.
 */
public class Estudiante {

    private String codigo;
    private String nombre;
    private int[] notas;          // arreglo unidimensional de 3 calificaciones

    // Constructor: recibe todos los datos del estudiante
    public Estudiante(String codigo, String nombre, int[] notas) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.notas = notas;
    }

    // ---------- Metodos de acceso (getters) ----------
    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int[] getNotas() {
        return notas;
    }

    // ---------- Metodos de procesamiento ----------

    /** Promedio de las notas. Se usa double para evitar la division entera. */
    public double calcularPromedio() {
        int suma = 0;                         // acumulador
        for (int i = 0; i < notas.length; i++) {
            suma += notas[i];
        }
        return (double) suma / notas.length;  // el cast evita truncar: 45/3.0
    }

    /** Recorre el arreglo buscando la nota mas alta. */
    public int obtenerNotaMaxima() {
        int max = notas[0];
        for (int i = 1; i < notas.length; i++) {
            if (notas[i] > max) {
                max = notas[i];
            }
        }
        return max;
    }

    /** Recorre el arreglo buscando la nota mas baja. */
    public int obtenerNotaMinima() {
        int min = notas[0];
        for (int i = 1; i < notas.length; i++) {
            if (notas[i] < min) {
                min = notas[i];
            }
        }
        return min;
    }

    /** APROBADO si el promedio es MAYOR O IGUAL al limite (ojo con el caso igual). */
    public String obtenerEstado(double limite) {
        if (calcularPromedio() >= limite) {
            return "APROBADO";
        } else {
            return "REPROBADO";
        }
    }

    /** Linea con el formato obligatorio del archivo: E001;Ana Torres;15;18;12 */
    public String aLineaArchivo() {
        return codigo + ";" + nombre + ";" + notas[0] + ";" + notas[1] + ";" + notas[2];
    }

    /** Ficha completa del estudiante para mostrar en consola. */
    public String mostrarDetalle(double limite) {
        return "Codigo:      " + codigo + "\n"
             + "Nombre:      " + nombre + "\n"
             + "Notas:       " + notas[0] + " - " + notas[1] + " - " + notas[2] + "\n"
             + "Promedio:    " + String.format("%.2f", calcularPromedio()) + "\n"
             + "Nota maxima: " + obtenerNotaMaxima() + "\n"
             + "Nota minima: " + obtenerNotaMinima() + "\n"
             + "Estado:      " + obtenerEstado(limite);
    }
}
