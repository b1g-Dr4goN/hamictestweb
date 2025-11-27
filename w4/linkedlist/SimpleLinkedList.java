package w4.linkedlist;

import java.util.Iterator;

public class SimpleLinkedList<T> implements ListInterface<T> {
    class Node {
        T data;
        Node next;
    }

    private Node top = null;
    private Node bot = null;
    private int n = 0;

    @Override
    public void add(T data) {
        if (top == null) {
            this.top = new Node();
            this.top.data = data;
            this.top.next = null;
            this.bot = this.top;
        } else {
            this.bot.next = new Node();
            this.bot = this.bot.next;
            this.bot.data = data;
            this.bot.next = null;
        }
        this.n++;
    }

    @Override
    public T get(int i) {
        if (i >= n || i < 0)
            throw new IndexOutOfBoundsException();
        Node now = this.top;
        for (int j = 0; j < i; j++) {
            now = now.next;
        }
        return now.data;
    }

    @Override
    public void set(int i, T data) {
        if (i >= n || i < 0)
            throw new IndexOutOfBoundsException();
        Node now = this.top;
        for (int j = 0; j < i; j++) {
            now = now.next;
        }
        now.data = data;
    }

    @Override
    public void remove(int i) {
        if (i >= n || i < 0)
            throw new IndexOutOfBoundsException();
        Node now = this.top;
        for (int j = 0; j < i - 1; j++) {
            now = now.next;
        }
        now.next = now.next.next;
        this.n--;
    }

    @Override
    public boolean isContain(T data) {
        Node now = this.top;
        for (int j = 0; j < n; j++) {
            if (now.data.equals(data)) {
                return true;
            }
            now = now.next;
        }
        return false;
    }

    @Override
    public int indexOf(T data) {
        Node now = this.top;
        for (int j = 0; j < n; j++) {
            if (now.data.equals(data)) {
                return j;
            }
            now = now.next;
        }
        return -1;
    }

    @Override
    public int size() {
        return this.n;
    }

    @Override
    public boolean isEmpty() {
        return this.n == 0;
    }

    @Override
    public Iterator<T> iterator() {
        return new LinkedListIterator();
    }

    class LinkedListIterator implements Iterator<T> {
        private Node current;

        public LinkedListIterator() {
            this.current = top;
        }

        @Override
        public boolean hasNext() {
            return this.current != null;
        }

        @Override
        public T next() {
            if (!hasNext()) {
                throw new IndexOutOfBoundsException();
            }
            T data = current.data;
            this.current = current.next;
            return data;
        }
    }
}
