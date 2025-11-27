package w5.eval;

import java.util.Iterator;

public class LinkedListStack<T> implements StackInterface<T> {

	class Node {
		T element;
		Node next;
	}

	Node stack = null;

	@Override
	public void push(T element) {
		// TODO Auto-generated method stub
        Node newNode = new Node(element);
        Node oldTop = this.stack;
        this.stack = newNode;
        this.stack.next = oldTop;
	}

	@Override
	public T pop() {
		// TODO Auto-generated method stub
        if (this.stack == null)
            return null;
        T data = this.stack.data;
        this.stack = this.stack.next;
        return data;
	}

	@Override
	public T peek() {
		// TODO Auto-generated method stub
        if (this.stack == null)
            return null;
        return this.stack.data;
	}

	@Override
	public boolean isEmpty() {
		// TODO Auto-generated method stub
		return this.stack == null;
	}

	@Override
	public Iterator<T> iterator() {
		// TODO Auto-generated method stub
		return new StackIterator();
	}

	class StackIterator implements Iterator<T> {

		private Node currentNode = stack;

		@Override
		public boolean hasNext() {
			// TODO Auto-generated method stub
			return currentNode != null;
		}

		@Override
		public T next() {
			// TODO Auto-generated method stub
			T data = currentNode.element;
			currentNode = currentNode.next;
			return data;
		}
	}

}
