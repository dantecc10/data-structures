package homework;

// Actividad 8. Representación de grafos.

// Hacer un programa que dado los valores de un grafo lo representen con una matriz de adyacencia y de incidencia. 
// Subir los códigos de los programas en texto en leguaje Java y las ejecuciones.

public class Grafo {
    private int[][] matrizAdyacencia;
    private int[][] matrizIncidencia;
    private int numVertices;
    private int numAristas;

    // Ejemplo: grafo dirigido con 4 vértices y 5 aristas
    // Aristas: (0,1), (0,2), (1,2), (2,3), (3,0)
    public Grafo() {
        numVertices = 4;
        int[][] aristas = {
                { 0, 1 },
                { 0, 2 },
                { 1, 2 },
                { 2, 3 },
                { 3, 0 }
        };
        numAristas = aristas.length;
        matrizAdyacencia = new int[numVertices][numVertices];
        matrizIncidencia = new int[numVertices][numAristas];
        construirMatrices(aristas);
    }

    private void construirMatrices(int[][] aristas) {
        for (int i = 0; i < aristas.length; i++) {
            int origen = aristas[i][0];
            int destino = aristas[i][1];
            matrizAdyacencia[origen][destino] = 1;
            // Para grafo dirigido: -1 en origen, +1 en destino
            matrizIncidencia[origen][i] = -1;
            matrizIncidencia[destino][i] = 1;
        }
    }

    public void mostrarMatrizAdyacencia() {
        System.out.println("Matriz de Adyacencia:");
        for (int i = 0; i < numVertices; i++) {
            for (int j = 0; j < numVertices; j++) {
                System.out.print(matrizAdyacencia[i][j] + " ");
            }
            System.out.println();
        }
    }

    public void mostrarMatrizIncidencia() {
        System.out.println("Matriz de Incidencia:");
        for (int i = 0; i < numVertices; i++) {
            for (int j = 0; j < numAristas; j++) {
                System.out.print(matrizIncidencia[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Grafo grafo = new Grafo();
        grafo.mostrarMatrizAdyacencia();
        grafo.mostrarMatrizIncidencia();
    }
}
