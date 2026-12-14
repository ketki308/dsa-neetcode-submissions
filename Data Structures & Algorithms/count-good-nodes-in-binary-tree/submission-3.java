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
    public int goodNodes(TreeNode root) {
        

        Queue<TreeNode> q=new LinkedList<>();
        q.offer(root);
        int num=0;
        TreeNode main=root;

        while(!q.isEmpty()){
            TreeNode curr=q.poll();

            if(curr.val>=main.val){
                num++;
            }

            if(curr.left!=null) q.offer(curr.left);
            if(curr.right!=null) q.offer(curr.right);
        }
        return num;
    }
}
