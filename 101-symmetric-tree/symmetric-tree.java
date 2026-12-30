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
    public boolean isSymmetric(TreeNode root) {

        return mirror(root.left,root.right);
    }
    public boolean mirror(TreeNode left, TreeNode right){

        //Condition: 1- if both are null
        if(left==null && right==null){
            return true;
        }
        else if(left==null || right==null){
            return false;
        }
        else if(left.val!=right.val){
            return false;
        }
        return mirror(left.right,right.left) &&
        mirror(left.left,right.right);
    }
}