

public class ListaDoblementeLigada<T> {

    private NodoDoble<T> cabeza;
    private NodoDoble<T> cola;

    private int tamano;

    public ListaDoblementeLigada() {
        this.cabeza = null;
        this.cola = null;
        this.tamano = 0;
    }

    public void Insertar(T dato){
        NodoDoble<T> nuevo = new NodoDoble<>(dato);
        if(cabeza==null){
            cabeza=cola=nuevo;
        }
        else {
            nuevo.next = cabeza;
            cabeza.prev = nuevo;
            cabeza = nuevo;
        }
        tamano++;
    }

    public void InsertarFin(T dato){

        NodoDoble<T> nuevo = new NodoDoble<>(dato);

        if (cabeza == null){
            cabeza=cola=nuevo;
        }
        else {
            cola.next = nuevo;
            nuevo.prev = cola;
            cola=nuevo;
        }

        tamano ++;

    }

    public void InsertarCualquiera(T dato, int posicion){
        NodoDoble<T> nuevo = new NodoDoble<>(dato);
        if (posicion<0||posicion>tamano){
            System.out.println("No se puede");
            return;
        }
        if (posicion == 0){
            Insertar(dato);
            return;
        }

        if (posicion==tamano){
            InsertarFin(dato);
            return;
        }

        NodoDoble<T> actual = cabeza;
        for (int i =0; i<posicion;i++){
            actual=actual.next;
        }

        nuevo.prev=actual.prev;
        nuevo.next=actual;
        actual.prev.next=nuevo;
        actual.prev=nuevo;
        tamano++;

    }

    public void Clear(){
        cabeza=null;
        cola=null;
        tamano=0;
    }

    public void RecorrerDelante(){
        NodoDoble<T> actual = cabeza;
        while(actual!=null){
            System.out.println(actual.datos);
            actual=actual.next;
        }
        System.out.println("null");
    }

    public void RecorrerAtras(){
        NodoDoble<T> actual = cola;
        while(actual.prev!=null){
            System.out.println(actual.datos);
            actual=actual.prev;
        }
        System.out.println("null");
    }

    public void EliminarPorDato(T dato){
        if (cabeza == null){
            System.out.println("Lista vacia");
            return;
        }

        NodoDoble<T> actual = cabeza;
        while (actual != null){
            if (actual.datos.equals(dato)){
                if (actual == cabeza && actual == cola){
                    cabeza = cola = null;
                }
                else if (actual == cabeza){
                    cabeza = actual.next;
                    cabeza.prev = null;
                }
                else if (actual == cola){
                    cola = actual.prev;
                    cola.next = null;
                }
                else {
                    actual.prev.next = actual.next;
                    actual.next.prev = actual.prev;
                }
                tamano--;
                return;
            }
            actual = actual.next;
        }
        System.out.println("No se encontro el dato: " + dato);
    }

    public void EliminarPorPosicion(int posicion){
        if (posicion < 0 || posicion >= tamano){
            System.out.println("Posicion invalida");
            return;
        }

        if (tamano == 1){
            cabeza = cola = null;
            tamano--;
            return;
        }

        if (posicion == 0){
            cabeza = cabeza.next;
            cabeza.prev = null;
            tamano--;
            return;
        }

        if (posicion == tamano - 1){
            cola = cola.prev;
            cola.next = null;
            tamano--;
            return;
        }

        NodoDoble<T> actual = cabeza;
        for (int i = 0; i < posicion; i++){
            actual = actual.next;
        }
        actual.prev.next = actual.next;
        actual.next.prev = actual.prev;
        tamano--;
    }

    public void getNodo(T dato){
        NodoDoble<T> actual = cabeza;
        int posicion = 0;
        while (actual != null){
            if (actual.datos.equals(dato)){
                System.out.println("Encontrado en la posicion " + posicion + ": " + actual.datos);
                return;
            }
            actual = actual.next;
            posicion++;
        }
        System.out.println("No se encontro el dato: " + dato);
    }


}
