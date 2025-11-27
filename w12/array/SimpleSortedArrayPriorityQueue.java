package w12.array;

@SuppressWarnings("unchecked")
public class SimpleSortedArrayPriorityQueue<E extends Comparable<E>> implements SimpleArrayPriorityQueue<E> {
    private final int DEFAULT_CAPACITY = 2;
    private E[] data = (E[]) new Comparable[DEFAULT_CAPACITY];
    private int size = 0;
    
    @Override
    public void insert(E element) {
        if (size == data.length)
            enlarge();
        int i = size - 1;
        while (i >= 0 && element.compareTo(data[i]) > 0) {
            data[i + 1] = data[i];
            i--;
        }
        data[i + 1] = element;
        size++;
    }

    @Override
    public E extractMin() {
        if (isEmpty())
            return null;
        E val = data[size - 1];
        data[--size] = null;
        return val;
    }

    @Override
    public E peek() {
        if (isEmpty())
            return null;
        return data[size - 1];
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public int size() {
        return size;
    }
    
    private void enlarge() {
        int newCapacity = data.length * 2;
        E[] newData = (E[]) new Comparable[newCapacity];
        for (int i = 0; i < size; i++) {
            newData[i] = data[i];
        }
        data = newData;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = size - 1; i >= 0; i--) {
            sb.append(data[i]);
            if (i > 0) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
}