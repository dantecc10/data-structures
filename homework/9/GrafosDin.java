package homework;

// Actividad 9. Representación de grafos con memoria dinámica.

// Hacer un programa que dado los valores de un grafo lo representen en una estructura con memoria dinámica. 
// Subir los códigos de los programas en texto en leguaje Java y las ejecuciones.

import java.util.*;

public class GrafosDin {
    private static class Nodo {
        int valor;
        List<Nodo> adyacentes;

        Nodo(int valor) {
            this.valor = valor;
            this.adyacentes = new LinkedList<>();
        }
    }

    private Map<Integer, Nodo> nodos;

    public GrafosDin() {
        nodos = new HashMap<>();
    }

    public void agregarVertice(int valor) {
        nodos.putIfAbsent(valor, new Nodo(valor));
    }

    public void agregarArista(int origen, int destino) {
        Nodo nOrigen = nodos.get(origen);
        Nodo nDestino = nodos.get(destino);
        if (nOrigen != null && nDestino != null) {
            nOrigen.adyacentes.add(nDestino);
        }
    }

    public void mostrarGrafo() {
        System.out.println("Grafo (lista de adyacencia):");
        for (Nodo nodo : nodos.values()) {
            System.out.print(nodo.valor + ": ");
            for (Nodo ady : nodo.adyacentes) {
                System.out.print(ady.valor + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        GrafosDin grafo = new GrafosDin();
        // Ejemplo: 4 vértices, aristas: (1,2), (1,3), (2,4), (3,4), (4,1)
        for (int i = 1; i <= 4; i++)
            grafo.agregarVertice(i);
        grafo.agregarArista(1, 2);
        grafo.agregarArista(1, 3);
        grafo.agregarArista(2, 4);
        grafo.agregarArista(3, 4);
        grafo.agregarArista(4, 1);
        grafo.mostrarGrafo();
    }
}
