/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package app;

/**
 *
 * @author Usuario
 */
public class EjerciciosNota{

    public static void main(String[] args) {
        double[] notas = {3.5, 2.8, 4.2, 5.0, 1.9, 3.0, 2.95};
        
        System.out.println("--- a. Todas las notas. ---");
        for(double aux : notas){
            System.out.println(aux);
        }
        
        System.out.println("\n--- b. Promedio con dos decimales. ---");
        double suma = 0;
        for(int i = 0; i < notas.length; i++){
            suma = suma + notas[i];
        }
        
        double promedio = suma / notas.length;
        System.out.printf("Promedio: %.2f%n ", promedio);
        
        System.out.println("\n--- c. Cuantos aprobaron. ---");
        int aprobados = 0;
        for(int i =0; i < notas.length; i++){
         if(notas[i] >= 3.0){
            aprobados++;            
            }
        }
        System.out.println("Los aprobados son " + aprobados);
        
        System.out.println("\n--- d. Nota menor y posicion. ---");
        double notaMenor = notas[0];
        int posMenor =0;
        for(int i =1; i < notas.length; i++){
            if(notas[i] < notaMenor){
                notaMenor = notas[i];
                posMenor = i;
            }
        }
           System.out.println("la nota menor es: " + notaMenor);
           System.out.println("Y su posicion es: " + posMenor);
           
        int nuevosAprobados = 0;
        System.out.println("\n--- e. Aprobados con 0.2. ---");
        for(int i = 0; i < notas.length; i++){
            if((notas[i]+0.2) <= 5.0){
                notas[i]= notas[i] + 0.2;
            } else {
                 notas[i] = 5.0;
           }
            
           if(notas[i] + 0.2 >= 3.0){
               nuevosAprobados++;
           }
        }
        System.out.println("Aprobados con 0.2: " + nuevosAprobados);
    }
}