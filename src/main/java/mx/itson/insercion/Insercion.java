/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mx.itson.insercion;

/**
 *
 * @author ABCDE-SONY
 */
public class Insercion {

   public static void insertionInsercion(int[] arre){
       int contador = 0; 
       int n = arre.length;
        
        for (int i = 1; i < n; i++){
            int key = arre[i];
            int j = i - 1;
            
            while (j >= 0 && arre[j] > key){
                arre[j + 1] = arre[j];
                j = j - 1;
            }
            arre[j + 1] = key;
            for (int num : arre){
                    System.out.print(num + " ");
                }
                System.out.println("paso :"+contador);
                contador = contador +1;
            
           
        }
        System.out.println("\nArreglo ordenado:");
        for (int i = 0; i < arre.length; i++) {
            System.out.print(arre[i] + " ");
        }
    }
    
}
