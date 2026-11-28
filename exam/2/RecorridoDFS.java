import java.util.*;

public class RecorridoDFS {

    // Representación del grafo: HashMap<Departamento, List<Arista>>
    private Map<String, List<Arista>> grafo;
    // Set para rastrear los departamentos visitados
    private Set<String> visitados;
    // Lista para almacenar el orden del recorrido DFS
    private List<String> ordenRecorrido;

    private static class Arista {
        String destino;
        int distancia;

        public Arista(String destino, int distancia) {
            this.destino = destino;
            this.distancia = distancia;
        }
    }

    public RecorridoDFS() {
        this.grafo = new HashMap<>();
        this.visitados = new HashSet<>();
        this.ordenRecorrido = new ArrayList<>();
        inicializarGrafo();
    }

    private void inicializarGrafo() {
        // Método auxiliar para añadir conexiones en ambas direcciones (Grafo no
        // dirigido)
        agregarConexion("Chalatenango", "Santa Ana", 53);
        agregarConexion("Chalatenango", "Cabañas", 67);
        agregarConexion("Chalatenango", "San Salvador", 74);
        agregarConexion("Chalatenango", "Cuscatlán", 76);

        agregarConexion("Santa Ana", "Ahuachapán", 83);
        agregarConexion("Santa Ana", "Sonsonate", 76);
        agregarConexion("Santa Ana", "La Libertad", 45);

        agregarConexion("Cabañas", "Cuscatlán", 56);
        agregarConexion("Cabañas", "San Vicente", 39);
        agregarConexion("Cabañas", "San Miguel", 66);

        agregarConexion("Morazán", "San Miguel", 57);
        agregarConexion("Morazán", "La Unión", 54);

        agregarConexion("Ahuachapán", "Sonsonate", 56);

        agregarConexion("Sonsonate", "La Libertad", 38);

        agregarConexion("La Libertad", "San Salvador", 64);
        agregarConexion("La Libertad", "La Paz", 78);

        agregarConexion("San Salvador", "Cuscatlán", 55);
        agregarConexion("San Salvador", "La Paz", 88);

        agregarConexion("Cuscatlán", "San Vicente", 49);
        agregarConexion("Cuscatlán", "La Paz", 48);

        agregarConexion("San Vicente", "La Paz", 82);
        agregarConexion("San Vicente", "Usulután", 77);

        agregarConexion("La Paz", "Usulután", 62);

        agregarConexion("Usulután", "San Miguel", 82);

        agregarConexion("San Miguel", "La Unión", 57);
    }

    private void agregarConexion(String origen, String destino, int distancia) {
        // Asegura que el vértice origen exista en el mapa
        grafo.putIfAbsent(origen, new ArrayList<>());
        // Asegura que el vértice destino exista en el mapa
        grafo.putIfAbsent(destino, new ArrayList<>());

        // Agrega la arista de Origen a Destino
        grafo.get(origen).add(new Arista(destino, distancia));
        // Agrega la arista de Destino a Origen
        grafo.get(destino).add(new Arista(origen, distancia));
    }

    public List<String> dfs(String verticeInicio) {
        System.out.println("INICIANDO RECORRIDO EN PROFUNDIDAD (DFS)");
        System.out.println("\nComenzando en el departamento: " + verticeInicio + "\n");

        // 1. Iniciar la búsqueda recursiva
        dfsVisitar(verticeInicio);

        // 2. Manejo de componentes no conexas (si el grafo no fuera completamente
        // conectado)
        for (String vertice : grafo.keySet()) {
            if (!visitados.contains(vertice)) {
                System.out.println("\n--- Reiniciando DFS para componente no conexa desde: " + vertice + " ---");
                dfsVisitar(vertice);
            }
        }

        return ordenRecorrido;
    }

    private void dfsVisitar(String verticeActual) {
        // 1. Marcar como visitado y registrar en el orden
        visitados.add(verticeActual);
        ordenRecorrido.add(verticeActual);
        System.out.println("-> Visitado: " + verticeActual);

        // 2. Explorar vecinos
        List<Arista> vecinos = grafo.getOrDefault(verticeActual, Collections.emptyList());

        for (Arista arista : vecinos) {
            String vecino = arista.destino;
            int distancia = arista.distancia;

            if (!visitados.contains(vecino)) {
                // 3. Profundizar (llamada recursiva)
                System.out
                        .println("   (Desde " + verticeActual + " a " + vecino + " - Distancia: " + distancia + " km)");
                dfsVisitar(vecino); // La recursividad simula el uso de una pila
            }
        }
    }

    public static void main(String[] args) {
        RecorridoDFS programa = new RecorridoDFS();

        // Elegir un punto de partida
        String puntoInicio = "Chalatenango";

        List<String> recorridoFinal = programa.dfs(puntoInicio);

        System.out.println("\n" + "=".repeat(50));
        System.out.println("ORDEN FINAL DEL RECORRIDO EN PROFUNDIDAD (DFS):");
        System.out.println(String.join(" -> ", recorridoFinal));
        System.out.println("=".repeat(50));
    }
}