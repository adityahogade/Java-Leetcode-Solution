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
    public int search(int[] inorder,int ele,int leftInd,int rightInd){
        for(int i=leftInd;i<=rightInd;i++){
            if(inorder[i]==ele) return i;
        }
        return -1;
    }
    int ind=0;
    public TreeNode constrTree(int[] inorder, int[] postorder,int leftInd,int rightInd){
        if(ind<0)return null;
        if(leftInd>rightInd) return null;
        int valInd=search(inorder,postorder[ind],leftInd,rightInd);
        if(valInd==-1) return null;
      
        TreeNode root=new TreeNode(postorder[ind]);
          ind--;
        root.right=constrTree(inorder,postorder,valInd+1,rightInd);

        root.left=constrTree(inorder,postorder,leftInd,valInd-1);
        return root;

    }
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        int n=inorder.length -1;
        ind=n;
        return constrTree(inorder,postorder,0,n);
    }
}