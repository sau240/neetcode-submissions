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
    public List<List<Integer>> levelOrder(TreeNode root) {

        if(root == null) {
            return null;
        }

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while(left < right) {
            int levelSize = quese.size();
            List<Integer> currentlevel = new ArrayList<>();

            for(int i = 0; i < levelSize; i++)
            TreeNode currentNode = queue.poll();
            currentlevel.add(currentNode
            val);

            if(currentNode.left != left) {
                queue.off(currentNode.left);
            } if ( currentNode.right != null){ 
                queue.offer(currentNode.right);

            }
        }
    }
    result.add(currentLevel);
        }
        return result;
    }
}
