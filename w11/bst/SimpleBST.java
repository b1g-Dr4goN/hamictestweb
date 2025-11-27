package w11.bst;

import java.util.Iterator;
import java.util.Stack;
import java.util.Arrays;

@SuppressWarnings("unchecked")
public class SimpleBST<Key extends Comparable<Key>> implements SimpleBTreeInterface<Key> {
    class Node {
        Key data;
        Node left, right;

        public Node(Key key) {
            this.data = key;
        }
    }

    private Node root = null;
    int n = 0;

    @Override
    public void insert(Key k) {
        if (this.root == null) {
            this.root = new Node(k);
            n++;
            return;
        }
        Node prev = null;
        Node node = this.root;
        while (node != null) {
            prev = node;
            if (k.compareTo(node.data) >= 0) {
                node = node.right;
            } else {
                node = node.left;
            }
        }
        if (k.compareTo(prev.data) >= 0) {
            prev.right = new Node(k);
        } else {
            prev.left = new Node(k);
        }
        n++;
    }

    @Override
    public Key search(Key k) {
        Node node = this.root;
        while (node != null && node.data.compareTo(k) != 0) {
            if (k.compareTo(node.data) < 0) {
                node = node.left;
            } else {
                node = node.right;
            }
        }
        return node == null ? null : node.data;
    }

    @Override
    public int size() {
        return this.n;
    }

    @Override
    public boolean isEmpty() {
        return this.size() == 0;
    }

    @Override
    public Iterator<Key> iterator() {
        return new BSTIterator();
    }

    private class BSTIterator implements Iterator<Key> {
        private Stack<Node> st = new Stack<>();
        private Node curr = root;

        public BSTIterator() {

        }

        @Override
        public boolean hasNext() {
            return !this.st.empty() || this.curr != null;
        }

        @Override
        public Key next() {
            while (curr != null) {
                st.add(curr);
                curr = curr.left;
            }
            Node node = st.pop();
            Key res = node.data;
            curr = node.right;
            return res;
        }
    }

    // duyệt cây theo thứ tự trước (tiền thứ tự)
    public void preTraverse() {
        preOrder(root);
    }

    private void preOrder(Node root) {
        if (root == null)
            return;
        System.out.println(root.data);
        preOrder(root.left);
        preOrder(root.right);
    }

    // duyệt cây theo thứ tự sau (hậu thứ tự)
    public void postTraverse() {
        postOrder(root);
    }

    private void postOrder(Node root) {
        if (root == null)
            return;
        postOrder(root.left);
        postOrder(root.right);
        System.out.println(root.data);
    }

    // duyệt cây theo thứ tự giữa (trung thứ tự)
    public void inTraverse() {
        inOrder(root);
    }

    private void inOrder(Node root) {
        if (root == null)
            return;
        inOrder(root.left);
        System.out.println(root.data);
        inOrder(root.right);
    }

    public static void main(String[] args) {
        SimpleBST<Integer> bst = new SimpleBST<>();

        int[] data = { 5, 6, 7, 1, 2, 3, 8, 6, 9, 0 };
        for (int i = 0; i < data.length; i++)
            bst.insert(data[i]);

        System.out.println("All element in tree:");
        int[] t = new int[data.length];
        int id = 0;
        for (int d : bst) {
            t[id] = d;
            id++;
        }

        Arrays.sort(t);
        for (int d : t) {
            System.out.print(d + " ");
        }

        System.out.println("");
        System.out.println("Size of tree = " + bst.size());

        System.out.println("Search key = 4> " + bst.search(4));
        System.out.println("Search key = 6> " + bst.search(6));

        System.out.println("Pre-order tree traversal");
        bst.preTraverse();
        System.out.println("Post-order tree traversal");
        bst.postTraverse();
        System.out.println("In-order tree traversal");
        bst.inTraverse();

    }

}