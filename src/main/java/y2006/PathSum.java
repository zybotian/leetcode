package y2006;

import common.TreeNode;

public class PathSum {
    public int pathSum(TreeNode root, int targetSum) {
        if (root == null) {
            return 0;
        }
        return pathSum(root.left, targetSum) + pathSum(root.right, targetSum) + countFrom(root, targetSum);
    }

    private int countFrom(TreeNode root, long targetSum) {
        if (root == null) {
            return 0;
        }
        int result = 0;
        if (root.val == targetSum) {
            result++;
        }
        result += countFrom(root.left, targetSum - root.val);
        result += countFrom(root.right, targetSum - root.val);
        return result;
    }

}
