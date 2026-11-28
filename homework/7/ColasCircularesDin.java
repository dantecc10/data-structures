// Actividad 7. Colas circulares con memoria dinámica (Listas ligadas).
// Subir los códigos de los programas en texto en leguaje Java y las ejecuciones de Pilas, colas y colas circulares con memoria dinámica.ColasCirculares

package homework;

public class ColasCircularesDin {
    public static void main(String[] args) {
        ColasCircularesDin cola = new ColasCircularesDin();
        System.out.println("Cola circular vacía: " + cola);
        cola.encolar(10);
        cola.encolar(20);
        cola.encolar(30);
        System.out.println("Después de encolar 10, 20, 30: " + cola + " | tamaño: " + cola.tamano());
        System.out.println("Desencolar: " + cola.desencolar());
        System.out.println("Después de desencolar: " + cola + " | tamaño: " + cola.tamano());
        cola.encolar(40);
        System.out.println("Después de encolar 40: " + cola + " | tamaño: " + cola.tamano());
        while (!cola.estaVacia()) {
            System.out.println("Desencolar: " + cola.desencolar() + " | Estado: " + cola);
        }
    }
    private static class Nodo {
        int valor;
        Nodo siguiente;

        Nodo(int valor) {
            this.valor = valor;
        }
    }

    private Nodo frente;
    private Nodo fin;
    private int tam;

    public void encolar(int valor) {
        Nodo nuevo = new Nodo(valor);
        if (frente == null) {
            frente = nuevo;
            fin = nuevo;
            fin.siguiente = frente; // Apunta al frente para hacerla circular
        } else {
            fin.siguiente = nuevo;
            fin = nuevo;
            fin.siguiente = frente; // Mantiene la circularidad
        }
        tam++;
    }
    public int desencolar() {
        if (frente == null) {
            throw new IllegalStateException("Cola circular vacia");
        }
        int valor = frente.valor;
        if (frente == fin) { // Solo un elemento
            frente = null;
            fin = null;
        } else {
            frente = frente.siguiente;
            fin.siguiente = frente; // Mantiene la circularidad
        }
        tam--;
        return valor;
    }
    public boolean estaVacia() {
        return frente == null;
    }
    public int tamano() {
        return tam;
    }
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        if (frente != null) {
            Nodo actual = frente;
            do {
                sb.append(actual.valor);
                actual = actual.siguiente;
                if (actual != frente) {
                    sb.append(", ");
                }
            } while (actual != frente);
        }
        sb.append("]");
        return sb.toString();
    }
}