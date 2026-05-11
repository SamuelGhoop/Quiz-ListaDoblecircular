import java.util.Calendar;
import java.util.Scanner;
import java.util.Stack;

public class Pilas {

//Invertir palabra

    public static Stack<Character> InvertirPalabra(String cadena){
        Stack<Character> respuesta = new Stack<>();
        for (int i=0;i<cadena.length();i++){
            respuesta.push(cadena.charAt(i));
        }
        return respuesta;
    }

    static<E> void Printpila(Stack<E> stack){
        while (!stack.isEmpty()){
            System.out.print(stack.pop());}

    }

    //Validar Parentesis

    public static boolean ValidarParentesis(String cadena){
        Stack<Character> parentesis = new Stack<>();
        Stack<Character> corchetes= new Stack<>();
        Stack<Character> llave = new Stack<>();

        for (int i = 0; i < cadena.length(); i++){
            Character actual =cadena.charAt(i);
            switch (actual){
                case '(':
                    parentesis.push(actual);
                    break;
                case ')':
                    if (parentesis.isEmpty()){
                        return false;
                    }
                    parentesis.pop();
                    break;

                case '{':
                    llave.push(actual);
                    break;

                case '}':
                    if (llave.isEmpty()){
                        return false;}
                    llave.pop();
                    break;

                case '[':
                    corchetes.push(actual);
                    break;

                case ']':
                    if (corchetes.isEmpty()){
                        return false;}
                    corchetes.pop();
                    break;
            }

        }
        if (llave.isEmpty() && corchetes.isEmpty() && parentesis.isEmpty()) return true;
        return false;
    }




    static Scanner sc = new Scanner(System.in);



    public static void main(String[] args) {
        Stack<Integer> lista = new Stack<>();


      Printpila(InvertirPalabra("Popo es popo"));
        System.out.println("");
        System.out.println(ValidarParentesis("}{}}()"));

        System.out.println("9: ");
        int n = 6;
        Stack<String> pila9 = new Stack<>();
        for (int i = 0; i < n; i++) {
            String palabra = sc.nextLine();

            if (palabra.equals("DESHACER") && !pila9.isEmpty()){
                pila9.pop();
                continue;
            }
            pila9.push(palabra);
        }
        Stack<String> temp = new Stack<>();
        while(!pila9.isEmpty()){
            temp.push(pila9.pop());
        }
        Printpila(temp);

        lista.add(1);
        lista.add(2);
        lista.add(3);
    }
}
