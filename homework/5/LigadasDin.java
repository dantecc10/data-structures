package homework;

// Actividad 5. Listas ligadas (Estructura dinámica).
// Subir los códigos de los programas en texto en leguaje Java y las ejecuciones de lista ligadas con memoria dinámica. 

public class LigadasDin {
    private static class Nodo {
        int valor;
        Nodo siguiente;

        Nodo(int valor) {
            this.valor = valor;
        }
    }

    private Nodo cabeza;
    private int tam;

    public void agregarInicio(int valor) {
        Nodo nuevo = new Nodo(valor);
        nuevo.siguiente = cabeza;
        cabeza = nuevo;
        tam++;
    }

    public void agregarFinal(int valor) {
        Nodo nuevo = new Nodo(valor);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo actual = cabeza;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
        }
        tam++;
    }

    public void agregarEn(int indice, int valor) {
        if (indice < 0 || indice > tam) {
            throw new IndexOutOfBoundsException("Indice fuera de rango: " + indice);
        }
        if (indice == 0) {
            agregarInicio(valor);
            return;
        }
        Nodo actual = cabeza;
        for (int i = 0; i < indice - 1; i++) {
            actual = actual.siguiente;
        }
        Nodo nuevo = new Nodo(valor);
        nuevo.siguiente = actual.siguiente;
        actual.siguiente = nuevo;
        tam++;
    }

    public int eliminarInicio() {
        if (cabeza == null) {
            throw new IllegalStateException("La lista está vacía");
        }
        int valor = cabeza.valor;
        cabeza = cabeza.siguiente;
        tam--;
        return valor;
    }

    public boolean eliminarValor(int valor) {
        if (cabeza == null) {
            return false;
        }
        if (cabeza.valor == valor) {
            cabeza = cabeza.siguiente;
            tam--;
            return true;
        }
        Nodo actual = cabeza;
        while (actual.siguiente != null && actual.siguiente.valor != valor) {
            actual = actual.siguiente;
        }
        if (actual.siguiente == null) {
            return false;
        }
        actual.siguiente = actual.siguiente.siguiente;
        tam--;
        return true;
    }

    public boolean contiene(int valor) {
        Nodo actual = cabeza;
        while (actual != null) {
            if (actual.valor == valor) {
                return true;
            }
            actual = actual.siguiente;
        }
        return false;
    }

    public int tamano() {
        return tam;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        Nodo actual = cabeza;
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

    public static void main(String[] args) {
        LigadasDin lista = new LigadasDin();

        System.out.println("Insertando al inicio 3, 2, 1");
        lista.agregarInicio(3);
        lista.agregarInicio(2);
        lista.agregarInicio(1);
        System.out.println("Lista: " + lista + " | tamaño: " + lista.tamano());

        System.out.println("Insertando al final 4, 5");
        lista.agregarFinal(4);
        lista.agregarFinal(5);
        System.out.println("Lista: " + lista + " | tamaño: " + lista.tamano());

        System.out.println("Insertando 99 en índice 2 (0-based)");
        lista.agregarEn(2, 99);
        System.out.println("Lista: " + lista + " | tamaño: " + lista.tamano());

        System.out.println("Eliminando el inicio: " + lista.eliminarInicio());
        System.out.println("Lista: " + lista + " | tamaño: " + lista.tamano());

        System.out.println("Eliminando el valor 4: " + lista.eliminarValor(4));
        System.out.println("Eliminando un valor inexistente 777: " + lista.eliminarValor(777));
        System.out.println("Lista: " + lista + " | tamaño: " + lista.tamano());

        System.out.println("¿La lista contiene 5? " + lista.contiene(5));
        System.out.println("¿La lista contiene 777? " + lista.contiene(777));
    }
}
