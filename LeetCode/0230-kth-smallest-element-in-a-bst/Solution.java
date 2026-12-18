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
    int kthsmallest=0;
    int count=0;
    public int kthSmallest(TreeNode root, int k) {

        solve(root,k);
        return kthsmallest;
        
    }

    void solve(TreeNode node,int k){
        if(node==null || count>k)return ;

        solve(node.left,k);
        count++;
        if(count==k)
        {
        kthsmallest=node.val;
        return;
        }
        solve(node.right,k);
    }
}