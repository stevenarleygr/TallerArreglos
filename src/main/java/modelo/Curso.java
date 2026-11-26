package modelo;

public class Curso {
    private Estudiante[] estudiantes;
    private int cantidad;

    public Curso(int cupo) {
        this.estudiantes = new Estudiante[cupo];
        this.cantidad = 0;
    }

    public String matricular(String codigo, String nombre, double nota) {
        if (cantidad >= estudiantes.length) {
            return "Error: no hay cupo";
        }
        if (buscar(codigo) != null) {
            return "Error: " + codigo + " ya esta matriculado";
        }
        if (nota < 0 || nota > 5) {
            return "Error: la nota debe estar entre 0 y 5";
        }

        estudiantes[cantidad] = new Estudiante(codigo, nombre, nota);
        cantidad++;
        return "Matriculado (" + cantidad + " de " + estudiantes.length + ")";
    }

    public String listar() {
        String mensaje = "Estudiantes matriculados (" + cantidad + " de " + estudiantes.length + "):\n";
        for (int i = 0; i < cantidad; i++) {
            mensaje += estudiantes[i].toString() + "\n";
        }
        return mensaje;
    }

    public Estudiante buscar(String codigo) {
        for (int i = 0; i < cantidad; i++) {
            if (estudiantes[i].getCodigo().equalsIgnoreCase(codigo)) {
                return estudiantes[i];
            }
        }
        return null;
    }

    public double promedio() {
        if (cantidad == 0) {
            return 0;
        }
        double suma = 0;
        for (int i = 0; i < cantidad; i++) {
            suma += estudiantes[i].getNota();
        }
        return suma / cantidad;
    }

    public Estudiante mejor() {
        if (cantidad == 0) {
            return null;
        }
        Estudiante mayor = estudiantes[0];
        for (int i = 1; i < cantidad; i++) {
            if (estudiantes[i].getNota() > mayor.getNota()) {
                mayor = estudiantes[i];
            }
        }
        return mayor;
    }

    public String listarAprobados() {
        String mensaje = "Estudiantes aprobados:\n";
        int totalAprobados = 0;
        for (int i = 0; i < cantidad; i++) {
            if (estudiantes[i].getNota() >= 3.0) {
                mensaje += estudiantes[i].toString() + "\n";
                totalAprobados++;
            }
        }
        mensaje += "Total aprobados: " + totalAprobados + "\n";
        return mensaje;
    }

    public String retirar(String codigo) {
        int pos = -1;
        for (int i = 0; i < cantidad; i++) {
            if (estudiantes[i].getCodigo().equalsIgnoreCase(codigo)) {
                pos = i;
                break;
            }
        }

        if (pos == -1) {
            return "Eror: " + codigo + " no esta matriculado";
        }

        String nombreRetirado = estudiantes[pos].getNombre();

        for (int i = pos; i < cantidad - 1; i++) {
            estudiantes[i] = estudiantes[i + 1];
        }

        estudiantes[cantidad - 1] = null;
        cantidad--;

        return "Retirado: " + nombreRetirado + " (" + cantidad + " de " + estudiantes.length + ")";
    }
}