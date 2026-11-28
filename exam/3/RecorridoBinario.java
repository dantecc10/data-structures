package exam;
import java.util.Stack;
public class RecorridoBinario {
    static class Nodo {
        int valor;
        Nodo izquierdo, derecho;

        Nodo(int valor) {
            this.valor = valor;
            izquierdo = derecho = null;
        }
    }

    Nodo raiz;

    void preOrden(Nodo nodo) {
        if (nodo == null) return;
        System.out.print(nodo.valor + " ");
        preOrden(nodo.izquierdo);
        preOrden(nodo.derecho);
    }

    void inOrden(Nodo nodo) {
        if (nodo == null) return;
        inOrden(nodo.izquierdo);
        System.out.print(nodo.valor + " ");
        inOrden(nodo.derecho);
    }

    void postOrden(Nodo nodo) {
        if (nodo == null) return;
        postOrden(nodo.izquierdo);
        postOrden(nodo.derecho);
        System.out.print(nodo.valor + " ");
    }

    public static void main(String[] args) {
        RecorridoBinario arbol = new RecorridoBinario();
        arbol.raiz = new Nodo(50);
        arbol.raiz.izquierdo = new Nodo(30);
        arbol.raiz.derecho = new Nodo(70);
        arbol.raiz.izquierdo.izquierdo = new Nodo(20);
        arbol.raiz.izquierdo.derecho = new Nodo(40);
        arbol.raiz.derecho.izquierdo = new Nodo(60);
        arbol.raiz.derecho.derecho = new Nodo(80);

        System.out.print("Recorrido Pre-orden: ");
        arbol.preOrden(arbol.raiz);
        System.out.println();

        System.out.print("Recorrido In-orden: ");
        arbol.inOrden(arbol.raiz);
        System.out.println();

        System.out.print("Recorrido Post-orden: ");
        arbol.postOrden(arbol.raiz);
        System.out.println();
    }
}