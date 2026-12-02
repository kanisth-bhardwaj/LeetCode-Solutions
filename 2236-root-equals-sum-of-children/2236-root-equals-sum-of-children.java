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
    public boolean checkTree(TreeNode root) {
        // boolean ans = false ;
        // int left = root.left.val ;
        // int right = root.right.val;
        // int res = left + right ; 
        // if(res == root.val ){
        //     ans = true;   
        // }
        // return ans ;
        return root.val == root.left.val + root.right.val ;

    }
}