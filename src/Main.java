import java.util.ArrayList;
import java.util.Scanner;

/**
 * Sistema AulaLogic - menu principal.
 * Coordina GestionAcademica (logica) y GestorArchivos (persistencia).
 */
public class Main {

    public static final String RUTA_ARCHIVO = "datos/estudiantes.txt";

    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        // La variante se elige al iniciar: A=11, B=12, C=13, D=14, E=15, F=16, G=17, H=18
        char variante = leerVariante();
        double limite = obtenerLimite(variante);
        GestionAcademica gestion = new GestionAcademica(limite);
        GestorArchivos archivos = new GestorArchivos(RUTA_ARCHIVO);

        // Recuperacion automatica al iniciar
        ArrayList<Estudiante> cargados = archivos.leer();
        for (Estudiante e : cargados) {
            if (!gestion.registrarEstudiante(e)) {
                System.out.println("Codigo duplicado en archivo, se omite: " + e.getCodigo());
            }
        }
        System.out.println("Registros cargados: " + gestion.getEstudiantes().size()
                + "  |  Variante " + variante + " (aprueba con " + (int) limite + ")");

        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero();
            switch (opcion) {
                case 1:
                    registrar(gestion);
                    break;
                case 2:
                    gestion.listarEstudiantes();
                    break;
                case 3:
                    buscar(gestion);
                    break;
                case 4:
                    gestion.generarReporte();
                    break;
                case 5:
                    if (archivos.guardar(gestion.getEstudiantes())) {
                        System.out.println("Registros guardados en " + RUTA_ARCHIVO);
                    }
                    break;
                case 6:
                    if (archivos.guardar(gestion.getEstudiantes())) {
                        System.out.println("Registros guardados en " + RUTA_ARCHIVO);
                    }
                    System.out.println("Hasta pronto.");
                    break;
                default:
                    System.out.println("Opcion incorrecta. Ingrese un numero del 1 al 6.");
            }
            System.out.println();
        } while (opcion != 6);
    }

    /** Pide la variante asignada por el docente (A-H) hasta que sea valida. */
    private static char leerVariante() {
        System.out.println("Variantes: A=11  B=12  C=13  D=14  E=15  F=16  G=17  H=18");
        while (true) {
            System.out.print("Ingrese la variante asignada (A-H): ");
            if (!sc.hasNextLine()) {
                return 'C';
            }
            String texto = sc.nextLine().trim().toUpperCase();
            if (texto.length() == 1 && obtenerLimite(texto.charAt(0)) > 0) {
                return texto.charAt(0);
            }
            System.out.println("Variante no valida. Debe ser una letra de la A a la H.");
        }
    }

    /** Devuelve el promedio minimo de aprobacion de cada variante, o -1 si no existe. */
    public static double obtenerLimite(char variante) {
        switch (variante) {
            case 'A': return 11;
            case 'B': return 12;
            case 'C': return 13;
            case 'D': return 14;
            case 'E': return 15;
            case 'F': return 16;
            case 'G': return 17;
            case 'H': return 18;
            default:  return -1;
        }
    }

    private static void mostrarMenu() {
        System.out.println("=====================================");
        System.out.println("        SISTEMA AULALOGIC");
        System.out.println("=====================================");
        System.out.println("1. Registrar estudiante");
        System.out.println("2. Listar estudiantes");
        System.out.println("3. Buscar estudiante");
        System.out.println("4. Generar reporte academico");
        System.out.println("5. Guardar registros");
        System.out.println("6. Salir");
        System.out.println("=====================================");
        System.out.print("Seleccione una opcion: ");
    }

    /** Lee un entero sin que el programa se caiga si el usuario escribe letras. */
    private static int leerEntero() {
        while (true) {
            if (!sc.hasNextLine()) {
                return 6;                 // fin de la entrada: salir guardando
            }
            String texto = sc.nextLine().trim();
            try {
                return Integer.parseInt(texto);
            } catch (NumberFormatException ex) {
                System.out.print("Valor no valido, ingrese un numero entero: ");
            }
        }
    }

    private static String leerTexto(String mensaje, GestionAcademica gestion) {
        String texto;
        do {
            System.out.print(mensaje);
            if (!sc.hasNextLine()) {
                return "";
            }
            texto = sc.nextLine().trim();
            if (!gestion.esTextoValido(texto)) {
                System.out.println("No puede estar vacio ni contener punto y coma (;).");
            }
        } while (!gestion.esTextoValido(texto));
        return texto;
    }

    private static void registrar(GestionAcademica gestion) {
        String codigo = leerTexto("Codigo del estudiante: ", gestion).toUpperCase();
        if (codigo.isEmpty()) {
            return;
        }
        if (gestion.existeCodigo(codigo)) {
            System.out.println("Error: ya existe un estudiante con el codigo " + codigo + ".");
            return;
        }
        String nombre = leerTexto("Nombre completo: ", gestion);

        int[] notas = new int[3];
        for (int i = 0; i < notas.length; i++) {
            int nota;
            do {
                System.out.print("Calificacion " + (i + 1) + " (0-20): ");
                nota = leerEntero();
                if (!gestion.esNotaValida(nota)) {
                    System.out.println("Calificacion fuera de rango. Debe estar entre 0 y 20.");
                }
            } while (!gestion.esNotaValida(nota));
            notas[i] = nota;
        }

        Estudiante nuevo = new Estudiante(codigo, nombre, notas);
        if (gestion.registrarEstudiante(nuevo)) {
            System.out.println("Estudiante registrado correctamente.");
            System.out.printf("Promedio: %.2f  |  Estado: %s%n",
                    nuevo.calcularPromedio(), nuevo.obtenerEstado(gestion.getLimiteAprobacion()));
        }
    }

    private static void buscar(GestionAcademica gestion) {
        System.out.print("Ingrese el codigo a buscar: ");
        String codigo = sc.hasNextLine() ? sc.nextLine().trim() : "";
        Estudiante e = gestion.buscarPorCodigo(codigo);
        if (e == null) {
            System.out.println("No existe un estudiante con el codigo " + codigo + ".");
        } else {
            System.out.println(e.mostrarDetalle(gestion.getLimiteAprobacion()));
        }
    }
}
