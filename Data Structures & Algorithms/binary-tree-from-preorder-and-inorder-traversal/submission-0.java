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
    public TreeNode buildTree(int[] preorder, int[] inorder) {

        if(root == null) {
            return null;
        }

        if(inorder.length != preorder.length) {
            return false;
        }

        for(int i = 0; i < preorder.length; i++ ) {

        for(int j = 0; j < inorder.length; j ++) {
        if(s.charAt(preorder) == s.charAt(preorder)) {
            return null;
            i ++;
            j ++;
        }
        
    }
}
