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
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        if(root == null || subRoot == null){return false;}

        return isSub(root,subRoot) || isSubtree(root.left, subRoot) || isSubtree(root.right,subRoot); // this is the same structure as the isSameTree
        
    }

    private boolean isSub(TreeNode p, TreeNode q){
        if(p == null || q == null) return p == q;
        // can't check whether the value is null, only the object can be null.
        return (p.val == q.val && isSub(p.left,q.left) && isSub(p.right,q.right));
    }
}
