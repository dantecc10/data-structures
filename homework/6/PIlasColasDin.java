package homework;

// Actividad 6. Pilas, colas, colas circulares con memoria dinámica (Listas ligadas).
// Subir los códigos de los programas en texto en leguaje Java y las ejecuciones de Pilas, colas y colas circulares con memoria dinámica.  

public class PilasColasDin {
	private static class Nodo {
		int valor;
		Nodo siguiente;

		Nodo(int valor) {
			this.valor = valor;
		}
	}

	private static class Pila {
		private Nodo tope;
		private int tam;

		void push(int valor) {
			Nodo nuevo = new Nodo(valor);
			nuevo.siguiente = tope;
			tope = nuevo;
			tam++;
		}

		int pop() {
			if (tope == null) {
				throw new IllegalStateException("Pila vacia");
			}
			int valor = tope.valor;
			tope = tope.siguiente;
			tam--;
			return valor;
		}

		int peek() {
			if (tope == null) {
				throw new IllegalStateException("Pila vacia");
			}
			return tope.valor;
		}

		boolean estaVacia() {
			return tope == null;
		}

		int tamano() {
			return tam;
		}

		@Override
		public String toString() {
			StringBuilder sb = new StringBuilder();
			sb.append("[");
			Nodo actual = tope;
			while (actual != null) {
				sb.append(actual.valor);
				actual = actual.siguiente;
				if (actual != null) {
					sb.append(" -> ");
				}
			}
			sb.append("]");
			return sb.toString();
		}
	}

	private static class Cola {
		private Nodo frente;
		private Nodo fin;
		private int tam;

		void encolar(int valor) {
			Nodo nuevo = new Nodo(valor);
			if (frente == null) {
				frente = fin = nuevo;
			} else {
				fin.siguiente = nuevo;
				fin = nuevo;
			}
			tam++;
		}

		int desencolar() {
			if (frente == null) {
				throw new IllegalStateException("Cola vacia");
			}
			int valor = frente.valor;
			frente = frente.siguiente;
			if (frente == null) {
				fin = null;
			}
			tam--;
			return valor;
		}

		int peek() {
			if (frente == null) {
				throw new IllegalStateException("Cola vacia");
			}
			return frente.valor;
		}

		boolean estaVacia() {
			return frente == null;
		}

		int tamano() {
			return tam;
		}

		@Override
		public String toString() {
			StringBuilder sb = new StringBuilder();
			sb.append("[");
			Nodo actual = frente;
			while (actual != null) {
				sb.append(actual.valor);
				actual = actual.siguiente;
				if (actual != null) {
					sb.append(" -> ");
				}
			}
			sb.append("]");
			return sb.toString();
		}
	}

	private static class ColaCircular {
		private Nodo fin;
		private int tam;

		void encolar(int valor) {
			Nodo nuevo = new Nodo(valor);
			if (fin == null) {
				fin = nuevo;
				fin.siguiente = fin;
			} else {
				nuevo.siguiente = fin.siguiente;
				fin.siguiente = nuevo;
				fin = nuevo;
			}
			tam++;
		}

		int desencolar() {
			if (fin == null) {
				throw new IllegalStateException("Cola circular vacia");
			}
			Nodo frente = fin.siguiente;
			int valor = frente.valor;
			if (fin == frente) {
				fin = null;
			} else {
				fin.siguiente = frente.siguiente;
			}
			tam--;
			return valor;
		}

		int peek() {
			if (fin == null) {
				throw new IllegalStateException("Cola circular vacia");
			}
			return fin.siguiente.valor;
		}

		boolean estaVacia() {
			return fin == null;
		}

		int tamano() {
			return tam;
		}

		@Override
		public String toString() {
			if (fin == null) {
				return "[]";
			}
			StringBuilder sb = new StringBuilder();
			sb.append("[");
			Nodo actual = fin.siguiente;
			do {
				sb.append(actual.valor);
				actual = actual.siguiente;
				if (actual != fin.siguiente) {
					sb.append(" -> ");
				}
			} while (actual != fin.siguiente);
			sb.append("]");
			return sb.toString();
		}
	}

	public static void main(String[] args) {
		System.out.println("--- Pila (lista ligada) ---");
		Pila pila = new Pila();
		pila.push(10);
		pila.push(20);
		pila.push(30);
		System.out.println("Pila despues de push: " + pila + " | tam: " + pila.tamano());
		System.out.println("Peek: " + pila.peek());
		System.out.println("Pop: " + pila.pop());
		System.out.println("Pila despues de pop: " + pila + " | tam: " + pila.tamano());

		System.out.println("\n--- Cola (lista ligada) ---");
		Cola cola = new Cola();
		cola.encolar(1);
		cola.encolar(2);
		cola.encolar(3);
		System.out.println("Cola despues de encolar: " + cola + " | tam: " + cola.tamano());
		System.out.println("Peek: " + cola.peek());
		System.out.println("Desencolar: " + cola.desencolar());
		System.out.println("Cola despues de desencolar: " + cola + " | tam: " + cola.tamano());

		System.out.println("\n--- Cola circular (lista ligada) ---\nRecordatorio: el ultimo nodo apunta al primero");
		ColaCircular circular = new ColaCircular();
		circular.encolar(100);
		circular.encolar(200);
		circular.encolar(300);
		System.out.println("Circular despues de encolar: " + circular + " | tam: " + circular.tamano());
		System.out.println("Peek: " + circular.peek());
		System.out.println("Desencolar: " + circular.desencolar());
		System.out.println("Circular despues de desencolar: " + circular + " | tam: " + circular.tamano());
		circular.encolar(400);
		System.out.println("Circular despues de encolar 400: " + circular + " | tam: " + circular.tamano());
	}
}
