package y2006;

import common.TreeNode;

public class pathSumIII {

    private int max = Integer.MIN_VALUE;

    public int maxPathSum(TreeNode root) {
        maxPathSumFrom(root);
        return max;
    }

    /**
     * 以node为起点，向下的单侧最大路径和
     * @param node
     * @return
     */
    private int maxPathSumFrom(TreeNode node) {
        if (node == null) {
            return 0;
        }
        // 左右子树的最大路径和
        int leftMax = Math.max(0, maxPathSumFrom(node.left));
        int rightMax = Math.max(0, maxPathSumFrom(node.right));

        // 过当前节点的最大路径和
        int pathFromNode = leftMax + rightMax + node.val;
        max = Math.max(max, pathFromNode);
        // 返回的是单侧最大路径和
        return node.val + Math.max(leftMax, rightMax);
    }


}
