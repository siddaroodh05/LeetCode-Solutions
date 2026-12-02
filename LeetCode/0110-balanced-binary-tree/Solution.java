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
    boolean isnotbalanced=false;
    public boolean isBalanced(TreeNode root) {

         solve(root);

         return isnotbalanced ?false:true;

        
    }
    int solve(TreeNode node){

        if(node==null)return 0;

        int lefttree=solve(node.left);
        int righttree=solve(node.right);

        if(!isnotbalanced && Math.abs(lefttree-righttree)>1){
            isnotbalanced=true;
        }

        return 1+Math.max(lefttree,righttree);


    }
}