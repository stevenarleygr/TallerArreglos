/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;
import java.util.ArrayList;

/**
 *
 * @author Usuario
 */
public class PrediccionLista {
    public static void main(String[] args){
     ArrayList<String> compras = new ArrayList<>();
        System.out.println(compras.size() + " " + compras.isEmpty());   
        // Imprime el tamano de la lista y si la misma esta vacia 
        compras.add("Arroz");
        compras.add("Leche");
        compras.add("Pan");
        System.out.println(compras);                                  
        // imprime lo que agragamos como (Arroz, Leche, Pan)
        System.out.println(compras.get(1));                           
        // impime la compra que esta en la pos 1, o sea Leche
        compras.add(1, "Huevos");
       
        System.out.println(compras);                                  
        // 4
        compras.set(0, "Cafe");
        compras.remove(2);
        System.out.println(compras + " " + compras.size());            
        // 5
        System.out.println(compras.contains("Leche"));           
        // 6
        for (String c : compras) {
        System.out.println("- " + c);                              
        // 7
          }
        System.out.println(compras.get(3));                            
        // 8  
    }
}
