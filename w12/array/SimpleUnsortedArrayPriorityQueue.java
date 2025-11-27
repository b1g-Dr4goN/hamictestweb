package w12.array;

@SuppressWarnings("unchecked")
public class SimpleUnsortedArrayPriorityQueue<E extends Comparable<E>> implements SimpleArrayPriorityQueue<E> {
    private final int DEFAULT_CAPACITY = 2;
    private E[] data = (E[]) new Comparable[DEFAULT_CAPACITY];
    private int size = 0;

    @Override
    public void insert(E element) {
        if (this.size == data.length)
            enlarge();
        data[size++] = element;
    }

    @Override
    public E extractMin() {
        if (isEmpty())
            return null;
        E minValue = data[0];
        int idx = 0;
        for (int i = 0; i < size; i++) {
            if (data[i].compareTo(minValue) < 0) {
                minValue = data[i];
                idx = i;
            }
        }
        E tmp = data[size - 1];
        data[idx] = tmp;
        data[--size] = null;
        return minValue;
    }

    @Override
    public E peek() {
        if (isEmpty())
            return null;
        E minValue = data[0];
        for (int i = 0; i < size; i++) {
            if (data[i].compareTo(minValue) < 0) {
                minValue = data[i];
            }
        }
        return minValue;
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
        for (int i = 0; i < size; i++) {
            sb.append(data[i]);
            if (i < size - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }
}