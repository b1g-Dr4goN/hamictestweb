package w8.mid2;
public class LinkedListQueue<T> implements QueueInterface<T> {
    class Node {
        T element;
        Node next;
    }

    private Node head = null;

    @Override
    public void enqueue(T element) {
        if (head == null) {
            head = new Node();
            head.element = element;
        } else {
            Node n = head;
            while (n.next != null)
                n = n.next;
            n.next = new Node();
            n.next.element = element;
        }
    }

    @Override
    public T dequeue() {
        if (head == null)
            return null;
        T elem = head.element;
        head = head.next;
        return elem;
    }

    @Override
    public boolean isEmpty() {
        return head == null;
    }
}
