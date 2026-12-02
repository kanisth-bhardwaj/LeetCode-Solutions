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
    public List<Integer> list = new ArrayList<>();
    public List<Integer> getAllElements(TreeNode root1, TreeNode root2) {
        inorder( root1 , list);
        inorder( root2 , list );
        Collections.sort(list);
        return list ; 
        // List<Integer>list1 = new ArrayList<>();
        // List<Integer>list2 = new ArrayList<>();
        // List<Integer> ans  = new ArrayList<>();
        // inorder( root1 , list1);
        // inorder(root2 , list2);
        // int i = 0 ;
        // int j = 0 ;
        // while( i <list1.size() && j < list2.size() ){
        //     if( list1.get(i) <= list2.get(j) ){
        //         ans.add(list1.get(i));
        //         i++;
        //     }
        //     else{
        //         ans.add(list2.get(j));
        //         j++;
        //     }
        // }
        // while(i <list1.size() ){
        //      ans.add(list1.get(i));
        //         i++;
        // }
        // while(j < list2.size()){
        //      ans.add(list2.get(j));
        //         j++;
        // }
        // return ans ; 
        
    }
    // public static void  inorder( TreeNode root , List<Integer> list){
    //     Stack<TreeNode> stack = new Stack<>();
    //     TreeNode node = root ; 
    //     while( true ){
    //         if( node != null ){
    //             stack.push( node );
    //             node = node.left ;
    //         }
    //         else{
    //             if(stack.isEmpty()){
    //                 break ; 
    //             }
    //             node = stack.pop();
    //             list.add( node.val );
    //             node = node.right ; 
    //         }
    //     }
    // }
    public static void inorder(TreeNode root , List<Integer> list){
        if( root == null){
            return ;
        }
        inorder(root.left, list);
        list.add(root.val);
        inorder( root.right , list );
    }
}