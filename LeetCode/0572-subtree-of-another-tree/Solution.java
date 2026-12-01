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

    Queue<TreeNode> queue=new LinkedList<>();

    if(root==null && subRoot==null)return true;
    
    if(root!=null  && subRoot==null)return true;

    if(root==null && subRoot!=null)return false;


    queue.offer(root);

    while(!queue.isEmpty()){

        int size=queue.size();
        for(int i=0;i<size;i++){

            TreeNode node=queue.poll();
            if(node.val==subRoot.val){
                boolean found=dfs(node,subRoot);
                if(found)return found;
            }

            if(node.left!=null)queue.offer(node.left);

            if(node.right!=null)queue.offer(node.right);

        }

    }
    return false;
        
    }

    boolean dfs(TreeNode node1,TreeNode node2){

        if(node1==null &&  node2==null)return true;
        if(node1==null && node2!=null)return false;
        if(node1!=null && node2==null)return false;

        if(node1.val != node2.val)return false;

        return dfs(node1.left,node2.left) && dfs(node1.right,node2.right);

    }

}