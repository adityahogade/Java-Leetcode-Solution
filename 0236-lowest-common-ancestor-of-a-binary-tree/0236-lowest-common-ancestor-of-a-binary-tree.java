/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    TreeNode ans=null;
    TreeNode p1=null;
     TreeNode q1=null;
    public boolean LCA(TreeNode root){
        if(root==null) return false;
        boolean leftSide=false;
        boolean rightSide=false;

        if(root.left!=null){
            leftSide=LCA(root.left);
        }
        if(root.right!=null){
            rightSide=LCA(root.right);
        }
        if(root==p1 || root==q1){
            if(leftSide||rightSide){
                ans=root;
                
            }
            return true;
        }
        else if(leftSide && rightSide){
            ans=root;
            return true;
        }
        return leftSide||rightSide;
    }
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        p1=p;
        q1=q;
        boolean val=LCA(root);
        return ans;
    }
}