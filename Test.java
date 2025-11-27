import testclasses.BinaryTree;
import testclasses.BinaryTreeNode;

@SuppressWarnings("unchecked")
public class Test {
    public static void main(String[] args) {
        BinaryTree bt = new BinaryTree(null);
        bt.root = new BinaryTreeNode<Integer>(0);
        bt.root.left = new BinaryTreeNode<Integer>(1);
        bt.root.left.left = new BinaryTreeNode<Integer>(2);
        bt.root.left.left.left = new BinaryTreeNode<Integer>(3);
        bt.root.left.left.right = new BinaryTreeNode<Integer>(4);
        bt.root.left.right = new BinaryTreeNode<Integer>(5);
        bt.root.left.right.left = new BinaryTreeNode<Integer>(6);
        bt.root.left.right.right = new BinaryTreeNode<Integer>(7);
        bt.root.right = new BinaryTreeNode<Integer>(8);
        bt.inorder(bt.root);
        System.out.println(bt.isEqualLevel(bt.root));
    }
}
