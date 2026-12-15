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
    public List<Integer> postorderTraversal(TreeNode root) {
        return dfs(root,new ArrayList<>());
    }
    private List<Integer> dfs(TreeNode root,List<Integer> res){
        if(root==null){
            return res;
        }

        dfs(root.left,res);
        dfs(root.right,res);
        res.add(root.val);

        return res;
    }
}