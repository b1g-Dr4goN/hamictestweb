package w12.heap;

public class HeapPriorityQueue<E extends Comparable<E>> {
    private static final int DEFAULT_CAPACITY = 10;
    private E[] heap;
    private int size;

    @SuppressWarnings("unchecked")
    public HeapPriorityQueue() {
        heap = (E[]) new Comparable[DEFAULT_CAPACITY];
        size = 0;
    }

    /**
     * Thêm một phần tử mới vào heap.
     *
     * @param element phần tử cần chèn
     * @throws IllegalArgumentException nếu phần tử là null
     */
    public void insert(E element) {
        if (heap.length + 1 == size)
            enlarge();
        heap[++size] = element;
        upHeap(size);
    }

    /**
     * Lấy (nhưng không xóa) phần tử nhỏ nhất trong heap.
     *
     * @return phần tử nhỏ nhất hoặc null nếu heap rỗng
     */
    public E peek() {
        return heap[1];
    }

    /**
     * Lấy và xóa phần tử nhỏ nhất trong heap.
     *
     * @return phần tử nhỏ nhất hoặc null nếu heap rỗng
     */
    public E extractMin() {
        E minVal = heap[1];
        heap[1] = heap[size];
        heap[size--] = minVal;
        downHeap(1);
        heap[size + 1] = null;
        return minVal;
    }

    /**
     * Kiểm tra xem heap có rỗng không.
     *
     * @return true nếu heap rỗng, false nếu có phần tử
     */
    public boolean isEmpty() {
        return size == 0;
    }

    /**
     * Trả về số lượng phần tử hiện có trong heap.
     *
     * @return số phần tử trong heap
     */
    public int size() {
        return size;
    }

    /**
     * Hàm hỗ trợ đưa phần tử lên trên để duy trì tính chất của heap.
     * 
     * @param index vị trí phần tử mới chèn
     */
    private void upHeap(int index) {
        while (index > 1 && heap[index / 2].compareTo(heap[index]) > 0) {
            E tmp = heap[index];
            heap[index] = heap[index / 2];
            heap[index / 2] = tmp;
            index /= 2;
        }
    }

    /**
     * Hàm hỗ trợ đưa phần tử xuống dưới để duy trì tính chất của heap.
     * 
     * @param index vị trí phần tử cần đưa xuống
     */
    private void downHeap(int index) {
        while (2 * index <= size) {
            int i = 2 * index;
            if (i < size && heap[i].compareTo(heap[i + 1]) > 0)
                i++;
            if (heap[index].compareTo(heap[i]) < 0)
                break;
            E tmp = heap[i];
            heap[i] = heap[index];
            heap[index] = tmp;
            index = i;
        }
    }
    
     /**
     * Tăng gấp đôi dung lượng mảng khi hết chỗ.
     */
    @SuppressWarnings("unchecked")
    private void enlarge() {
        int newCapacity = heap.length * 2;
        E[] newHeap = (E[]) new Comparable[newCapacity];
        System.arraycopy(heap, 0, newHeap, 0, size);
        heap = newHeap;
    }

    /**
     * Trả về chuỗi biểu diễn các phần tử trong heap theo thứ tự mảng.
     *
     * @return chuỗi chứa các phần tử của heap
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 1; i <= heap.length; i++) {
            if (i == heap.length) {
                sb.append(heap[0]);
            } else {
                sb.append(heap[i]);
                if (i <= heap.length - 1) sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}