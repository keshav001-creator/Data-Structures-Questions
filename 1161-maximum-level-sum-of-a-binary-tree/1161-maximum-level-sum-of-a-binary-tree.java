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

    Queue<TreeNode> q = new LinkedList<>(); 
    int maxsum = Integer.MIN_VALUE;
    int level = 1 ;
    int ans = 0;

    public int maxLevelSum(TreeNode root) {

        q.offer(root);

        while(!q.isEmpty()){
            int size = q.size();
            int sum = 0;

            while(size > 0){

                TreeNode value = q.poll();
                
                sum+=value.val;

                if(value.left != null){
                    q.offer(value.left);
                }

                if(value.right != null){
                    q.offer(value.right); 
                }

                size -- ;
            }

            if(sum > maxsum ){
                maxsum = sum;
                ans = level ; 
            }

            level++;

        }

        return ans ; 
    }
}