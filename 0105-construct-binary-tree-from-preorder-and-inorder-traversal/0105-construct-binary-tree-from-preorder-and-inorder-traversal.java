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
    int ind=0;
    public int  search(int left,int right,int val,int[] inorder){
        
        for(int i=left;i<=right;i++){
            if(inorder[i]==val) return i;
        }
        return -1;
    }
    public TreeNode constrTree(int[] preorder, int[] inorder ,int leftInd ,int rightInd){
        if(ind>=preorder.length)return null ;
        if(leftInd>rightInd) return null;
        TreeNode root=null;
        int indIn=search(leftInd,rightInd,preorder[ind],inorder);
        if(indIn!=-1){
            root=new TreeNode(preorder[ind]);
            ind++;
            root.left= constrTree(preorder,inorder,leftInd,indIn-1);
            root.right= constrTree(preorder,inorder,indIn+1,rightInd);

        } 
return root;
    }
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        return constrTree(preorder,inorder,0,inorder.length-1);
    }
}