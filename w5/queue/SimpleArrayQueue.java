public class SimpleArrayQueue<T> implements SimpleQueue<T> {
    private Object[] elements;
    private int front;
    private int size;
    private static final int DEFAULT_CAPACITY = 2;

    public SimpleArrayQueue() {
        elements = new Object[DEFAULT_CAPACITY];
        front = 0;
        size = 0;
    }

    /**
     * Thêm một phần tử vào cuối hàng đợi.
     * 
     * @param item phần tử cần thêm
     */
    @Override
    public void enqueue(T item) {
        // TODO
        if (this.size == this.elements.length)
            enlarge();
        this.elements[(this.front + this.size) % this.elements.length] = item;
        this.size++;
    }

    /**
     * Lấy và loại bỏ phần tử ở đầu hàng đợi.
     * 
     * @return phần tử ở đầu hàng đợi, hoặc null nếu hàng đợi rỗng
     */
    @SuppressWarnings("unchecked")
    @Override
    public T dequeue() {
        // TODO
        if (this.size == 0)
            return null;
        T data = (T) this.elements[this.front];
        this.elements[this.front] = null;
        this.front = (this.front + 1) % this.elements.length;
        this.size--;
        return data;
    }

    /**
     * Trả về số lượng phần tử hiện có trong hàng đợi.
     * 
     * @return số lượng phần tử trong hàng đợi
     */
    @Override
    public int size() {
        // TODO
        return this.size;
    }

    /**
     * Kiểm tra xem hàng đợi có rỗng hay không.
     * 
     * @return true nếu hàng đợi rỗng, false nếu không
     */
    @Override
    public boolean isEmpty() {
        // TODO
        return this.size == 0;
    }

    /**
     * Trả về chuỗi mô tả các phần tử trong hàng đợi từ đầu đến cuối.
     * 
     * @return chuỗi thể hiện trạng thái hiện tại của hàng đợi
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            int index = (front + i) % elements.length;
            sb.append(elements[index]);
            if (i < size - 1)
                sb.append(" -> ");
        }
        sb.append("]");
        return sb.toString();
    }

    /**
     * Tăng gấp đôi kích thước mảng khi hàng đợi đầy.
     * Sao chép các phần tử từ front theo thứ tự đúng vào mảng mới
     * Đặt front về 0 để dễ quản lý
     */
    private void enlarge() {
        Object[] newArray = new Object[elements.length * 2];
        for (int i = 0; i < size; i++) {
            newArray[i] = elements[(front + i) % elements.length];
        }
        elements = newArray;
        front = 0;
    }
}