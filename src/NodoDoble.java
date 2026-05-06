public class NodoDoble<T>{
    public T datos;
    public NodoDoble<T> prev;
    public NodoDoble<T> next;

    public NodoDoble(T dato) {
        this.datos = dato;
        this.prev = null;
        this.next = null;
    }
}
