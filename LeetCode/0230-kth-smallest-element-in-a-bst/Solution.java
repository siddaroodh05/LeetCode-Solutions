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
    int count=0;
    int val=0;
    public int kthSmallest(TreeNode root, int k) {

        dfs(root,k);
        return val;

    }
    void  dfs(TreeNode node, int k){
        if(node==null ||count>=k)return;
        dfs(node.left,k);
        count=count+1;
        if(count==k){
            val=node.val;
            return; 
        }
        dfs(node.right,k);
    }
}