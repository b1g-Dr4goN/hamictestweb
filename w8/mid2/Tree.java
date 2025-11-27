package w8.mid2;

public class Tree<T> {
    class Node {
        T data;
        Node left;
        Node right;
    }

    void travel(Node tree) {
        LinkedListQueue<Node> q = new LinkedListQueue<>();
        q.enqueue(tree);
        while (!q.isEmpty()) {
            Node nd = q.dequeue();
            if (nd.left != null) {
                q.enqueue(nd.left);
            }
            if (nd.right != null) {
                q.enqueue(nd.right);
            }
            System.out.print(nd.data + " ");
        }
    }
}
