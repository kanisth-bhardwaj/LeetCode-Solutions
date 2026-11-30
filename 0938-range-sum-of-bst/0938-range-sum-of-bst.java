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
        List<Integer> list = new ArrayList<>();
        Stack < TreeNode> stack = new Stack<>();
        TreeNode node = root ; 
        while( true ){
            if( node != null){
                stack.push( node );
                node = node.left ;
            }
            else{
                if( stack.isEmpty()){
                    break ; 
                }
                node = stack.pop();
                list.add( node.val );
                node = node .right ; 
            }
        }
        int count = 0 ; 
        int len = list.size();
        for( int i = 0 ; i < len ; i++){
            if( list.get(i)>=low && list.get(i) <= high){
                count = count + list.get(i);
            }
        }
        return count ; 
    }
}