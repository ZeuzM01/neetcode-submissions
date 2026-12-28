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

    public int maxDepth(TreeNode root) {
    
        int curr = 0;
        return maxdepths(root,curr);
    }

    public int maxdepths(TreeNode root, int curr){
        if(root == null){
            return curr; 
        }
        curr ++;
        curr = Math.max(maxdepths(root.left,curr),maxdepths(root.right,curr));

        return curr;
    }
}
