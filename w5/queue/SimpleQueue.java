public interface SimpleQueue<T> {
    void enqueue(T item);
    T dequeue();
    int size();
    boolean isEmpty();
}