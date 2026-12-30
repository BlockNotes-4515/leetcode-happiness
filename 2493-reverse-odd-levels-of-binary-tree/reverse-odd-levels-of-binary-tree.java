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
    public TreeNode reverseOddLevels(TreeNode root) {

        if(root==null){
            return null;
        }
        dfs(root.left,root.right,1);
        return root;
    }
    public void dfs(TreeNode left,TreeNode right,int level){

        if(left==null || right==null){
            return;
        }
        //Swapping at the odd levels of the bst
        if(level%2!=0){
            int temp=left.val;
            left.val=right.val;
            right.val=temp;
        }
        //showing other bst completely with complete nodes
        dfs(left.left,right.right,level+1);
        dfs(left.right,right.left,level+1);
    }
}