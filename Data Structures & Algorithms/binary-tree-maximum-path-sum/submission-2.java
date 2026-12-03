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
        private int maxSum = Integer.MIN_VALUE; // Class-level field, no ()

            public int maxPathSum(TreeNode root) {
                    maxGain(root);
                            return maxSum;
                                }

                                    private int maxGain(TreeNode root) {
                                            if (root == null) {
                                                        return 0; // Return 0, not null
                                                                }

                                                                        int leftGain = Math.max(0, maxGain(root.left));
                                                                                int rightGain = Math.max(0, maxGain(root.right));

                                                                                        int currentPathSum = root.val + leftGain + rightGain;
                                                                                                maxSum = Math.max(maxSum, currentPathSum);

                                                                                                        return root.val + Math.max(leftGain, rightGain);
                                                                                                            } // <-- Close maxGain() here
                                                                                                            }