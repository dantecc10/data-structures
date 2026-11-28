package homework;

//Actividad 10. Recorridos de grafos con memoria dinámica.
//Hacer un programa que dado un grafo en memoria dinámica haga recorridos en profundidad y a lo ancho. 
//Subir los códigos de los programas en texto en leguaje Java y las ejecuciones.


import java.util.*;

public class RecorridosDin {
	private static class Nodo {
		int valor;
		List<Nodo> adyacentes;
		Nodo(int valor) {
			this.valor = valor;
			this.adyacentes = new LinkedList<>();
		}
	}

	private Map<Integer, Nodo> nodos;

	public RecorridosDin() {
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

	public void recorridoDFS(int inicio) {
		Set<Integer> visitados = new HashSet<>();
		System.out.print("DFS desde " + inicio + ": ");
		dfs(nodos.get(inicio), visitados);
		System.out.println();
	}

	private void dfs(Nodo nodo, Set<Integer> visitados) {
		if (nodo == null || visitados.contains(nodo.valor)) return;
		System.out.print(nodo.valor + " ");
		visitados.add(nodo.valor);
		for (Nodo ady : nodo.adyacentes) {
			dfs(ady, visitados);
		}
	}

	public void recorridoBFS(int inicio) {
		Set<Integer> visitados = new HashSet<>();
		Queue<Nodo> cola = new LinkedList<>();
		cola.add(nodos.get(inicio));
		System.out.print("BFS desde " + inicio + ": ");
		while (!cola.isEmpty()) {
			Nodo actual = cola.poll();
			if (actual == null || visitados.contains(actual.valor)) continue;
			System.out.print(actual.valor + " ");
			visitados.add(actual.valor);
			for (Nodo ady : actual.adyacentes) {
				if (!visitados.contains(ady.valor)) cola.add(ady);
			}
		}
		System.out.println();
	}

	public static void main(String[] args) {
		RecorridosDin grafo = new RecorridosDin();
		// Ejemplo: 5 vértices, aristas: (1,2), (1,3), (2,4), (3,4), (4,5), (5,1)
		for (int i = 1; i <= 5; i++) grafo.agregarVertice(i);
		grafo.agregarArista(1, 2);
		grafo.agregarArista(1, 3);
		grafo.agregarArista(2, 4);
		grafo.agregarArista(3, 4);
		grafo.agregarArista(4, 5);
		grafo.agregarArista(5, 1);
		grafo.recorridoDFS(1);
		grafo.recorridoBFS(1);
	}
}
