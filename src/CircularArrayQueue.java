import java.util.NoSuchElementException;

public class CircularArrayQueue<T> implements SimpleQueue<T> {
    private Object[] elements;
    private int head;
    private int tail;
    private int size;

    public CircularArrayQueue() {
        elements = new Object[4];
        head = 0;
        tail = 0;
        size = 0;
    }

    @Override
    public void enqueue(T item) {
        if (size == elements.length) {
            resize();
        }

        elements[tail] = item;
        tail = (tail + 1) % elements.length;
        size++;
    }

    @Override
    @SuppressWarnings("unchecked")
    public T dequeue() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty.");
        }

        T item = (T) elements[head];
        elements[head] = null;
        head = (head + 1) % elements.length;
        size--;

        if (size == 0) {
            head = 0;
            tail = 0;
        }

        return item;
    }

    @Override
    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty.");
        }

        return (T) elements[head];
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public int size() {
        return size;
    }

    public int capacity() {
        return elements.length;
    }

    private void resize() {
        Object[] larger = new Object[elements.length * 2];

        for (int i = 0; i < size; i++) {
            larger[i] = elements[(head + i) % elements.length];
        }

        elements = larger;
        head = 0;
        tail = size;
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                result.append(", ");
            }

            result.append(elements[(head + i) % elements.length]);
        }
        result.append("]");
        return result.toString();
    }
}