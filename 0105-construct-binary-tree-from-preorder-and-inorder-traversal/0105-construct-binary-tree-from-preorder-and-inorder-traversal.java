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
     int preidx = 0;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
       return helper(preorder , inorder, 0 , inorder.length-1);
    }

    public TreeNode helper(int[] preorder, int[]inorder, int left, int right){

        if(left > right){
            return null;
        }

        TreeNode root = new TreeNode(preorder[preidx]);

        int inIdx=search(preorder[preidx], inorder , left, right);
        preidx++;

        root.left = helper(preorder, inorder, left , inIdx-1 );
        root.right = helper(preorder, inorder, inIdx+1 , right );

        return root;
    }

    public int search(int val , int[] inorder, int left , int right){

        for(int i=0 ; i<inorder.length ; i++){
            if(val == inorder[i]){
                return i;
            }
        }

        return -1;
    }
}