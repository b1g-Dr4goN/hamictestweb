package w7.b2;

import java.util.ArrayList;
import java.util.List;
class RightSideView {
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        traverse(root, res, 0);
        return res;
    }

    private void traverse(TreeNode root, List<Integer> res, int height) {
        if (root == null) return;
        if (height >= res.size()) {
            res.add(root.val);
        }
        traverse(root.right, res, height + 1);
        traverse(root.left, res, height + 1);
    }

    public static void main(String[] args) {

    }
}