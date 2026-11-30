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
    public int rangeSumBST(TreeNode root, int low, int high) {
        // int ans = 0 ; 
        // Stack < TreeNode> stack = new Stack<>();
        // TreeNode node = root ; 
        // while( true ){
        //     if( node != null){
        //         stack.push( node );
        //         node = node.left ;
        //     }
        //     else{
        //         if( stack.isEmpty()){
        //             break ; 
        //         }
        //         node = stack.pop();
        //         if(node.val>=low && node.val <= high){
        //             ans = ans + node.val ; 
        //         }
        //         node = node .right ; 
        //     }
        // }
        // return ans ; 
        if( root == null ){
            return 0; 
        }
        if( root.val >= low && root.val<= high){
            return root.val + rangeSumBST( root.left , low ,high) + rangeSumBST( root.right , low , high);
        }
        if( root.val >= low ){
            return rangeSumBST( root.left , low ,high);
        }
        return rangeSumBST( root.right , low , high);
    }
}