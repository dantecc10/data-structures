package homework;
// Actividad 4. Notación postfija con Pilas. Realizar un programa para calcular una expresión en notación postfija utilizando una pila y/o una cola.

import java.util.Stack;

public class Postfija {
    public static void main(String[] args) {
        String expresion = "23 34 + 45 56 + *"; 
        System.out.println("Resultado: " + evaluarPostfija(expresion));
    }

    public static int evaluarPostfija(String expresion) {
        Stack<Integer> pila = new Stack<>();
        String[] tokens = expresion.split(" ");

        for (String token : tokens) {
            if (esNumero(token)) {
                pila.push(Integer.parseInt(token));
            } else {
                int b = pila.pop();
                int a = pila.pop();
                int resultado = aplicarOperacion(a, b, token);
                pila.push(resultado);
            }
        }
        return pila.pop();
    }

    public static boolean esNumero(String token) {
        try {
            Integer.parseInt(token);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static int aplicarOperacion(int a, int b, String operador) {
        switch (operador) {
            case "+":
                return a + b;
            case "-":
                return a - b;
            case "*":
                return a * b;
            case "/":
                return a / b;
            default:
                throw new IllegalArgumentException("Operador desconocido: " + operador);
        }
    }
}
