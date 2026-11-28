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

public class RutaMinimaAmbulancia {

    // Implementación del Algoritmo de Dijkstra
    public static Map<String, Integer> dijkstra(Map<String, List<Arista>> grafo, String inicio, String fin) {
        // Almacena la distancia más corta encontrada hasta cada nodo
        Map<String, Integer> distancias = new HashMap<>();
        // Almacena el nodo anterior en la ruta más corta
        Map<String, String> anteriores = new HashMap<>();
        // Cola de prioridad para seleccionar el nodo no visitado con la menor distancia
        PriorityQueue<NodoDistancia> pq = new PriorityQueue<>();

        // Inicializar distancias: 0 para el inicio, infinito para los demás
        for (String nodo : grafo.keySet()) {
            distancias.put(nodo, Integer.MAX_VALUE);
            anteriores.put(nodo, null);
        }
        distancias.put(inicio, 0);
        pq.add(new NodoDistancia(inicio, 0));

        while (!pq.isEmpty()) {
            NodoDistancia actual = pq.poll();
            String nodoActual = actual.nodo;
            int distanciaActual = actual.distancia;

            // Si ya encontramos un camino más corto, ignorar este
            if (distanciaActual > distancias.get(nodoActual)) {
                continue;
            }

            // Si llegamos al destino, podemos detenernos
            if (nodoActual.equals(fin)) {
                break;
            }

            // Recorrer los vecinos del nodo actual
            if (grafo.containsKey(nodoActual)) {
                for (Arista arista : grafo.get(nodoActual)) {
                    String vecino = arista.destino;
                    int pesoArista = arista.peso;
                    int nuevaDistancia = distanciaActual + pesoArista;

                    // Relajación: Si encontramos un camino más corto, actualizamos
                    if (nuevaDistancia < distancias.getOrDefault(vecino, Integer.MAX_VALUE)) {
                        distancias.put(vecino, nuevaDistancia);
                        anteriores.put(vecino, nodoActual);
                        pq.add(new NodoDistancia(vecino, nuevaDistancia));
                    }
                }
            }
        }

        // El resultado contendrá la distancia mínima y el camino (a través del mapa de
        // 
        // 'anteriores')
        Map<String, Integer> resultado = new HashMap<>

        
        System.out.println("\n--- Ruta Más Corta ---");
        System.out.println("Tiempo Mínimo: " + distancias.get(fin) + " minutos.");
        System.out.println("Camino: " + reconstruirCamino(anteriores, inicio, fin));

     

    
    // Función para reconstruir la ruta
    private static String reconstruirCamino(Map<String, String> anteriores, String inicio, String fin) {
        LinkedList<String> camino = new LinkedList<>();
        String actual = fin;
        while (actual != null) {
            camino.addFirst(actual);
            actual = anteriores.get(actual);
        }
        return String.join(" -> ", camino);
    }

    public static void main(String[] args) {
        // 1. Definición del Grafo (matriz de adyacencia)
        // Usaremos nombres simplificados: A, V1, V2, V3,

        //
        // el gráfico)
        grafo.put("A", new ArrayList<>());
        grafo.put("V1", new ArrayList<>());
        grafo.put("V2", new ArrayList<>());
        grafo.put("V3", new ArrayList<>());
        grafo.put("V4", new ArrayList<>());
        grafo.put("V5", new ArrayList<>());
        grafo.put("B", new ArrayList<>()); // Nodo final

        // 2. Agregar las aristas y sus pesos (tiempo en minutos)
        grafo.get("A").add(new Arista("V1", 2));
        grafo.get("A").add(new Arista("V2", 4));


        grafo.get("V2").add(new Arista("V3", 1));
        grafo.get("V2").add(new Arista("V4", 4));

        grafo.get("V3").add(new Arista("V4", 2));
        grafo.get("V3").add(new Arista("V5", 2));

        grafo.get("V4").add(new Arista("V5", 1));

        grafo.get("V5").add(new Arista("B", 2));

        // 3. Ejecutar Dijkstra
        String inicio = "A";
        String fin = "B";
        dijkstra(grafo, inicio, fin);
    }
}