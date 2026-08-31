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

    TreeNode nextright = null;

    public TreeNode flatten(TreeNode root){

        if(root == null){
            return null;
        }

        flatten(root.right);

        flatten(root.left);


        root.left = null;
        root.right = nextright;
        nextright = root;
        

        return root;

    }
    }
