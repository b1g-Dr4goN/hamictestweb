package testclasses;

public class BinaryTree<T> {
    public BinaryTreeNode<T> root;

    public BinaryTree(BinaryTreeNode<T> root) {
        this.root = root;
    }

    public int height(BinaryTreeNode<T> root) {
        if (root == null)
            return 0;
        return Math.max(height(root.left), height(root.right)) + 1;
    }

    public int size(BinaryTreeNode<T> root) {
        if (root == null)
            return 0;
        else if (root.left == null && root.right == null)
            return 1;
        return size(root.left) + size(root.right);
    }

    public boolean isComplete(BinaryTreeNode<T> root) {
        if (root == null || (root.left == null && root.right == null))
            return true;
        else if (root.left == null || root.right == null)
            return false;
        return isComplete(root.left) && isComplete(root.right);
    }

    private int level = 0;

    private boolean checkLevel(BinaryTreeNode<T> root, int clevel) {
        if (root == null)
            return true;
        else if (root.left == null && root.right == null) {
            if (level == 0) {
                level = clevel;
                return true;
            }
            return level == clevel;
        }
        return checkLevel(root.left, clevel + 1) && checkLevel(root.right, clevel + 1);
    }

    public boolean isLeavesEqualLevel(BinaryTreeNode<T> root) {
        return checkLevel(root, 0);
    }

    public void inorder(BinaryTreeNode<T> root) {
        if (root == null)
            return;
        inorder(root.left);
        System.out.println(root.data);
        inorder(root.right);
    }

    public void preorder(BinaryTreeNode<T> root) {
        if (root == null)
            return;
        System.out.println(root.data);
        preorder(root.left);
        preorder(root.right);
    }

    public void postorder(BinaryTreeNode<T> root) {
        if (root == null)
            return;
        postorder(root.left);
        postorder(root.right);
        System.out.println(root.data);
    }
}
