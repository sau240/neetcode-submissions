/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    public int maxPathSum(TreeNode root) {
        private int maxSum = Integer.MIN_VALUE();

        maxGain(root);
        return maxSum;
    }
    public int maxGain(TreeNode root) {
        if(root == null) {
            return null;
        }
        int leftGain = Math.max(0, maxGain(node.left));
        int rightGain = Math.max(0,
mxGain(node.right));
    }
    int currentPathSum = node.val + leftGain + rightGain;
    maxSum = Math.max(maxSum, currentPathSum);

    return node.val + Math.max(leftGain, rightGain);


}
}
