public class Stack<T> {
    private static class Node<T> {
        T data;
        Node<T> next;
        Node(T data) { this.data = data; }
    }

    private Node<T> top;
    private int size = 0;

    // push: añade un elemento en la cima de la pila
    public void push(T item) {
        Node<T> node = new Node<>(item);
        node.next = top;
        top = node;
        size++;
    }

    // pop: quita y devuelve el elemento en la cima (LIFO) y lanza un IllegalStateException si está vacía
    public T pop() {
        if (isEmpty()) throw new IllegalStateException("Stack vacío - no se puede hacer pop");
        T value = top.data;
        top = top.next;
        size--;
        return value;
    }

    // peek: devuelve el elemento en la cima sin quitarlo
    public T peek() {
        if (isEmpty()) throw new IllegalStateException("Stack vacío - no hay elemento tope");
        return top.data;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public int size() {
        return size;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[Top] ");
        Node<T> cur = top;
        while (cur != null) {
            sb.append(cur.data);
            if (cur.next != null) sb.append(" -> ");
            cur = cur.next;
        }
        return sb.toString();
    }
}
