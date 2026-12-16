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
    private int preorder = 0;
    HashMap<Integer, Integer> inOrderMap = new HashMap<>();

    public TreeNode buildTree(int[] preorder, int[] inorder) {

        if(preorder == null || inorder == null || preorder.length != inorder.length) {
            return null;
        }

        for(int i = 0; i < inorder.length; i ++) {
            inOrderMap.put(inorder[i], i);
        }
        return build( preorder, 0 inorder - 1);

        public TreeNode build(int[] preorder, int inleft, int inright) {
            if(inleft > inright) {
                return null;
            }
            int rootval = preorder[preIndex]++;
            TreeNode root = new TreeNode(rootval);
            int inIndex = inOrderMap.get(rootval);

            rootleft = build(preorder, inleft, inIndex - 1);
            rootright = (preorder, inIndex + 1, inright);
        }
        
    }
}
