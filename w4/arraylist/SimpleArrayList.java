package w4.arraylist;

import java.util.Iterator;

@SuppressWarnings("unchecked")
public class SimpleArrayList<T> implements ListInterface<T> {
    private T[] array;
    private int n = 0;
    private int defaultSize = 100;

    public SimpleArrayList() {
        this.array = (T[]) new Object[this.defaultSize];
    }

    public SimpleArrayList(int capacity) {
        this.array = (T[]) new Object[capacity];
    }

    @Override
    public void add(T data) {
        this.array[n] = data;
        this.n++;
    }

    @Override
    public T get(int i) {
        if (i >= n || i < 0)
            throw new IndexOutOfBoundsException();
        return this.array[i];
    }

    @Override
    public void set(int i, T data) {
        if (i >= n || i < 0)
            throw new IndexOutOfBoundsException();
        this.array[i] = data;
    }

    @Override
    public void remove(int i) {
        if (i >= n || i < 0)
            throw new IndexOutOfBoundsException();
        for (int j = i; j < n - 1; j++) {
            this.array[j] = this.array[j + 1];
        }
        this.array[n - 1] = null;
        this.n--;
    }

    @Override
    public boolean isContain(T data) {
        for (int i = 0; i < n; i++) {
            if (array[i].equals(data)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public int indexOf(T data) {
        for (int i = 0; i < n; i++) {
            if (array[i].equals(data)) {
                return i;
            }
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

    public Iterator<T> iterator() {
        return new ArrayListIterator();
    }

    class ArrayListIterator implements Iterator<T> {
        private int current;

        public ArrayListIterator() {
            this.current = 0;
        }

        @Override
        public boolean hasNext() {
            return this.current < n;
        }

        @Override
        public T next() {
            if (!hasNext()) {
                throw new IndexOutOfBoundsException();
            }
            T data = array[current];
            this.current++;
            return data;
        }
    }
}