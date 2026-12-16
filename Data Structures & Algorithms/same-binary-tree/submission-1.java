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
    public boolean isSameTree(TreeNode p, TreeNode q) {
        TreeNode left;
        TreeNode right;

        if(p == null && q == null) {
            return null;
        }

        while(p.left < p.right) {
            int temp = p.left;
            p.left = p.right;
            p.right = temp;
        }
        while(q.left < q.right) {
            int temp1 = q.left;
            q.left = q.right;
            q.right = temp1;
        }
        if(temp == temp1) {
            return true;
        } else {
            return false;
        }
    }
}
