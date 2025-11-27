package w11.avl;

public class AVL_Tree {
    // A utility function to get the height
    // of the tree
    public int height(Node N) {
        return N == null ? 0 : N.height;
    }

    // A utility function to right rotate
    // subtree rooted with y
    public Node rightRotate(Node y) {
        if (y == null) {
            return y;
        }
        Node yL = y.left;
        Node yLR = yL.right;
        y.left = yLR;
        yL.right = y;
        y.height = 1 + Math.max(height(y.left), height(y.right));
        yL.height = 1 + Math.max(height(yL.left), height(yL.right));
        return yL;
    }

    // A utility function to left rotate
    // subtree rooted with x
    public Node leftRotate(Node x) {
        if (x == null) {
            return x;
        }
        Node xR = x.right;
        Node xRL = xR.left;
        x.right = xRL;
        xR.left = x;
        x.height = 1 + Math.max(height(x.left), height(x.right));
        xR.height = 1 + Math.max(height(xR.left), height(xR.right));
        return xR;
    }

    // Get Balance factor of node N
    public int getBalance(Node N) {
        if (N == null) {
            return 0;
        }
        return (height(N.left) - height(N.right));
    }

    public Node insert(Node node, int key) {
        if (node == null) return new Node(key);
        if (key < node.key)
            node.left = insert(node.left, key);
        else if (key > node.key)
            node.right = insert(node.right, key);
        else
            return node;
        node.height = 1 + Math.max(height(node.left), height(node.right));
        int balance = getBalance(node);
        if (balance > 1) {
            if (key > node.left.key) {
                    node.left = leftRotate(node.left);
            }
            return rightRotate(node);
        }
        if (balance < -1) {
            if (key < node.right.key) {
                node.right = rightRotate(node.right);
            }
            return leftRotate(node);
        }
        return node;
    }

    // Recursive function to delete a node with
    // given key from subtree with given root.
    // It returns root of the modified subtree.
    public Node deleteNode(Node root, int key) {
        if (root == null)
            return root;
        if (key < root.key)
            root.left = deleteNode(root.left, key);
        else if (key > root.key)
            root.right = deleteNode(root.right, key);
        else {
            if ((root.left == null) || (root.right == null)) {
                Node temp = (root.left != null) ? root.left : root.right;
                if (temp == null) {
                    temp = root;
                    root = null;
                } else {
                    root = temp;
                }
            } else {
                Node temp = minValue(root.right);
                root.key = temp.key;
                root.right = deleteNode(root.right, temp.key);
            }
        }
        if (root == null)
            return root;
        root.height = 1 + Math.max(height(root.left), height(root.right));
        int balance = getBalance(root);

        if (balance > 1 && getBalance(root.left) >= 0)
            return rightRotate(root);

        if (balance > 1 && getBalance(root.left) < 0) {
            root.left = leftRotate(root.left);
            return rightRotate(root);
        }

        if (balance < -1 && getBalance(root.right) <= 0)
            return leftRotate(root);

        if (balance < -1 && getBalance(root.right) > 0) {
            root.right = rightRotate(root.right);
            return leftRotate(root);
        }
        
        return root;
    }

    private Node minValue(Node root) {
        Node node = root;
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }

    // A utility function to print preorder
    // traversal of the tree.
    public void preOrder(Node root) {
        if (root != null) {
            System.out.print(root.key + " ");
            preOrder(root.left);
            preOrder(root.right);
        }
    }
}
