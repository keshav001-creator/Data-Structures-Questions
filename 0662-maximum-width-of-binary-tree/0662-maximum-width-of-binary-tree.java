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

    public class Pair{

        TreeNode data;
        int idx;

        Pair(TreeNode data, int idx){
            this.data = data;
            this.idx = idx;
        }
    }

    LinkedList<Pair> q = new LinkedList<>();

    public int widthOfBinaryTree(TreeNode root) {

        int maxwidth = 0;
        q.offer(new Pair(root , 1));

        while(!q.isEmpty()){

            int size = q.size();
            int firstidx = q.peek().idx;
            int lastidx = q.getLast().idx;

            maxwidth = Math.max(lastidx - firstidx + 1, maxwidth);

            while(size > 0){

                Pair p = q.poll();
                TreeNode curr = p.data;
                int idx = p.idx;

                if(curr.left != null){
                    q.offer(new Pair(curr.left,idx*2));
                }

                if(curr.right != null){
                    q.offer(new Pair(curr.right,idx*2+1));
                 
                }
                size--;
            }

        }

        return maxwidth;

    }
}