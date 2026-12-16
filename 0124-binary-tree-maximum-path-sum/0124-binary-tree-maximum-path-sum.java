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
    int sum=Integer.MIN_VALUE;
    public int maxPathSum(TreeNode root) {
      pathsum(root);
      return sum;
    } 

    private int pathsum(TreeNode root){
        if(root==null) return 0;
        int left=pathsum(root.left);
        int right=pathsum(root.right);
        if(left<0) left=0;
        if(right<0) right=0;
        sum=Math.max(sum,left+right+root.val);
        return Math.max(left,right)+root.val;
    }

    
}