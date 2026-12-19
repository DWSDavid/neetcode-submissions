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
    private boolean res = true;
    public boolean isBalanced(TreeNode root) {
        depth(root);
        return res; // include helper method
    }
    public int depth(TreeNode root){
        if(root == null) return 0;
            int curDif = Math.abs(depth(root.left) - depth(root.right));
            if(curDif > 1){
                res = false;
            }
        return 1 + Math.max(depth(root.left),depth(root.right));
    
    }
}
