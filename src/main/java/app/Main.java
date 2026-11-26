/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;
import modelo.Curso;
import modelo.Estudiante;
/**
 *
 * @author Usuario
 */
public class Main {

    public static void main(String[] args) {
        Curso curso = new Curso(4);

        System.out.println("1. " + curso.matricular("E1", "Ana", 4.2));
        System.out.println("2. " + curso.matricular("E2", "Luis", 2.5));
        System.out.println("3. " + curso.matricular("E2", "Otro", 3.0));
        System.out.println("4. " + curso.matricular("E3", "Sara", 6.0));
        System.out.println("5. " + curso.matricular("E3", "Sara", 3.8));
        System.out.println("6. " + curso.matricular("E4", "Juan", 1.9));
        System.out.println("7. " + curso.matricular("E5", "Pedro", 3.0));

        System.out.println("\n8. Listado, promedio y mejor:");
        System.out.print(curso.listar());
        System.out.printf("Promedio: %.2f\n", curso.promedio());
        Estudiante mejor = curso.mejor();
        if (mejor != null) {
            System.out.println("Mejor: " + mejor.getNombre());
        }

        System.out.println("\n9. Busquedas:");
        Estudiante b1 = curso.buscar("e3");
        System.out.println("Buscar e3: " + (b1 != null ? b1.getNombre() : "null"));

        Estudiante b2 = curso.buscar("E9");
        System.out.println("Buscar E9: " + (b2 != null ? b2.getNombre() : "null"));

        System.out.println("\n--- Reto: Aprobados y Retirar ---");
        System.out.print(curso.listarAprobados());
        System.out.println(curso.retirar("E2"));
        System.out.println(curso.retirar("E9"));
        System.out.print(curso.listar());
        System.out.println(curso.matricular("E5", "Pedro", 3.0));
        System.out.print(curso.listar());
    }
}
