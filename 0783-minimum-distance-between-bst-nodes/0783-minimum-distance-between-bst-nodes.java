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
    public int minDiffInBST(TreeNode root) {
        Stack<TreeNode> stack = new Stack<>();
        List<Integer> list = new ArrayList<>();
        TreeNode node = root ;
        while(true){
            if( node != null ){
                stack.push(node);
                node = node.left ;
            }
            else{
                if( stack.isEmpty()){
                    break ; 
                }
                node = stack.pop();
                list.add( node.val);
                node = node .right;
            }
       }
            int ans = Integer.MAX_VALUE;

        for(int i = 1; i < list.size(); i++) {
            int diff = list.get(i) - list.get(i - 1);
              ans = Math.min(ans, diff);
        } 
        return  ans ;
    }
}