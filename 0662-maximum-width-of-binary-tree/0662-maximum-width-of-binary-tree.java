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

 class pair{
    TreeNode node;
    int val;
    pair(TreeNode node,int val){
        this.node=node;
        this.val=val;
    }

 }
class Solution {
    public int widthOfBinaryTree(TreeNode root) {
        int maxWidth=0;
    if(root==null) return 0;
    Deque<pair> q=new ArrayDeque<>();
    q.offerLast(new pair(root,0));
    while(!q.isEmpty()){
    int start=q.peekFirst().val;
    int end=q.peekLast().val;
    maxWidth =Math.max(maxWidth,(end-start)+1);

    int curr_wid=q.size();
    for(int i=0;i<curr_wid;i++){
        pair p2=q.pollFirst();
        TreeNode n1=p2.node ;
        int ind=p2.val;
        if(n1.left!=null) q.offerLast(new pair(n1.left,(2*ind)+1));
        if(n1.right!=null) q.offerLast(new pair(n1.right,(2*ind)+2));

    }
    }
    return maxWidth;
    }

}