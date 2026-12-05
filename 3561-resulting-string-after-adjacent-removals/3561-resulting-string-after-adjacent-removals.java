class Solution {
    public String resultingString(String s) {
        StringBuilder ans=new StringBuilder();

        for(char ch : s.toCharArray()){
            if(ans.length()>0){
                char prev= ans.charAt(ans.length()-1);
                if(Math.abs(prev-ch)==1 || Math.abs(prev-ch)==25) {
                    ans.deleteCharAt(ans.length()-1);
                    continue;
                }
            }
            ans.append(ch);
        }
        return ans.toString();
    }
}