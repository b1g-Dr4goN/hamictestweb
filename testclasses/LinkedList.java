package testclasses;

public class LinkedList<T extends Comparable<T>> {
    private ListNode<T> head;
    private int size;

    public LinkedList() {
        this.head = null;
        this.size = 0;
    }

    public int getSize() {
        return this.size;
    }

    public ListNode<T> getHead() {
        return this.head;
    }

    public void setHead(ListNode<T> newHead) {
        this.head = newHead;
    }

    public void append(T data) {
        if (this.head == null) {
            this.head = new ListNode<T>(data, null);
        } else {

            System.out.println(this.toString());
            ListNode<T> curr = this.head;
            while (curr.getNext() != null && data.compareTo(curr.getNext().getData()) > 0) {
                curr = curr.getNext();
            }
            if (curr == this.head && data.compareTo(curr.getData()) < 0) {
                this.head = new ListNode<T>(data, this.head);
            } else {
                curr.setNext(new ListNode<T>(data, curr.getNext()));
            }
        }
        this.size++;
    }

    public void insert(T data, int idx) {
        if (idx == 0) {
            this.head = new ListNode<T>(data, head);
            this.size++;
        } else if (idx <= this.size) {
            ListNode<T> curr = head;
            for (int i = 0; i < idx - 1; i++)
                curr = curr.getNext();
            curr.setNext(new ListNode<T>(data, curr.getNext()));
            this.size++;
        } else {
            throw new IndexOutOfBoundsException(idx);
        }
    }

    public void popback() {
        ListNode<T> curr = head;
        for (int i = 0; i < this.size - 1; i++) {
            curr = curr.getNext();
        }
        curr.setNext(null);
        this.size--;
    }

    public void popfirst() {
        this.head = this.head.getNext();
        this.size--;
    }

    public void delete(int idx) {
        if (idx == 0) {
            this.head = this.head.getNext();
            this.size--;
        } else if (idx < this.size) {
            ListNode<T> curr = head;
            for (int i = 0; i < idx - 1; i++)
                curr = curr.getNext();
            curr.setNext(curr.getNext().getNext());
            this.size--;
        } else {
            throw new IndexOutOfBoundsException(idx);
        }
    }

    @Override
    public String toString() {
        String ans = "[";
        ListNode<T> curr = this.head;
        for (int i = 0; i < this.size - 1; i++) {
            ans += curr.getData();
            ans += ", ";
            curr = curr.getNext();
        }
        ans += curr.getData();
        ans += "]";
        return ans;
    }
}
