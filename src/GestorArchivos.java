import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Guarda y lee los registros en datos/estudiantes.txt
 * Formato de cada linea: CODIGO;NOMBRE;NOTA1;NOTA2;NOTA3
 */
public class GestorArchivos {

    private String rutaArchivo;

    public GestorArchivos(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
    }

    /**
     * Sobrescribe el archivo completo con la lista actual (FileWriter sin "append"),
     * asi nunca se duplican registros. Devuelve true si se guardo bien.
     */
    public boolean guardar(ArrayList<Estudiante> estudiantes) {
        File archivo = new File(rutaArchivo);
        File carpeta = archivo.getParentFile();
        if (carpeta != null && !carpeta.exists()) {
            carpeta.mkdirs();                       // crea datos/ si no existe
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivo))) {
            for (Estudiante e : estudiantes) {
                bw.write(e.aLineaArchivo());
                bw.newLine();
            }
            return true;
        } catch (IOException ex) {
            System.out.println("Error al guardar el archivo: " + ex.getMessage());
            return false;
        }
    }

    /**
     * Lee el archivo y reconstruye los objetos Estudiante.
     * Si el archivo no existe devuelve una lista vacia. Las lineas mal formadas se omiten.
     * El promedio y el estado NO se guardan: se recalculan a partir de las notas.
     */
    public ArrayList<Estudiante> leer() {
        ArrayList<Estudiante> lista = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            int numeroLinea = 0;
            while ((linea = br.readLine()) != null) {
                numeroLinea++;
                if (linea.trim().isEmpty()) {
                    continue;
                }
                String[] partes = linea.split(";");
                if (partes.length != 5) {
                    System.out.println("Linea " + numeroLinea + " ignorada (formato incorrecto).");
                    continue;
                }
                try {
                    String codigo = partes[0].trim();
                    String nombre = partes[1].trim();
                    int[] notas = new int[3];
                    for (int i = 0; i < 3; i++) {
                        notas[i] = Integer.parseInt(partes[i + 2].trim());   // String -> int
                    }
                    lista.add(new Estudiante(codigo, nombre, notas));
                } catch (NumberFormatException ex) {
                    System.out.println("Linea " + numeroLinea + " ignorada (nota no numerica).");
                }
            }
        } catch (FileNotFoundException ex) {
            System.out.println("No existe " + rutaArchivo + ". Se iniciara con la lista vacia.");
        } catch (IOException ex) {
            System.out.println("Error al leer el archivo: " + ex.getMessage());
        }

        return lista;
    }
}
