package w8.de1;

@SuppressWarnings("unchecked")
public class DictList<T> implements ListInterface<T> {
    class Node<T> {
        T data;
        Node next;
    }

    private Node front;
    private int size;

    @Override
    public void add(T data) {
        if (front == null) {
            front = new Node();
            front.data = data;
        } else {
            Node<T> n = front;
            while (n.next != null)
                n = n.next;
            n.next = new Node();
            n.next.data = data;
        }
        size++;
    }    

    @Override
    public T get(int i) {
        if (i < 0 || i >= size)
            throw new IndexOutOfBoundsException();
        Node<T> n = front;
        for (int j = 1; j < i; j++) {
            n = n.next;
        }
        return n.data;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }
}
