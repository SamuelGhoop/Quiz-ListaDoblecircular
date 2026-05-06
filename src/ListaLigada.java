public class ListaLigada<T> {
    public Node<T> head;
    public Node<T> tail;
    public int size;

    public Node<T> createListaLigada(T value) {
        head = new Node<>();
        head.data = value;
        tail = head;
        size = 1;
        return head;
    }

    public void insert(T value, int index) {
        Node<T> newNode = new Node<>();
        newNode.data = value;

        if (size == 0) {
            createListaLigada(value);
            return;
        }

        if (index == 0) {
            newNode.next = head;
            head = newNode;
            size++;
            return;
        }

        if (index >= size) {
            newNode.next = null;
            tail.next = newNode;
            tail = newNode;
            size++;
            return;
        }

        Node<T> current = head;
        for (int i = 0; i < index - 1; i++) {
            current = current.next;
        }
        newNode.next = current.next;
        current.next = newNode;
        size++;
    }

    public int size() {
        return size;
    }

    public void print() {
        Node<T> current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }
    public void remove(int index) {
        if (size == 0) return;

        if (index == 0) {
            head = head.next;
            size--;
            return;
        }

        Node<T> current = head;
        for (int i = 0; i < index - 1; i++) {
            current = current.next;
        }

        if (index >= size - 1) {
            tail = current;
            tail.next = null;
            size--;
            return;
        }

        current.next = current.next.next;
        size--;
    }

    public int buscar(T value) {
        Node<T> current = head;
        int index = 0;

        while (current != null) {
            if (current.data.equals(value)) {
                return index;
            }
            current = current.next;
            index++;
        }

        return -1;
    }

    public static void main(String[] args) {
        ListaLigada<String> lista = new ListaLigada<>();
        lista.insert("Coste", 0);
        lista.insert("Pechugona", 1);
        lista.insert("Majo", 2);
        lista.insert("Nalgona",  0);
        lista.insert("Novio Majo", 2);
        lista.print();
        System.out.println("Tamaño: " + lista.size());
        lista.remove(0);
        lista.remove(2);
        lista.print();
        System.out.println("Tamaño: " + lista.size());
        int pos = lista.buscar("Majo");
        if (pos != -1) {
            System.out.println("Encontrado en índice: " + pos);
        } else {
            System.out.println("No encontrado");
        }
    }
}
