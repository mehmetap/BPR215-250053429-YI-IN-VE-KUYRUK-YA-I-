public interface SimpleQueue<T> {
    void enqueue(T item);
    T dequeue();    // Kuyruk boşsa NoSuchElementException fırlatır.
    T peek();       // Kuyruk boşsa NoSuchElementException fırlatır.
    boolean isEmpty();
    int size();
}