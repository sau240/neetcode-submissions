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
    int[] preorder = 0;
    HashMap<Integer, Integer> = new HashMap<>();
    public TreeNode buildTree(int[] preorder, int[] inorder) {

        if(preorder == null || inorder == null || preorder.length() != inorder.length()) {
            return null;
        }

        for(int i = 0; i < inorder.length; i ++) {
            map.put(inorder[i], i);
        }
        return build( preorder, 0 inorder - 1);

        public TreeNode build(int[] preorder, int inleft, int inright) {
            if(inleft > inright) {
                return null;
            }
            int rootval = 0;
            preorder[preIndex]++;
            TreeNode root = new TreeNode(rootval);
        }
        
    }
}
