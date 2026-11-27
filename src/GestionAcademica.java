import java.util.ArrayList;

/**
 * Administra la lista de estudiantes: registro, busqueda, listado,
 * indicadores academicos y ordenamiento por promedio.
 */
public class GestionAcademica {

    private ArrayList<Estudiante> estudiantes;
    private double limiteAprobacion;

    public GestionAcademica(double limiteAprobacion) {
        this.estudiantes = new ArrayList<>();
        this.limiteAprobacion = limiteAprobacion;
    }

    public ArrayList<Estudiante> getEstudiantes() {
        return estudiantes;
    }

    public double getLimiteAprobacion() {
        return limiteAprobacion;
    }

    public void setEstudiantes(ArrayList<Estudiante> estudiantes) {
        this.estudiantes = estudiantes;
    }

    // ------------------------------------------------------------
    // Registro y validacion
    // ------------------------------------------------------------

    /** Devuelve true si ya existe un estudiante con ese codigo. */
    public boolean existeCodigo(String codigo) {
        return buscarPorCodigo(codigo) != null;
    }

    /** Un texto es valido si no esta vacio y no contiene punto y coma. */
    public boolean esTextoValido(String texto) {
        return texto != null && !texto.trim().isEmpty() && !texto.contains(";");
    }

    /** Una nota es valida si esta entre 0 y 20. */
    public boolean esNotaValida(int nota) {
        return nota >= 0 && nota <= 20;
    }

    /** Agrega el estudiante si su codigo no esta repetido. */
    public boolean registrarEstudiante(Estudiante e) {
        if (existeCodigo(e.getCodigo())) {
            return false;
        }
        estudiantes.add(e);
        return true;
    }

    // ------------------------------------------------------------
    // Busqueda y listado
    // ------------------------------------------------------------

    /** Busqueda secuencial por codigo (sin distinguir mayusculas). Devuelve null si no existe. */
    public Estudiante buscarPorCodigo(String codigo) {
        for (Estudiante e : estudiantes) {
            if (e.getCodigo().equalsIgnoreCase(codigo.trim())) {
                return e;
            }
        }
        return null;
    }

    public void listarEstudiantes() {
        if (estudiantes.isEmpty()) {
            System.out.println("No hay estudiantes registrados.");
            return;
        }
        imprimirTabla(estudiantes);
    }

    private void imprimirTabla(ArrayList<Estudiante> lista) {
        System.out.printf("%-8s %-22s %4s %4s %4s %9s %-10s%n",
                "CODIGO", "NOMBRE", "N1", "N2", "N3", "PROMEDIO", "ESTADO");
        System.out.println("-----------------------------------------------------------------------");
        for (Estudiante e : lista) {
            int[] n = e.getNotas();
            System.out.printf("%-8s %-22s %4d %4d %4d %9.2f %-10s%n",
                    e.getCodigo(), e.getNombre(), n[0], n[1], n[2],
                    e.calcularPromedio(), e.obtenerEstado(limiteAprobacion));
        }
    }

    // ------------------------------------------------------------
    // Indicadores academicos
    // ------------------------------------------------------------

    public int contarAprobados() {
        int contador = 0;
        for (Estudiante e : estudiantes) {
            if (e.obtenerEstado(limiteAprobacion).equals("APROBADO")) {
                contador++;
            }
        }
        return contador;
    }

    /** Promedio general del curso. Si la lista esta vacia devuelve 0 (evita dividir entre cero). */
    public double calcularPromedioGeneral() {
        if (estudiantes.isEmpty()) {
            return 0;
        }
        double suma = 0;
        for (Estudiante e : estudiantes) {
            suma += e.calcularPromedio();
        }
        return suma / estudiantes.size();
    }

    public double calcularPorcentajeAprobados() {
        if (estudiantes.isEmpty()) {
            return 0;
        }
        return contarAprobados() * 100.0 / estudiantes.size();
    }

    /** En empate se queda con el primero registrado (se usa > y no >=). */
    public Estudiante obtenerMejorPromedio() {
        if (estudiantes.isEmpty()) {
            return null;
        }
        Estudiante mejor = estudiantes.get(0);
        for (Estudiante e : estudiantes) {
            if (e.calcularPromedio() > mejor.calcularPromedio()) {
                mejor = e;
            }
        }
        return mejor;
    }

    /** En empate se queda con el primero registrado (se usa < y no <=). */
    public Estudiante obtenerPeorPromedio() {
        if (estudiantes.isEmpty()) {
            return null;
        }
        Estudiante peor = estudiantes.get(0);
        for (Estudiante e : estudiantes) {
            if (e.calcularPromedio() < peor.calcularPromedio()) {
                peor = e;
            }
        }
        return peor;
    }

    /**
     * Devuelve una COPIA de la lista ordenada de mayor a menor promedio
     * usando el metodo de la burbuja. La lista original conserva el orden de registro.
     */
    public ArrayList<Estudiante> ordenarPorPromedio() {
        ArrayList<Estudiante> copia = new ArrayList<>(estudiantes);
        for (int i = 0; i < copia.size() - 1; i++) {
            for (int j = 0; j < copia.size() - 1 - i; j++) {
                if (copia.get(j).calcularPromedio() < copia.get(j + 1).calcularPromedio()) {
                    Estudiante temp = copia.get(j);
                    copia.set(j, copia.get(j + 1));
                    copia.set(j + 1, temp);
                }
            }
        }
        return copia;
    }

    public void generarReporte() {
        System.out.println("=====================================");
        System.out.println("        REPORTE ACADEMICO");
        System.out.println("=====================================");

        if (estudiantes.isEmpty()) {
            System.out.println("No hay estudiantes registrados. No se puede generar el reporte.");
            return;
        }

        int total = estudiantes.size();
        int aprobados = contarAprobados();
        int reprobados = total - aprobados;
        double promedioGeneral = calcularPromedioGeneral();

        System.out.println("Limite de aprobacion:   " + (int) limiteAprobacion);
        System.out.println("Total de estudiantes:   " + total);
        System.out.println("Aprobados:              " + aprobados);
        System.out.println("Reprobados:             " + reprobados);
        System.out.printf("Promedio general:       %.2f%n", promedioGeneral);
        System.out.printf("Porcentaje aprobados:   %.2f %%%n", calcularPorcentajeAprobados());

        Estudiante mejor = obtenerMejorPromedio();
        Estudiante peor = obtenerPeorPromedio();
        System.out.printf("Promedio mas alto:      %s - %s (%.2f)%n",
                mejor.getCodigo(), mejor.getNombre(), mejor.calcularPromedio());
        System.out.printf("Promedio mas bajo:      %s - %s (%.2f)%n",
                peor.getCodigo(), peor.getNombre(), peor.calcularPromedio());

        System.out.println();
        System.out.println("Estudiantes con promedio inferior al promedio general:");
        boolean hayInferiores = false;
        for (Estudiante e : estudiantes) {
            if (e.calcularPromedio() < promedioGeneral) {
                System.out.printf("  %s - %s (%.2f)%n", e.getCodigo(), e.getNombre(), e.calcularPromedio());
                hayInferiores = true;
            }
        }
        if (!hayInferiores) {
            System.out.println("  Ninguno.");
        }

        System.out.println();
        System.out.println("Listado ordenado de mayor a menor promedio:");
        imprimirTabla(ordenarPorPromedio());
    }
}
