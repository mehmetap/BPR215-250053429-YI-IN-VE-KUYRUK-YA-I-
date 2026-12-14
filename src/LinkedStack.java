public class LinkedStack<T> {
    private Node<T> top;
    private int size;

    public void push(T item) {
        top = new Node<>(item, top);
        size++;
    }

    public T pop() {
        if (isEmpty()) {
            throw new java.util.NoSuchElementException("Stack is empty.");
        }

        T item = top.item;
        top = top.next;
        size--;
        return item;
    }

    public T peek() {
        if (isEmpty()) {
            throw new java.util.NoSuchElementException("Stack is empty.");
        }
        return top.item;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public void clear() {
        top = null;
        size = 0;
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder("[");
        Node<T> current = top;
        boolean first = true;

        while (current != null) {
            if (!first) {
                result.append(", ");
            }
            result.append(current.item);
            first = false;
            current = current.next;
        }

        result.append("]");
        return result.toString();
    }

    private static class Node<T> {
        private final T item;
        private Node<T> next;

        private Node(T item, Node<T> next) {
            this.item = item;
            this.next = next;
        }
    }
}
