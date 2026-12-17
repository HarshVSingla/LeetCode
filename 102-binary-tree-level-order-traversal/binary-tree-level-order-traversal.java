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
    public List<List<Integer>> levelOrder(TreeNode root) {

    List<List<Integer>> arr= new ArrayList<>();

    if(root==null){
        return arr;
    }

    Deque<TreeNode> q = new  ArrayDeque<>();
    q.offer(root);

    while(!q.isEmpty()){

        int n = q.size();
        List<Integer> sub = new ArrayList<>();

        for(int i=0;i<n;i++){

            TreeNode curr = q.poll();

            sub.add(curr.val);

            if(curr.left!=null){
                q.offer(curr.left);
            }
            if(curr.right!=null){
                q.offer(curr.right);
            }


        }

        arr.add(sub);


    }

    return arr;
 
    }
}