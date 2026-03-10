/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mx.itson.ordenamientoporseleccion;

/**
 *
 * @author ABCDE-SONY
 */


public class Ordenamiento {
    
    public static void selectionSort(int[] arr) {
        
        int contador = 1;
        int n = arr.length;

        for (int i = 0; i < n - 1; i++){
            int indiceMinimo = i;
            for (int j = i + 1; j < n; j++){
                if (arr[j] < arr[indiceMinimo]){
                    indiceMinimo = j;
                }
            }

            int aux = arr[indiceMinimo];
            arr[indiceMinimo] = arr[i];
            arr[i] = aux;
            
            for (int num : arr){
                System.out.print(num + " ");
            }
            System.out.println("paso :"+contador);
            contador = contador +1;
        }
    }
    
    
}
