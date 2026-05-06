public class CircularLinkedList<M> {
    public Node<M> head;
    public Node<M> tail;
    public int size;

    public CircularLinkedList(M value){
        Node<M> w = new Node<>();
        w.data = value;
        w.next = w; // apunta a sí mismo
        head = w;
        tail = w;
        size = 1;
    }

    public void insertar(M value, int index){
        if(index < 0 || index > size){
            throw new IndexOutOfBoundsException("Índice inválido");
        }

        Node<M> w = new Node<>();
        w.data = value;

        if(index == 0){ // insertar al inicio
            w.next = head;
            head = w;
            tail.next = head; // mantener circularidad
        } else if(index == size){ // insertar al final
            tail.next = w;
            w.next = head;
            tail = w;
        } else { // insertar en medio
            Node<M> actual = head;
            for(int i = 0; i < index - 1; i++){
                actual = actual.next;
            }
            w.next = actual.next;
            actual.next = w;
        }
        size++;
    }

    // Remover en posición index
    public void remover(int index){
        if(size == 0){
            throw new RuntimeException("Lista vacía");
        }
        if(index < 0 || index >= size){
            throw new IndexOutOfBoundsException("Índice inválido");
        }

        if(index == 0){ // remover cabeza
            head = head.next;
            tail.next = head;
        } else {
            Node<M> actual = head;
            for(int i = 0; i < index - 1; i++){
                actual = actual.next;
            }
            actual.next = actual.next.next;
            if(index == size - 1){ // si era el último
                tail = actual;
            }
        }
        size--;
    }

    // Buscar por valor
    public int buscar(M value){
        Node<M> actual = head;
        for(int i = 0; i < size; i++){
            if(actual.data.equals(value)){
                return i; // devuelve índice
            }
            actual = actual.next;
        }
        return -1; // no encontrado
    }

    // Mostrar lista
    public void mostrar(){
        Node<M> actual = head;
        for(int i = 0; i < size; i++){
            System.out.print(actual.data + " -> ");
            actual = actual.next;
        }
        System.out.println("(circular)");
    }
}
