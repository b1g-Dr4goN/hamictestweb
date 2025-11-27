package w12.linked;

public class SimpleUnsortedLinkedPriorityQueue<E extends Comparable<E>> implements SimpleLinkedPriorityQueue<E> {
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
        } else {
            Node<E> tmp = new Node<E>(element);
            tmp.next = head;
            head = tmp;
        }
        size++;
    }

    @Override
    public E extractMin() {
        if (isEmpty())
            return null;
        E minVal = head.data;
        Node<E> curr = head;
        while (curr.next != null) {
            curr = curr.next;
            if (curr.data.compareTo(minVal) < 0) {
                minVal = curr.data;
            }
        }
        if (head.data == minVal) {
            head = head.next;
        } else {
            curr = head;
            while (curr.next != null && curr.next.data.compareTo(minVal) != 0) {
                curr = curr.next;
            }
            curr.next = curr.next.next;
        }
        size--;
        return minVal;
    }

    @Override
    public E peek() {
        if (isEmpty())
            return null;
        E minVal = head.data;
        Node<E> curr = head;
        while (curr.next != null) {
            curr = curr.next;
            if (curr.data.compareTo(minVal) < 0) {
                minVal = curr.data;
            }
        }
        return minVal;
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