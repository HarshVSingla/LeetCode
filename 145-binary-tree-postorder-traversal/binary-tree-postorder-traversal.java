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
    public List<Integer> postorderTraversal(TreeNode root) {

        // 1st approach - using 2 stacks

        Deque<TreeNode> st1 = new ArrayDeque<>();
        Deque<TreeNode> st2 = new ArrayDeque<>();

        List<Integer> arr= new ArrayList<>();
        if(root==null){
            return arr;
        }

        st1.push(root);
        
        while(!st1.isEmpty()){

            TreeNode curr = st1.pop();

            st2.push(curr);

            if(curr.left!=null){
                st1.push(curr.left);
            }
            if(curr.right!=null){
                st1.push(curr.right);
            }


        }

        while(!st2.isEmpty()){
            arr.add(st2.pop().val);
        }
        return arr;
    }
}