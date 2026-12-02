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
    int dai=0;
    public int diameterOfBinaryTree(TreeNode root) {


        return Math.max(solve(root),dai);
        
    }

    int solve(TreeNode node){

        if(node==null)return -1;

        int left= solve(node.left);
        int right= solve(node.right);

        dai=Math.max(dai,left+right+2);
        return 1 + Math.max(left,right);

    }
}