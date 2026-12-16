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

    // public void postorder(TreeNode node, List<Integer> arr){

    //     if(node==null){
    //         return;
    //     }

    //     postorder(node.left,arr);
    //     postorder(node.right,arr);
    //     arr.add(node.val);

    // }
    public List<Integer> postorderTraversal(TreeNode root) {

        // 1st approach - using 2 stacks

        // Deque<TreeNode> st1 = new ArrayDeque<>();
        // Deque<TreeNode> st2 = new ArrayDeque<>();

        // List<Integer> arr= new ArrayList<>();
        // if(root==null){
        //     return arr;
        // }

        // st1.push(root);
        
        // while(!st1.isEmpty()){

        //     TreeNode curr = st1.pop();

        //     st2.push(curr);

        //     if(curr.left!=null){
        //         st1.push(curr.left);
        //     }
        //     if(curr.right!=null){
        //         st1.push(curr.right);
        //     }


        // }

        // while(!st2.isEmpty()){
        //     arr.add(st2.pop().val);
        // }
        // return arr;


        // 2nd Using recursion:
//         List<Integer> arr = new ArrayList<>();
//         postorder(root,arr);
//         return arr;


        // 3rd approach -> Using 1 stack:

        List<Integer> arr = new ArrayList<>();
        if(root==null){
            return arr;
        }

        Deque<TreeNode> st = new ArrayDeque<>();

        TreeNode curr = root;

        while(curr!=null || !st.isEmpty()){

            if(curr!=null){
                st.push(curr);
                curr = curr.left;
            }

            else{

                TreeNode temp = st.peek().right;

                if(temp!=null){
                    curr = temp;
                }
                else{
                    
                    temp = st.pop();
                    arr.add(temp.val);
                    while(!st.isEmpty() && temp == st.peek().right){
                        temp= st.pop();
                        arr.add(temp.val);
                    }
                }


            }

        }
        return arr;


    }
}