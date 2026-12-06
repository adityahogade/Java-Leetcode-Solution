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
    
    public List<List<Integer>> levelOrderBottom(TreeNode root) {
        Stack<TreeNode> st=new Stack<>();
        List<List<Integer>> ans=new ArrayList<>();

        if(root==null)return ans;
        st.push(root);
        st.push(null);
        int i=0;

        while(st.size()>=i){
            TreeNode val= st.get(i);
           // System.out.println(val);
            if(val==null && i==st.size()-1) break;

            else if(val==null){
                st.push(null);
            }
            else{
             //               System.out.println(val.val);

                if(val.right!=null)st.push(val.right);

                if(val.left!=null) st.push(val.left);
            }
            i++;
        }
   
   i=-1;
   while(!st.isEmpty()){
    TreeNode val1=st.peek();
    st.pop();

    if(val1==null){
        if(st.size()==0)break ;
        ans.add(new ArrayList<>());
        i++;
    }
    else{
        ans.get(i).add(val1.val);
    }
   }


        return ans;
    }
}