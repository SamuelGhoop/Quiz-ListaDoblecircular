import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(5);
        list.add(1);
        var l =10;
        list.add(l);
        System.out.println(list.size());
        //add para agregar
        //size para tamaño
        //contains para ver si existe


        System.out.println(list.contains(1));
        System.out.println(list.isEmpty());
        //get para obtener el elemento en una posicion
        System.out.println(list.get(1));
        //get es O(n)
        //indexof devuelve el indice
        System.out.println(list.indexOf(10));

        int[] array = {1,2,3,4,5,5,4,1};
        int[] medio = new int[array.length - 2];

        for (int i=0; i< medio.length;i++){
            medio[i] = array[i+1];
        }
        System.out.print("Original: ");
        for (int val : array) System.out.print(val + " ");

        System.out.print("Medio: ");
        for (int val : medio) System.out.print(val + " ");

        Arrays.sort(array);

        int[] quitardupes = new int[array.length];
        int cont = 0;
        for (int i = 0; i< array.length; i++){
            if (i==0||array[i] != array[i-1]){
                quitardupes[cont]= array[i];
                cont++;
            }

        }

        int[] resultado = Arrays.copyOf(quitardupes, cont);

        System.out.println("\nQuitar Duplicados");

        for (int val : resultado) System.out.println(val + " ");
        }
}