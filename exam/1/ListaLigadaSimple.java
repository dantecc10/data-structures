import java.util.NoSuchElementException;

public class ListaLigadaSimple {

    Nodo raiz;

    // ... (Tu método obtenerDatoMayor() va aquí)
    public int obtenerDatoMayor() {
        if (raiz == null) {
            throw new NoSuchElementException("La lista está vacía.");
        }
        int mayor = raiz.info;
        Nodo aux = raiz.sig;
        while (aux != null) {
            if (aux.info > mayor) {
                mayor = aux.info;
            }
            aux = aux.sig;
        }
        return mayor;
    }


    // --- MÉTODO MAIN PARA PRUEBAS ---
    // Agrega este bloque de código a tu archivo
    public static void main(String[] args) {
        // 1. Crear una instancia de la lista
        ListaLigadaSimple miLista = new ListaLigadaSimple();

        // 2. Agregarle datos para la prueba
        miLista.insertarAlInicio(5);   // Lista: 2
        miLista.insertarAlInicio(8);   // Lista: 6 -> 2
        miLista.insertarAlInicio(6);   // Lista: 8 -> 6 -> 2
        miLista.insertarAlInicio(2);   // Lista: 5 -> 8 -> 6 -> 2

        System.out.println("Probando con la lista: 5 -> 8 -> 6 -> 2 -> null");

        // 3. Llamar a tu método y mostrar el resultado
        try {
            int elMayor = miLista.obtenerDatoMayor();
            System.out.println("✅ El dato mayor de la lista es: " + elMayor);
        } catch (NoSuchElementException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // --- Prueba con una lista vacía ---
        ListaLigadaSimple listaVacia = new ListaLigadaSimple();
        System.out.println("\nProbando con una lista vacía...");
        try {
            int elMayorVacio = listaVacia.obtenerDatoMayor();
            System.out.println("El dato mayor de la lista vacía es: " + elMayorVacio);
        } catch (NoSuchElementException e) {
            System.out.println("✅ Se manejó correctamente la excepción: " + e.getMessage());
        }
    }


    // --- Métodos auxiliares para que la prueba funcione ---
    // (Puedes usar los que ya tengas definidos)

    public void insertarAlInicio(int x) {
        Nodo nuevo = new Nodo(x);
        nuevo.sig = raiz;
        raiz = nuevo;
    }

    class Nodo {
        int info;
        Nodo sig;
        public Nodo(int x) { this.info = x; this.sig = null; }
    }
}