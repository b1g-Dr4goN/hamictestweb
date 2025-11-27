package w7;

@SuppressWarnings({ "unchecked", "deprecation" })
class SumNumbersTest {
    public int sumNumbers(TreeNode root) {
        return getSum(root, 0);
    }

    private int getSum(TreeNode root, int curr) {
        if (root == null) { return 0; }
        curr = curr * 10 + root.val;
        if (root.left == null && root.right == null) { return curr; }
        return getSum(root.left, curr) + getSum(root.right, curr);
    }
}