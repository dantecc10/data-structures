import java.util.*;

// Clase para representar un nodo adyacente (destino y peso)
class Arista {
    String destino;
    int peso;

    public Arista(String destino, int peso) {
        this.destino = destino;
        this.peso = peso;
    }
}

// Clase para representar la información de distancia en la cola de prioridad
// Implementa Comparable para ordenar por distancia (peso)
class NodoDistancia implements Comparable<NodoDistancia> {
    String nodo;
    int distancia;

    public NodoDistancia(String nodo, int distancia) {
        this.nodo = nodo;
        this.distancia = distancia;
    }

    // Ordena de menor a mayor distancia (el menor va al inicio de la cola)
    @Override
    public int compareTo(NodoDistancia otro) {
        return Integer.compare(this.distancia, otro.distancia);
    }
}