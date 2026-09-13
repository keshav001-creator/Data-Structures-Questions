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

        if(root == p || root == q ){
            return root;
        }



       TreeNode llca = lowestCommonAncestor(root.left , p , q);
       TreeNode rlca = lowestCommonAncestor(root.right , p , q);


        if(llca != null && rlca != null){
            return root;
        }

        if(llca != null){
            return llca;
        }

        if(rlca != null){
            return rlca;
        }

        return null;


    }
}