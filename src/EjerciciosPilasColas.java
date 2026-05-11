import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class EjerciciosPilasColas {

    // 8. Deshacer operaciones de texto
    public static String deshacer(String[] operaciones) {
        Stack<String> pila = new Stack<>();
        for (String op : operaciones) {
            if (op.equals("DESHACER")) {
                if (!pila.isEmpty()) pila.pop();
            } else {
                pila.push(op);
            }
        }
        Stack<String> temp = new Stack<>();
        while (!pila.isEmpty()) temp.push(pila.pop());

        StringBuilder sb = new StringBuilder();
        while (!temp.isEmpty()) {
            sb.append(temp.pop());
            if (!temp.isEmpty()) sb.append(" ");
        }
        return sb.toString();
    }

    // 9. Evaluar expresión postfija
    public static int evaluarPostfija(String expresion) {
        Stack<Integer> pila = new Stack<>();
        String[] tokens = expresion.split(" ");
        for (String token : tokens) {
            if (token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")) {
                int b = pila.pop();
                int a = pila.pop();
                switch (token) {
                    case "+": pila.push(a + b); break;
                    case "-": pila.push(a - b); break;
                    case "*": pila.push(a * b); break;
                    case "/": pila.push(a / b); break;
                }
            } else {
                pila.push(Integer.parseInt(token));
            }
        }
        return pila.pop();
    }

    // 10. Rotar una cola k posiciones
    public static Queue<Integer> rotarCola(Queue<Integer> cola, int k) {
        for (int i = 0; i < k; i++) {
            cola.add(cola.poll());
        }
        return cola;
    }

    // 11. Separar pares e impares
    public static Queue<Integer> separarParesImpares(Queue<Integer> cola) {
        Queue<Integer> pares = new LinkedList<>();
        Queue<Integer> impares = new LinkedList<>();
        while (!cola.isEmpty()) {
            int n = cola.poll();
            if (n % 2 == 0) pares.add(n);
            else impares.add(n);
        }
        Queue<Integer> resultado = new LinkedList<>();
        resultado.addAll(pares);
        resultado.addAll(impares);
        return resultado;
    }

    static String colaToString(Queue<Integer> cola) {
        StringBuilder sb = new StringBuilder();
        for (Integer n : cola) {
            if (sb.length() > 0) sb.append(" ");
            sb.append(n);
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Ejercicio 8
        System.out.println("=== 8. Deshacer ===");
        int n8 = Integer.parseInt(sc.nextLine().trim());
        String[] ops = new String[n8];
        for (int i = 0; i < n8; i++) ops[i] = sc.nextLine();
        System.out.println(deshacer(ops));

        // Ejercicio 9
        System.out.println("=== 9. Postfija ===");
        String expr = sc.nextLine();
        System.out.println(evaluarPostfija(expr));

        // Ejercicio 10
        System.out.println("=== 10. Rotar cola ===");
        String[] nk = sc.nextLine().trim().split(" ");
        int n10 = Integer.parseInt(nk[0]);
        int k = Integer.parseInt(nk[1]);
        String[] nums = sc.nextLine().trim().split(" ");
        Queue<Integer> cola10 = new LinkedList<>();
        for (int i = 0; i < n10; i++) cola10.add(Integer.parseInt(nums[i]));
        System.out.println(colaToString(rotarCola(cola10, k)));

        // Ejercicio 11
        System.out.println("=== 11. Pares e impares ===");
        int n11 = Integer.parseInt(sc.nextLine().trim());
        String[] nums11 = sc.nextLine().trim().split(" ");
        Queue<Integer> cola11 = new LinkedList<>();
        for (int i = 0; i < n11; i++) cola11.add(Integer.parseInt(nums11[i]));
        System.out.println(colaToString(separarParesImpares(cola11)));

        sc.close();
    }
}