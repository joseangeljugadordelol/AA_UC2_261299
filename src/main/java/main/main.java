/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

import java.util.Scanner;
import static mx.itson.burbuja.Burbuja.selectionburg;
import static mx.itson.insercion.Insercion.insertionInsercion;
import static mx.itson.ordenamientoporseleccion.Ordenamiento.selectionSort;


/**
 *
 * @author ABCDE-SONY
 */
public class main {
    public static void main(String[] args) {
       
      
        System.out.println("ingrese un numero 1.burbuja, 2.ordenamiento, 3.insercion");
            Scanner scanner = new Scanner(System.in);
            int opcion = scanner.nextInt();
            
                
                switch(opcion){
                    case 1:
                        int[] arreglo = {7, 3, 64, 23, 10, 12};
                        selectionburg(arreglo);
                    
                        break;
                    case 2:
                        
                        int[] arr = {7, 3, 64, 23, 10, 12};
                        selectionSort(arr);
                        
                        break;
                    case 3:
                        
                        int[] arre = {7, 3, 64, 23, 10, 12};
                        insertionInsercion(arre);
                        
                       

                        
                        
                        
                        
                        break;
                    default:
                        System.out.println("usted a ingresado un valor no valido");
                        
                    }
        

    
    }
    
}
