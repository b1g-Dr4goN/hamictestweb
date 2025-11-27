package w7.b5;

@SuppressWarnings({"unchecked", "deprecation"})
class CheckLevel  {
    public boolean isSameLevel(Node root, int val1, int val2) {
        return (getLevel(root, val1, 0) ==  getLevel(root, val2, 0));
    }

    private int getLevel(Node root, int val, int level) {
        if (root == null) {
            return -1;
        }
        if (root.value == val) {
            return level;
        }
        int left = getLevel(root.left, val, level + 1);
        int right = getLevel(root.right, val, level + 1);
        if (left == -1) {
            return right;
        }
        if (right == -1) {
            return left;
        }
        return Math.max(left, right);
    }
}