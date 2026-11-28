import java.util.*;

class Edge {
    String destino;
    int peso;

    public Edge(String destino, int peso) {
        this.destino = destino;
        this.peso = peso;
    }
}

class Node implements Comparable<Node> {
    String nombre;
    int distancia;

    public Node(String nombre, int distancia) {
        this.nombre = nombre;
        this.distancia = distancia;
    }

    // El algoritmo de Dijkstra necesita comparar nodos por su distancia.
    @Override
    public int compareTo(Node otro) {
        return Integer.compare(this.distancia, otro.distancia);
    }
}

public class DijkstraAlgorithm {

    // Lista de adyacencia: HashMap<Nodo Origen, Lista de Aristas Salientes>
    private Map<String, List<Edge>> grafo;

    public DijkstraAlgorithm() {
        this.grafo = new HashMap<>();
        inicializarGrafo();
    }
    
    // --- Configuración del Grafo ---
    
    private void agregarArista(String origen, String destino, int peso) {
        grafo.putIfAbsent(origen, new ArrayList<>());
        grafo.get(origen).add(new Edge(destino, peso));
    }

    private void inicializarGrafo() {
        // Los nodos se representan con letras A, B, y números intermedios (1 a 5)
        
        // Asignación de nombres a los nodos intermedios para claridad
        // El grafo tiene 7 nodos en total, usaremos A, B y N1, N2, N3, N4, N5
        // Basado en la topología:
        // A -> N1 (abajo), A -> N2 (arriba)
        // N2 -> N3 (arriba), N1 -> N4 (abajo)
        // N3 -> B, N4 -> N5
        
        agregarArista("A", "N1", 4); 
        agregarArista("A", "N2", 2); 
        
        agregarArista("N2", "N3", 4);
        agregarArista("N2", "N4", 1);
        agregarArista("N2", "N5", 2);
        
        agregarArista("N1", "N2", 1); 
        agregarArista("N1", "N4", 4);
        
        agregarArista("N4", "N5", 1);
        
        agregarArista("N5", "B", 2); 
        
        agregarArista("N3", "B", 8); 
    }

    public int resolverCaminoMinimo(String origen, String destino) {
        // 1. Inicialización
        // Almacena la distancia mínima actual desde el origen a cada nodo
        Map<String, Integer> distancias = new HashMap<>();
        // Almacena el nodo anterior en el camino más corto
        Map<String, String> padres = new HashMap<>();
        // Cola de Prioridad para seleccionar el nodo no visitado con la menor distancia
        PriorityQueue<Node> pq = new PriorityQueue<>();

        // Inicializar distancias: infinito para todos, 0 para el origen
        for (String nodo : grafo.keySet()) {
            distancias.put(nodo, Integer.MAX_VALUE);
            padres.put(nodo, null);
        }
        distancias.put(origen, 0);
        pq.add(new Node(origen, 0));

        // 2. Proceso de Dijkstra
        while (!pq.isEmpty()) {
            Node actual = pq.poll();
            String u = actual.nombre;
            int distanciaActual = actual.distancia;

            // Si ya encontramos un camino más corto, ignoramos esta entrada
            if (distanciaActual > distancias.get(u)) {
                continue;
            }

            // Si llegamos al destino, podemos terminar
            if (u.equals(destino)) {
                break;
            }
            
            // Explorar los vecinos
            List<Edge> vecinos = grafo.getOrDefault(u, Collections.emptyList());
            for (Edge arista : vecinos) {
                String v = arista.destino;
                int pesoArista = arista.peso;
                int nuevaDistancia = distanciaActual + pesoArista;

                // Relajación: Si encontramos un camino más corto a 'v' a través de 'u'
                if (nuevaDistancia < distancias.getOrDefault(v, Integer.MAX_VALUE)) {
                    distancias.put(v, nuevaDistancia);
                    padres.put(v, u);
                    pq.add(new Node(v, nuevaDistancia));
                }
            }
        }
        
        // 3. Resultado
        
        int tiempoMinimo = distancias.getOrDefault(destino, -1);
        
        System.out.println("--- Análisis del Camino Mínimo (Dijkstra) ---");
        System.out.println("Tiempo mínimo necesario: " + tiempoMinimo + " minutos.");
        
        if (tiempoMinimo != -1 && tiempoMinimo != Integer.MAX_VALUE) {
             imprimirCamino(padres, origen, destino);
        } else {
             System.out.println("No se encontró camino desde " + origen + " hasta " + destino);
        }

        return tiempoMinimo;
    }

    private void imprimirCamino(Map<String, String> padres, String origen, String destino) {
        LinkedList<String> camino = new LinkedList<>();
        String paso = destino;
        while (paso != null) {
            camino.addFirst(paso);
            paso = padres.get(paso);
        }
        System.out.println("El camino más rápido que debe seguir es:");
        System.out.println(" -> ".repeat(50));
        System.out.println(String.join(" -> ", camino));
        System.out.println(" -> ".repeat(50));
    }

    public static void main(String[] args) {
        DijkstraAlgorithm solver = new DijkstraAlgorithm();
        String origen = "A";
        String destino = "B";
        
        solver.resolverCaminoMinimo(origen, destino);
    }
}