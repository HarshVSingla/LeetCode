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
    public List<Integer> inorderTraversal(TreeNode root) {

        // 1st iterative approach:

        // List<Integer> arr = new ArrayList<>();
        // Deque<TreeNode> st = new ArrayDeque<>();
        // if(root==null){
        //     return arr;
        // }

        // TreeNode curr = root;

        // while(curr!=null || !st.isEmpty()){

        //     while(curr!=null){
        //         st.push(curr);
        //         curr = curr.left;
        //     }

        //     curr = st.pop();
        //     arr.add(curr.val);
        //     curr= curr.right;
        // }

        // return arr;


        // 2nd recurrsion approach:

        List<Integer> arr = new ArrayList<>();
        if(root==null){
            return arr;
        }

        inorder(root,arr);
        return arr;

    }

    public void inorder(TreeNode node, List<Integer> arr){

        if(node==null){
            return;
        }

        inorder(node.left,arr);
        arr.add(node.val);
        inorder(node.right,arr);

    }
}