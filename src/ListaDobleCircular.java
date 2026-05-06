public class ListaDobleCircular<T>{
    private NodoDoble<T> cabeza;

    private int tamano;

    public ListaDobleCircular(){
        this.tamano = 0;
        this.cabeza =null;
    }

    public void Insertar(T dato){
        NodoDoble<T> nuevo = new NodoDoble<>(dato);
        if (cabeza==null){
            cabeza = nuevo;
            cabeza.next=cabeza;
            cabeza.prev=cabeza;
        }
        else{
            NodoDoble<T> ultimo = cabeza.prev;
            nuevo.next = cabeza;
            nuevo.prev = ultimo;
            ultimo.next=nuevo;
            cabeza.prev=nuevo;
        }

        tamano++;

    }

    public void InsertarCualquiera(T dato, int posicion){
        if (posicion < 0 || posicion > tamano){
            System.out.println("No se puede");
            return;
        }

        if (posicion == tamano){
            Insertar(dato);
            return;
        }

        NodoDoble<T> nuevo = new NodoDoble<>(dato);
        NodoDoble<T> actual = cabeza;
        for (int i = 0; i < posicion; i++){
            actual = actual.next;
        }

        nuevo.prev = actual.prev;
        nuevo.next = actual;
        actual.prev.next = nuevo;
        actual.prev = nuevo;

        if (posicion == 0){
            cabeza = nuevo;
        }

        tamano++;
    }

    public void RecorrerDelante(){
        if (cabeza == null){
            System.out.println("Lista vacia");
            return;
        }
        NodoDoble<T> actual = cabeza;
        do {
            System.out.println(actual.datos);
            actual = actual.next;
        } while (actual != cabeza);
    }

    public void RecorrerAtras(){
        if (cabeza == null){
            System.out.println("Lista vacia");
            return;
        }
        NodoDoble<T> actual = cabeza.prev;
        do {
            System.out.println(actual.datos);
            actual = actual.prev;
        } while (actual != cabeza.prev);
    }
}
