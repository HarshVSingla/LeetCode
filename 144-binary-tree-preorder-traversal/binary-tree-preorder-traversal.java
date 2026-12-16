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

    // public void preorder(TreeNode node, List<Integer> arr){

    //     if(node==null){
    //         return;
    //     }

    //     arr.add(node.val);
    //     preorder(node.left,arr);
    //     preorder(node.right,arr);

    // }

    // 1st method-- > recursion method
    public List<Integer> preorderTraversal(TreeNode root) {

        List<Integer> arr = new ArrayList<>();

        // if(root==null){
        //     return arr;
        // }

        // preorder(root,arr);
        // return arr;


        // 2nd method -> iterative method:

        if(root==null){
            return arr;
        }

        Deque<TreeNode> st= new ArrayDeque<>();
        st.push(root);

        while(!st.isEmpty()){

            TreeNode curr = st.pop();

            arr.add(curr.val);

            if(curr.right!=null){
                st.push(curr.right);
            }

            if(curr.left!=null){
                st.push(curr.left);
            }

        }

        return arr;
    }

    
}