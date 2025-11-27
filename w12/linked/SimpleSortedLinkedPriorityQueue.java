package w12.linked;

public class SimpleSortedLinkedPriorityQueue<E extends Comparable<E>> implements SimpleLinkedPriorityQueue<E> {
    private static class Node<E> {
        E data;
        Node<E> next;
        Node(E data) {
            this.data = data;
        }
    }

    private Node<E> head = null;
    private int size = 0;

    @Override
    public void insert(E element) {
        if (head == null) {
            head = new Node<E>(element);
        } else if (head.data.compareTo(element) > 0) {
            Node<E> tmp = head;
            head = new Node<E>(element);
            head.next = tmp;
        } else {
            Node<E> curr = head;
            while (curr.next != null && curr.next.data.compareTo(element) < 0) {
                curr = curr.next;
            }
            Node<E> tmp = new Node<E>(element);
            tmp.next = curr.next;
            curr.next = tmp;
        }
        size++;
    }

    @Override
    public E extractMin() {
        if (isEmpty())
            return null;
        E val = head.data;
        head = head.next;
        return val;
    }

    @Override
    public E peek() {
        if (isEmpty())
            return null;
        return head.data;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public int size() {
        return size;
    }
    
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        Node<E> current = head;
        while (current != null) {
            sb.append(current.data);
            current = current.next;
            if (current != null) sb.append(" -> ");
        }
        sb.append("]");
        return sb.toString();
    }
}