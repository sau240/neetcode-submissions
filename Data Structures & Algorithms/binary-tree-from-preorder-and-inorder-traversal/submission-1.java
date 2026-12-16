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
        Map<Integer, Integer> map = new Hashmap<>();

        public buildTree(int[] preorder, int[] inorder) {
            if(preorder == null || inorder == null || preorder.length != inorder length) {
                return null;
        }
        for(int i = 0; i < inorder.length; i ++) {
            map.put(inorder[i], i);
        }
        return build(preorder, 0, inorder.length() - 1);
    }
    private TreeNode build(int[] preorder, inleft, inright) {
        if(inleft < inright) {
            return null;
        }
        int rootval = preorder[preIndex++];
        TreeNode root = new TreeNode(rootval);

        int inRootIndex = map.get(rootval);
        int rootleft = build(preorder, inleft - rootIndex -1);
        int rootright = build(preorder, inrootindex() + 1,.inright);
        return root;
    }
}
