/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {

        if(root == null){
            return null;
        }
        
        if( root == p || root == q){
            return root;
        }

        TreeNode LCA = lowestCommonAncestor(root.left , p ,q);
        TreeNode RCA = lowestCommonAncestor(root.right , p ,q);


        if(LCA != null && RCA != null){
            return root;

        }else if(LCA != null){
            return LCA;
        }else{
            return RCA;
        }


    }
}