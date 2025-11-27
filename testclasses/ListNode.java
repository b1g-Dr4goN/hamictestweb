package testclasses;

public class ListNode<T extends Comparable<T>> implements Comparable<ListNode<T>>{
    private T data;
    private ListNode<T> next;

    public ListNode() {
        this.data = null;
        this.next = null;
    }

    public ListNode(T data, ListNode<T> next) {
        this.data = data;
        this.next = next;
    }    

    public T getData() {
        return this.data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public ListNode<T> getNext() {
        return this.next;
    }

    public void setNext(ListNode<T> next) {
        this.next = next;
    }

    @Override
    public int compareTo(ListNode<T> other) {
        return this.data.compareTo(other.data);
    }
}
