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

    static int preInd;
    HashMap<Integer,Integer> map = new HashMap<>();

    public TreeNode helper(int[] preorder, int[] inorder, int start, int end){

        if(start>end){
            return null;
        }

        TreeNode root = new TreeNode(preorder[preInd++]);

        int mid = map.get(root.val);
        

        root.left = helper(preorder,inorder,start,mid-1);
        root.right= helper(preorder,inorder,mid+1,end);

        return root;
    }

    public TreeNode buildTree(int[] preorder, int[] inorder) {

        if(preorder.length==0 || inorder.length==0|| preorder.length!=inorder.length){
            return null;
        }

        preInd =0;

        for(int i=0;i<inorder.length;i++){
            map.put(inorder[i],i);
        }
        return helper(preorder,inorder,0,inorder.length-1);
        
    }
}