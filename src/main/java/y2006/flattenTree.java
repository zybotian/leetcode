package y2006;

import common.TreeNode;

import java.util.ArrayList;
import java.util.List;

public class flattenTree {

    public void flatten(TreeNode root) {
        if (root == null) {
            return;
        }
        if (root.left == null && root.right == null) {
            return;
        }
        flatten(root.left);
        flatten(root.right);
        TreeNode left = root.left;
        TreeNode right = root.right;

        root.right = left;
        root.left = null;

        TreeNode lastLeft = left;
        while (lastLeft != null && lastLeft.right != null) {
            lastLeft = lastLeft.right;
        }
        lastLeft.right = right;
    }

    public void flatten2(TreeNode root) {
        if (root == null) {
            return;
        }
        if (root.left == null && root.right == null) {
            return;
        }
        List<TreeNode> preorder = new ArrayList<>();
        preorderTraversal(root, preorder);
        for (int i = 0; i < preorder.size(); i++) {
            TreeNode node = preorder.get(i);
            node.left = null;
            node.right = null;
            if (i + 1 < preorder.size()) {
                node.right = preorder.get(i + 1);
            }
        }
    }

    private void preorderTraversal(TreeNode root, List<TreeNode> preorder) {
        if (root == null) {
            return;
        }
        preorder.add(root);
        preorderTraversal(root.left, preorder);
        preorderTraversal(root.right, preorder);
    }

    public static void main(String[] args) {

    }
}
