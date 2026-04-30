/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package mx.itson.arbol;

/**
 *
 * @author ABCDE-SONY
 */


  

    class Nodo {
       int valor; // El dato que guarda el nodo
       Nodo izq;  // Referencia al hijo izquierdo
       Nodo der;  // Referencia al hijo derecho

       public Nodo(int valor) {
           this.valor = valor;
           this.izq = null;
           this.der = null;
       }
    }


    public class Arbol {

        Nodo raiz;

        public void insertar(int valor){
            raiz = insertarRecursivo(raiz, valor);
        }

        private Nodo insertarRecursivo(Nodo actual, int valor) {
            if (actual == null) {
                return new Nodo(valor); // Caso base: inserta aquí el nodo
            }

            if (valor < actual.valor) {
                actual.izq = insertarRecursivo(actual.izq, valor); // Ir a la izquierda
            } else if (valor > actual.valor) {
                actual.der = insertarRecursivo(actual.der, valor); // Ir a la derecha
            }

            return actual; // Devuelve la raíz del subárbol
       }

        public boolean buscar(int clave){
            return buscarRecursivo(raiz, clave);
        }

        private boolean buscarRecursivo(Nodo actual, int clave) {
            if (actual == null) return false; // No encontrado

            if (clave == actual.valor) return true; // Encontrado

            if (clave < actual.valor) {
                return buscarRecursivo(actual.izq, clave); // Buscar a la izquierda
            } else {
                return buscarRecursivo(actual.der, clave); // Buscar a la derecha
            }
        }

        public void eliminar(int valor){
            raiz = eliminarRecursivo(raiz, valor);
        }

        private Nodo eliminarRecursivo(Nodo actual, int valor) {
            if (actual == null) return null;

            // Buscar el nodo a eliminar
            if (valor < actual.valor) {
                actual.izq = eliminarRecursivo(actual.izq, valor);
            } else if (valor > actual.valor) {
                actual.der = eliminarRecursivo(actual.der, valor);
            } else {
                // Caso 1: Sin hijos
                if (actual.izq == null && actual.der == null) {
                    return null;
                }

                // Caso 2: Un hijo
                if (actual.izq == null) return actual.der;
                if (actual.der == null) return actual.izq;

                // Caso 3: Dos hijos
                actual.valor = encontrarMinimo(actual.der); // Reemplaza valor
                actual.der = eliminarRecursivo(actual.der, actual.valor); // Elimina el sucesor
            }

            return actual;
    }

       // Función auxiliar para encontrar el mínimo de un subárbol
        private int encontrarMinimo(Nodo actual) {
            int min = actual.valor;
           while (actual.izq != null) {
               min = actual.izq.valor;
               actual = actual.izq;
           }
           return min;
        }

        public void imprimirArbol() {
            imprimirArbolJerarquico(raiz, 0);
        }

        private void imprimirArbolJerarquico(Nodo actual, int nivel){
            if (actual == null) return;

            imprimirArbolJerarquico(actual.der, nivel + 1);

            if (nivel != 0){
                for (int i = 0; i < nivel -1; i++) System.out.print("|\t");
                System.out.println("|-----" +  actual.valor);
            } else {
                System.out.println(actual.valor);
            }

            imprimirArbolJerarquico(actual.izq, nivel + 1);

        }
        public void enorden() {
            System.out.print("en orden de menor a mayor: ");
            enordenRecursivo(raiz);
            System.out.println();
        }

        private void enordenRecursivo(Nodo actual) {
            if (actual == null) return;
            enordenRecursivo(actual.izq);
            System.out.print(actual.valor + " ");
            enordenRecursivo(actual.der);
        }

        public static void main(String[] args) {

            Arbol arbolBinario = new Arbol();
            int[] valores =  {50, 30, 70, 20, 40, 60, 80};
            for (int v : valores) {
                arbolBinario.insertar(v);
            }

            System.out.println("Estructura del arbol sin modificar nada: ");
            arbolBinario.imprimirArbol();
            arbolBinario.enorden();
            System.out.println("-----Con datos eliminados------");
            arbolBinario.eliminar(50);
            arbolBinario.imprimirArbol();
            arbolBinario.enorden();
            int[] busquedas = {30, 50, 60};
            for (int b : busquedas) {
                boolean encontrado = arbolBinario.buscar(b);
                System.out.println("Buscar " + b + ": " + (encontrado ? "Encontrado" : "No encontrado"));
            }

        }

    }
    

